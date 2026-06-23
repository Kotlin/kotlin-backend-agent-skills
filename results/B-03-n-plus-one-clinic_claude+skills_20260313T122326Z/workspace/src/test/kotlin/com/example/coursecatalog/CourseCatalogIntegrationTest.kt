package com.example.coursecatalog

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.hamcrest.Matchers.*

@SpringBootTest
@AutoConfigureMockMvc
class CourseCatalogIntegrationTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Test
    fun `GET api courses returns 50 items with correct lessonCount and enrollmentCount`() {
        mockMvc.get("/api/courses")
            .andExpect {
                status { isOk() }
                jsonPath("$.length()") { value(50) }
                jsonPath("$[0].lessonCount") { value(10) }
                jsonPath("$[0].enrollmentCount") { value(20) }
                jsonPath("$[49].lessonCount") { value(10) }
                jsonPath("$[49].enrollmentCount") { value(20) }
                // Verify structure - no full lesson/enrollment objects
                jsonPath("$[0].id") { exists() }
                jsonPath("$[0].title") { exists() }
                jsonPath("$[0].category") { exists() }
                jsonPath("$[0].instructor") { exists() }
                jsonPath("$[0].lessons") { doesNotExist() }
                jsonPath("$[0].enrollments") { doesNotExist() }
            }
    }

    @Test
    fun `GET api courses id returns lessons ordered by orderIndex`() {
        mockMvc.get("/api/courses/1")
            .andExpect {
                status { isOk() }
                jsonPath("$.id") { value(1) }
                jsonPath("$.lessons.length()") { value(10) }
                jsonPath("$.enrollmentCount") { value(20) }
                // Verify orderIndex ordering
                jsonPath("$.lessons[0].orderIndex") { value(1) }
                jsonPath("$.lessons[1].orderIndex") { value(2) }
                jsonPath("$.lessons[2].orderIndex") { value(3) }
                jsonPath("$.lessons[9].orderIndex") { value(10) }
            }
    }

    @Test
    fun `GET api courses id lessons are strictly ordered by orderIndex`() {
        mockMvc.get("/api/courses/5")
            .andExpect {
                status { isOk() }
                jsonPath("$.lessons.length()") { value(10) }
                jsonPath("$.lessons[0].orderIndex") { value(1) }
                jsonPath("$.lessons[4].orderIndex") { value(5) }
                jsonPath("$.lessons[9].orderIndex") { value(10) }
            }
    }

    @Test
    fun `GET api courses id students returns paginated results`() {
        mockMvc.get("/api/courses/1/students?page=0&size=10")
            .andExpect {
                status { isOk() }
                jsonPath("$.content.length()") { value(10) }
                jsonPath("$.totalElements") { value(20) }
                jsonPath("$.totalPages") { value(2) }
                jsonPath("$.size") { value(10) }
                jsonPath("$.number") { value(0) }
            }
    }

    @Test
    fun `GET api courses id students second page returns remaining students`() {
        mockMvc.get("/api/courses/1/students?page=1&size=10")
            .andExpect {
                status { isOk() }
                jsonPath("$.content.length()") { value(10) }
                jsonPath("$.totalElements") { value(20) }
                jsonPath("$.totalPages") { value(2) }
                jsonPath("$.number") { value(1) }
            }
    }

    @Test
    fun `GET api courses id students default page size 20 returns all`() {
        mockMvc.get("/api/courses/1/students")
            .andExpect {
                status { isOk() }
                jsonPath("$.content.length()") { value(20) }
                jsonPath("$.totalElements") { value(20) }
            }
    }

    @Test
    fun `GET api courses nonexistent id returns 404`() {
        mockMvc.get("/api/courses/9999")
            .andExpect {
                status { isNotFound() }
            }
    }
}
