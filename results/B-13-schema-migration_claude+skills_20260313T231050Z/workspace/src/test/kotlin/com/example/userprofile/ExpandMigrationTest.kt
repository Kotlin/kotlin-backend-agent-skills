package com.example.userprofile

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.test.annotation.DirtiesContext
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.post

/**
 * Phase 1 (Expand) migration tests.
 *
 * Uses a separate H2 in-memory database and stops Flyway at V2 so both
 * email_address and email columns coexist, simulating the state during the
 * rolling deployment window before all instances are updated to the new version.
 *
 * The test seed (V1_5__test_seed.sql) inserts rows with only email_address set
 * (V1 schema) so we can verify V2's backfill UPDATE produced matching values.
 */
@SpringBootTest(
    properties = [
        // Isolated database — prevents cross-test pollution with other test classes.
        "spring.datasource.url=jdbc:h2:mem:testdb_expand;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        // Include test seed migration that inserts rows before V2 runs.
        "spring.flyway.locations=classpath:db/migration,classpath:db/migration-expand",
        // Stop after V2 — email_address and email both exist in the schema.
        "spring.flyway.target=2"
    ]
)
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class ExpandMigrationTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var jdbcTemplate: JdbcTemplate

    // ── Column existence ──────────────────────────────────────────────────────

    @Test
    fun `after V2 both email and email_address columns exist`() {
        val columns = columnNamesForTable("USER_PROFILES")

        assertThat(columns).contains("email")
        assertThat(columns).contains("email_address")
    }

    // ── Backfill data integrity ───────────────────────────────────────────────

    @Test
    fun `after V2 migration seeded rows have matching email and email_address values`() {
        val rows = jdbcTemplate.query(
            "SELECT email, email_address FROM user_profiles WHERE user_name IN ('seed_user1', 'seed_user2') ORDER BY user_name"
        ) { rs, _ ->
            Pair(rs.getString("email"), rs.getString("email_address"))
        }

        assertThat(rows).hasSize(2)
        rows.forEach { (email, emailAddress) ->
            assertThat(email)
                .withFailMessage("Backfill mismatch: email='%s', email_address='%s'", email, emailAddress)
                .isEqualTo(emailAddress)
        }
    }

    @Test
    fun `after V2 migration seeded rows have correct email values`() {
        val emailByUser = jdbcTemplate.query(
            "SELECT user_name, email FROM user_profiles WHERE user_name IN ('seed_user1', 'seed_user2') ORDER BY user_name"
        ) { rs, _ -> Pair(rs.getString("user_name"), rs.getString("email")) }
            .toMap()

        assertThat(emailByUser["seed_user1"]).isEqualTo("seed1@example.com")
        assertThat(emailByUser["seed_user2"]).isEqualTo("seed2@example.com")
    }

    // ── App reads from email column ───────────────────────────────────────────

    @Test
    fun `after V2 app creates profile and API returns correct emailAddress`() {
        mockMvc.post("/api/profiles") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"userName":"expand_user","emailAddress":"expand@example.com"}"""
        }.andExpect {
            status { isCreated() }
            org.springframework.test.web.servlet.result.MockMvcResultMatchers
                .jsonPath("$.emailAddress").value("expand@example.com")
        }
    }

    @Test
    fun `after V2 new rows are written to the email column`() {
        mockMvc.post("/api/profiles") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"userName":"expand_emailcheck","emailAddress":"emailcheck@example.com"}"""
        }.andExpect { status { isCreated() } }

        val storedEmail = jdbcTemplate.queryForObject(
            "SELECT email FROM user_profiles WHERE user_name = 'expand_emailcheck'",
            String::class.java
        )
        assertThat(storedEmail).isEqualTo("emailcheck@example.com")
    }

    @Test
    fun `after V2 new rows leave email_address null because app no longer dual-writes`() {
        // This test documents the Phase 1 state: V2 made email_address nullable
        // so that new-version app instances can insert without writing to it.
        // (A true dual-write entity would set it; the final entity does not.)
        mockMvc.post("/api/profiles") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"userName":"expand_nullable","emailAddress":"nullable@example.com"}"""
        }.andExpect { status { isCreated() } }

        val emailAddress = jdbcTemplate.queryForObject(
            "SELECT email_address FROM user_profiles WHERE user_name = 'expand_nullable'",
            String::class.java
        )
        // Final-state entity does not write to email_address — it will be null.
        assertThat(emailAddress).isNull()
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private fun columnNamesForTable(tableName: String): Set<String> {
        val ds = jdbcTemplate.dataSource!!
        ds.connection.use { conn ->
            val rs = conn.metaData.getColumns(null, null, tableName, null)
            val names = mutableSetOf<String>()
            while (rs.next()) {
                names.add(rs.getString("COLUMN_NAME").lowercase())
            }
            return names
        }
    }
}
