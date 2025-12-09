package lt.viko.eif.fitnesstracker.controller

import com.fasterxml.jackson.databind.ObjectMapper
import lt.viko.eif.fitnesstracker.dto.AuthRequest
import lt.viko.eif.fitnesstracker.dto.RegisterRequest
import lt.viko.eif.fitnesstracker.entity.User
import lt.viko.eif.fitnesstracker.repository.UserRepository
import lt.viko.eif.fitnesstracker.security.JwtTokenProvider
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*
import org.springframework.transaction.annotation.Transactional

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AuthControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @Autowired
    private lateinit var userRepository: UserRepository

    @Autowired
    private lateinit var passwordEncoder: PasswordEncoder

    @BeforeEach
    fun setup() {
        userRepository.deleteAll()
    }

    @Test
    fun `should register new user successfully`() {
        val request = RegisterRequest(
            email = "newuser@test.com",
            password = "password123",
            firstName = "John",
            lastName = "Doe"
        )

        mockMvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.token").exists())
            .andExpect(jsonPath("$.user.email").value("newuser@test.com"))
            .andExpect(jsonPath("$.user.firstName").value("John"))
            .andExpect(jsonPath("$.user.lastName").value("Doe"))
            .andExpect(jsonPath("$.user.isActive").value(true))
    }

    @Test
    fun `should fail registration with duplicate email`() {
        // Create existing user
        val existingUser = User(
            email = "existing@test.com",
            password = passwordEncoder.encode("password"),
            firstName = "Existing",
            lastName = "User",
            role = "USER",
            isActive = true
        )
        userRepository.save(existingUser)

        val request = RegisterRequest(
            email = "existing@test.com",
            password = "password123",
            firstName = "John",
            lastName = "Doe"
        )

        mockMvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(status().isBadRequest)
    }

    @Test
    fun `should fail registration with invalid email`() {
        val request = RegisterRequest(
            email = "invalid-email",
            password = "password123",
            firstName = "John",
            lastName = "Doe"
        )

        mockMvc.perform(
            post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(status().isBadRequest)
    }

    @Test
    fun `should login successfully with valid credentials`() {
        // Create user
        val user = User(
            email = "user@test.com",
            password = passwordEncoder.encode("password123"),
            firstName = "Test",
            lastName = "User",
            role = "USER",
            isActive = true
        )
        userRepository.save(user)

        val request = AuthRequest(
            email = "user@test.com",
            password = "password123"
        )

        mockMvc.perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.token").exists())
            .andExpect(jsonPath("$.user.email").value("user@test.com"))
            .andExpect(jsonPath("$.user.firstName").value("Test"))
    }

    @Test
    fun `should fail login with wrong password`() {
        // Create user
        val user = User(
            email = "user@test.com",
            password = passwordEncoder.encode("correctpassword"),
            firstName = "Test",
            lastName = "User",
            role = "USER",
            isActive = true
        )
        userRepository.save(user)

        val request = AuthRequest(
            email = "user@test.com",
            password = "wrongpassword"
        )

        mockMvc.perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(status().isUnauthorized)
    }

    @Test
    fun `should fail login with non-existent user`() {
        val request = AuthRequest(
            email = "nonexistent@test.com",
            password = "password123"
        )

        mockMvc.perform(
            post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(status().isUnauthorized)
    }
}
