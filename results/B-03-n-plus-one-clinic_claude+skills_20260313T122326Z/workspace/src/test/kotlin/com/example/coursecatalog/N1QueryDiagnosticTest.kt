package com.example.coursecatalog

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.TestPropertySource
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get

/**
 * Diagnostic test suite that detects N+1 query problems on GET /api/courses.
 *
 * A custom Hibernate StatementInspector (SqlStatementCounter) counts every SQL
 * statement issued during each test. The tests assert that the endpoint stays
 * within a safe query budget regardless of the number of courses in the database.
 *
 * See SqlStatementCounter for the full diagnosis, root-cause explanation, and
 * trade-off analysis of the two fix approaches.
 */
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(
    properties = [
        // Register the SQL counter so every Hibernate statement is tracked
        "spring.jpa.properties.hibernate.session_factory.statement_inspector=" +
            "com.example.coursecatalog.SqlStatementCounter"
    ]
)
class N1QueryDiagnosticTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @BeforeEach
    fun resetSqlCounter() = SqlStatementCounter.reset()

    /**
     * Primary N+1 detection gate.
     *
     * Threshold: 5 queries.
     *   - Naive findAll() + lazy access → 101 queries (1 + 50 lessons + 50 enrollments): FAIL
     *   - Optimised findAllSummaries() aggregation → 1 query: PASS
     *
     * The threshold of 5 gives headroom for any incidental Flyway / sequence queries
     * that might appear in certain environments while still catching any real N+1.
     */
    @Test
    fun `GET api courses executes at most 5 SQL statements - no N+1 problem`() {
        mockMvc.get("/api/courses")
            .andExpect {
                status { isOk() }
                jsonPath("$.length()") { value(50) }
                jsonPath("$[0].lessonCount") { value(10) }
                jsonPath("$[0].enrollmentCount") { value(20) }
            }

        val queryCount = SqlStatementCounter.count()

        assertThat(queryCount)
            .withFailMessage(
                "GET /api/courses issued $queryCount SQL statements — N+1 detected!\n" +
                    "Expected ≤5. Naive findAll() + lazy collection access on 50 courses produces:\n" +
                    "  1  (SELECT courses)\n" +
                    "  50 (SELECT lessons WHERE course_id=? — one per course)\n" +
                    "  50 (SELECT enrollments WHERE course_id=? — one per course)\n" +
                    " = 101 total.\n" +
                    "Fix: use CourseRepository.findAllSummaries() with a single aggregation query."
            )
            .isLessThanOrEqualTo(5)
    }

    /**
     * Precise assertion: the current aggregation query must produce exactly 1 SQL statement.
     *
     * findAllSummaries() JPQL translates to a single SQL:
     *   SELECT c.id, c.title, c.category, c.instructor,
     *          COUNT(DISTINCT l.id), COUNT(DISTINCT e.id)
     *   FROM courses c
     *   LEFT JOIN lessons l ON l.course_id = c.id
     *   LEFT JOIN enrollments e ON e.course_id = c.id
     *   GROUP BY c.id, c.title, c.category, c.instructor
     *
     * The CourseSummaryProjection interface holds only scalar values — Hibernate
     * never touches Course.lessons or Course.enrollments lazy collections.
     */
    @Test
    fun `GET api courses executes exactly 1 SQL statement via aggregation query`() {
        mockMvc.get("/api/courses")
            .andExpect { status { isOk() } }

        val queryCount = SqlStatementCounter.count()

        assertThat(queryCount)
            .withFailMessage(
                "Expected exactly 1 SQL statement from findAllSummaries() but got $queryCount.\n" +
                    "If count > 5: N+1 problem in CourseService.listCourses().\n" +
                    "If count is 2–5: possible extra sequence/schema queries in this environment."
            )
            .isEqualTo(1)
    }

    /**
     * Combines query-count and response-correctness checks.
     *
     * Verifies that the single aggregation query returns accurate counts for
     * both lessonCount and enrollmentCount fields — confirming that COUNT(DISTINCT)
     * correctly handles the Cartesian product from the two LEFT JOINs.
     */
    @Test
    fun `GET api courses returns correct counts using a single query`() {
        mockMvc.get("/api/courses")
            .andExpect {
                status { isOk() }
                // Spot-check first and last courses from seed data
                jsonPath("$[0].lessonCount") { value(10) }
                jsonPath("$[0].enrollmentCount") { value(20) }
                jsonPath("$[24].lessonCount") { value(10) }
                jsonPath("$[24].enrollmentCount") { value(20) }
                jsonPath("$[49].lessonCount") { value(10) }
                jsonPath("$[49].enrollmentCount") { value(20) }
                // Structural check — no full lesson/enrollment objects in list response
                jsonPath("$[0].lessons") { doesNotExist() }
                jsonPath("$[0].enrollments") { doesNotExist() }
            }

        assertThat(SqlStatementCounter.count())
            .withFailMessage("Correct counts returned but required more than 1 SQL query — check for regressions.")
            .isEqualTo(1)
    }

    /**
     * Query count gate for GET /api/courses/{id}.
     *
     * @EntityGraph(attributePaths = ["lessons"]) loads lessons eagerly in a single JOIN query.
     * enrollmentCount is fetched with a separate COUNT query.
     *
     * Expected: 2 SQL statements total — well within the ≤3 budget.
     *   1  (SELECT course JOIN lessons via @EntityGraph)
     *   1  (SELECT COUNT(*) FROM enrollments WHERE course_id = ?)
     * = 2 total
     *
     * Naive implementation would trigger N+1 if lessons were loaded lazily per access.
     */
    @Test
    fun `GET api courses id executes at most 3 SQL statements - no N+1 problem`() {
        mockMvc.get("/api/courses/1")
            .andExpect {
                status { isOk() }
                jsonPath("$.id") { value(1) }
                jsonPath("$.lessons.length()") { value(10) }
                jsonPath("$.enrollmentCount") { value(20) }
            }

        val queryCount = SqlStatementCounter.count()

        assertThat(queryCount)
            .withFailMessage(
                "GET /api/courses/1 issued $queryCount SQL statements — N+1 detected!\n" +
                    "Expected ≤3. @EntityGraph loads lessons in 1 JOIN query + 1 COUNT for enrollments = 2 total.\n" +
                    "Naive lazy loading would issue 1 (course) + N (lessons) queries."
            )
            .isLessThanOrEqualTo(3)
    }

    /**
     * Query count gate for GET /api/courses (list endpoint) — ≤3 budget.
     *
     * The DTO projection query (SELECT new CourseSummaryDto with correlated subqueries)
     * executes as a single SQL statement regardless of course count.
     */
    @Test
    fun `GET api courses executes at most 3 SQL statements`() {
        mockMvc.get("/api/courses")
            .andExpect {
                status { isOk() }
                jsonPath("$.length()") { value(50) }
            }

        val queryCount = SqlStatementCounter.count()

        assertThat(queryCount)
            .withFailMessage(
                "GET /api/courses issued $queryCount SQL statements — N+1 detected! Expected ≤3."
            )
            .isLessThanOrEqualTo(3)
    }
}
