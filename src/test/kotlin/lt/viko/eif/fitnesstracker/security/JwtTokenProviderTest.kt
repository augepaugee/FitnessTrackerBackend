package lt.viko.eif.fitnesstracker.security

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.ActiveProfiles

@SpringBootTest
@ActiveProfiles("test")
class JwtTokenProviderTest {

    @Autowired
    private lateinit var jwtTokenProvider: JwtTokenProvider

    @Test
    fun `should generate valid JWT token`() {
        val email = "test@example.com"

        val token = jwtTokenProvider.generateToken(email)

        assertNotNull(token)
        assertTrue(token.isNotEmpty())
        assertTrue(token.split(".").size == 3) // JWT has 3 parts
    }

    @Test
    fun `should validate valid token`() {
        val email = "test@example.com"
        val token = jwtTokenProvider.generateToken(email)

        val isValid = jwtTokenProvider.validateToken(token)

        assertTrue(isValid)
    }

    @Test
    fun `should extract email from token`() {
        val email = "test@example.com"
        val token = jwtTokenProvider.generateToken(email)

        val extractedEmail = jwtTokenProvider.getEmailFromToken(token)

        assertEquals(email, extractedEmail)
    }

    @Test
    fun `should invalidate token with invalid signature`() {
        val token = jwtTokenProvider.generateToken("test@example.com")
        
        // Tamper with the token
        val tamperedToken = token.substring(0, token.length - 5) + "AAAAA"

        val isValid = jwtTokenProvider.validateToken(tamperedToken)

        assertFalse(isValid)
    }

    @Test
    fun `should invalidate malformed token`() {
        val malformedToken = "not.a.valid.jwt.token"

        val isValid = jwtTokenProvider.validateToken(malformedToken)

        assertFalse(isValid)
    }

    @Test
    fun `should handle empty token`() {
        val isValid = jwtTokenProvider.validateToken("")

        assertFalse(isValid)
    }
}
