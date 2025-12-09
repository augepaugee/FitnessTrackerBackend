package lt.viko.eif.fitnesstracker.security

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder

class PasswordEncoderTest {

    private val passwordEncoder = BCryptPasswordEncoder()

    @Test
    fun `should encode password`() {
        val rawPassword = "myPassword123"

        val encoded = passwordEncoder.encode(rawPassword)

        assertNotNull(encoded)
        assertNotEquals(rawPassword, encoded)
        assertTrue(encoded.startsWith("$2a$") || encoded.startsWith("$2b$"))
    }

    @Test
    fun `should match correct password`() {
        val rawPassword = "correctPassword"
        val encoded = passwordEncoder.encode(rawPassword)

        val matches = passwordEncoder.matches(rawPassword, encoded)

        assertTrue(matches)
    }

    @Test
    fun `should not match incorrect password`() {
        val rawPassword = "correctPassword"
        val wrongPassword = "wrongPassword"
        val encoded = passwordEncoder.encode(rawPassword)

        val matches = passwordEncoder.matches(wrongPassword, encoded)

        assertFalse(matches)
    }

    @Test
    fun `should generate different hashes for same password`() {
        val rawPassword = "samePassword"

        val encoded1 = passwordEncoder.encode(rawPassword)
        val encoded2 = passwordEncoder.encode(rawPassword)

        assertNotEquals(encoded1, encoded2)
        assertTrue(passwordEncoder.matches(rawPassword, encoded1))
        assertTrue(passwordEncoder.matches(rawPassword, encoded2))
    }

    @Test
    fun `should handle empty password`() {
        val emptyPassword = ""

        val encoded = passwordEncoder.encode(emptyPassword)

        assertNotNull(encoded)
        assertTrue(passwordEncoder.matches(emptyPassword, encoded))
    }

    @Test
    fun `should handle special characters in password`() {
        val specialPassword = "P@ssw0rd!#$%^&*()"

        val encoded = passwordEncoder.encode(specialPassword)

        assertTrue(passwordEncoder.matches(specialPassword, encoded))
        assertFalse(passwordEncoder.matches("P@ssw0rd", encoded))
    }
}
