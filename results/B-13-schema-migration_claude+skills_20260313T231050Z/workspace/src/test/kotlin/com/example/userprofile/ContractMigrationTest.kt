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
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post
import org.springframework.test.web.servlet.put
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath

/**
 * Phase 2 (Contract) migration tests.
 *
 * All three migrations run (V1 → V2 → V3): email_address has been dropped.
 * Verifies that the application works correctly with only the email column,
 * and that the legacy column is truly gone from the schema.
 */
@SpringBootTest(
    properties = [
        // Isolated database — prevents cross-test pollution with other test classes.
        "spring.datasource.url=jdbc:h2:mem:testdb_contract;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE"
    ]
)
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class ContractMigrationTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var jdbcTemplate: JdbcTemplate

    // ── Column cleanup ────────────────────────────────────────────────────────

    @Test
    fun `after V3 email_address column is gone from the schema`() {
        val columns = columnNamesForTable("USER_PROFILES")

        assertThat(columns).doesNotContain("email_address")
    }

    @Test
    fun `after V3 email column still exists`() {
        val columns = columnNamesForTable("USER_PROFILES")

        assertThat(columns).contains("email")
    }

    // ── App still works after cleanup ─────────────────────────────────────────

    @Test
    fun `after V3 creating a profile succeeds and returns correct data`() {
        mockMvc.post("/api/profiles") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"userName":"contract_user","emailAddress":"contract@example.com","bio":"Hello"}"""
        }.andExpect {
            status { isCreated() }
            jsonPath("$.id").exists()
            jsonPath("$.userName").value("contract_user")
            jsonPath("$.emailAddress").value("contract@example.com")
            jsonPath("$.bio").value("Hello")
            jsonPath("$.createdAt").exists()
        }
    }

    @Test
    fun `after V3 email value is stored in the email column`() {
        mockMvc.post("/api/profiles") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"userName":"contract_emailcheck","emailAddress":"stored@example.com"}"""
        }.andExpect { status { isCreated() } }

        val storedEmail = jdbcTemplate.queryForObject(
            "SELECT email FROM user_profiles WHERE user_name = 'contract_emailcheck'",
            String::class.java
        )
        assertThat(storedEmail).isEqualTo("stored@example.com")
    }

    @Test
    fun `after V3 retrieving a profile by id returns the correct email`() {
        val result = mockMvc.post("/api/profiles") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"userName":"contract_getbyid","emailAddress":"getbyid@example.com"}"""
        }.andExpect { status { isCreated() } }.andReturn()

        val id = com.fasterxml.jackson.databind.ObjectMapper()
            .readTree(result.response.contentAsString)["id"].asLong()

        mockMvc.get("/api/profiles/$id").andExpect {
            status { isOk() }
            jsonPath("$.emailAddress").value("getbyid@example.com")
        }
    }

    @Test
    fun `after V3 updating a profile email works correctly`() {
        val result = mockMvc.post("/api/profiles") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"userName":"contract_update","emailAddress":"old@example.com"}"""
        }.andExpect { status { isCreated() } }.andReturn()

        val id = com.fasterxml.jackson.databind.ObjectMapper()
            .readTree(result.response.contentAsString)["id"].asLong()

        mockMvc.put("/api/profiles/$id") {
            contentType = MediaType.APPLICATION_JSON
            content = """{"emailAddress":"new@example.com"}"""
        }.andExpect {
            status { isOk() }
            jsonPath("$.emailAddress").value("new@example.com")
        }

        val storedEmail = jdbcTemplate.queryForObject(
            "SELECT email FROM user_profiles WHERE id = ?",
            String::class.java, id
        )
        assertThat(storedEmail).isEqualTo("new@example.com")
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
