package com.example.userprofile

import com.example.userprofile.dto.CreateProfileRequest
import com.example.userprofile.dto.UpdateProfileRequest
import com.example.userprofile.dto.UserProfileResponse
import com.fasterxml.jackson.databind.ObjectMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.annotation.DirtiesContext
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.delete
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post
import org.springframework.test.web.servlet.put
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class UserProfileIntegrationTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @Test
    fun `POST create profile returns 201 with profile data`() {
        val request = CreateProfileRequest(
            userName = "alice",
            emailAddress = "alice@example.com",
            bio = "Hello, I'm Alice"
        )

        val result = mockMvc.post("/api/profiles") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(request)
        }.andExpect {
            status { isCreated() }
            jsonPath("$.id") { exists() }
            jsonPath("$.userName") { value("alice") }
            jsonPath("$.emailAddress") { value("alice@example.com") }
            jsonPath("$.bio") { value("Hello, I'm Alice") }
            jsonPath("$.createdAt") { exists() }
        }.andReturn()
    }

    @Test
    fun `GET profile by id returns profile`() {
        val created = createProfile("bob", "bob@example.com")

        mockMvc.get("/api/profiles/${created.id}") {
        }.andExpect {
            status { isOk() }
            jsonPath("$.id") { value(created.id) }
            jsonPath("$.userName") { value("bob") }
            jsonPath("$.emailAddress") { value("bob@example.com") }
        }
    }

    @Test
    fun `GET profile by id returns 404 when not found`() {
        mockMvc.get("/api/profiles/99999") {
        }.andExpect {
            status { isNotFound() }
            jsonPath("$.status") { value(404) }
        }
    }

    @Test
    fun `GET profile by username returns profile`() {
        createProfile("charlie", "charlie@example.com")

        mockMvc.get("/api/profiles?username=charlie") {
        }.andExpect {
            status { isOk() }
            jsonPath("$.userName") { value("charlie") }
            jsonPath("$.emailAddress") { value("charlie@example.com") }
        }
    }

    @Test
    fun `GET profile by username returns 404 when not found`() {
        mockMvc.get("/api/profiles?username=nonexistent") {
        }.andExpect {
            status { isNotFound() }
            jsonPath("$.status") { value(404) }
        }
    }

    @Test
    fun `PUT update profile updates emailAddress and bio`() {
        val created = createProfile("dave", "dave@example.com", "Original bio")

        val updateRequest = UpdateProfileRequest(
            emailAddress = "dave.updated@example.com",
            bio = "Updated bio"
        )

        mockMvc.put("/api/profiles/${created.id}") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(updateRequest)
        }.andExpect {
            status { isOk() }
            jsonPath("$.id") { value(created.id) }
            jsonPath("$.userName") { value("dave") }
            jsonPath("$.emailAddress") { value("dave.updated@example.com") }
            jsonPath("$.bio") { value("Updated bio") }
        }
    }

    @Test
    fun `PUT update profile returns 404 when profile not found`() {
        val updateRequest = UpdateProfileRequest(emailAddress = "x@example.com", bio = null)

        mockMvc.put("/api/profiles/99999") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(updateRequest)
        }.andExpect {
            status { isNotFound() }
        }
    }

    @Test
    fun `POST with duplicate userName returns 409`() {
        createProfile("eve", "eve@example.com")

        val duplicate = CreateProfileRequest(
            userName = "eve",
            emailAddress = "eve2@example.com"
        )

        mockMvc.post("/api/profiles") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(duplicate)
        }.andExpect {
            status { isConflict() }
            jsonPath("$.status") { value(409) }
        }
    }

    @Test
    fun `POST with blank userName returns 400`() {
        val request = mapOf("userName" to "", "emailAddress" to "test@example.com")

        mockMvc.post("/api/profiles") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(request)
        }.andExpect {
            status { isBadRequest() }
        }
    }

    @Test
    fun `PUT update profile can clear bio`() {
        val created = createProfile("frank", "frank@example.com", "Initial bio")

        val updateRequest = UpdateProfileRequest(emailAddress = "frank@example.com", bio = null)

        mockMvc.put("/api/profiles/${created.id}") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(updateRequest)
        }.andExpect {
            status { isOk() }
            jsonPath("$.bio") { doesNotExist() }
        }
    }

    private fun createProfile(
        userName: String,
        emailAddress: String,
        bio: String? = null
    ): UserProfileResponse {
        val request = CreateProfileRequest(userName = userName, emailAddress = emailAddress, bio = bio)
        val result = mockMvc.post("/api/profiles") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(request)
        }.andExpect {
            status { isCreated() }
        }.andReturn()

        return objectMapper.readValue(result.response.contentAsString, UserProfileResponse::class.java)
    }
}
