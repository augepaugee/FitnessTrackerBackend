package lt.viko.eif.fitnesstracker.repository

import lt.viko.eif.fitnesstracker.entity.User
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager
import org.springframework.test.context.ActiveProfiles

@DataJpaTest
@ActiveProfiles("test")
class UserRepositoryTest {

    @Autowired
    private lateinit var entityManager: TestEntityManager

    @Autowired
    private lateinit var userRepository: UserRepository

    @BeforeEach
    fun setup() {
        userRepository.deleteAll()
    }

    @Test
    fun `should find user by email`() {
        val user = User(
            email = "test@example.com",
            password = "encodedPassword",
            firstName = "Test",
            lastName = "User",
            role = "USER",
            isActive = true
        )
        entityManager.persist(user)
        entityManager.flush()

        val found = userRepository.findByEmail("test@example.com")

        assertTrue(found.isPresent)
        assertEquals("test@example.com", found.get().email)
        assertEquals("Test", found.get().firstName)
    }

    @Test
    fun `should return null for non-existent email`() {
        val found = userRepository.findByEmail("nonexistent@example.com")

        assertFalse(found.isPresent)
    }

    @Test
    fun `should check if email exists`() {
        val user = User(
            email = "existing@example.com",
            password = "encodedPassword",
            firstName = "Existing",
            lastName = "User",
            role = "USER",
            isActive = true
        )
        entityManager.persist(user)
        entityManager.flush()

        val exists = userRepository.existsByEmail("existing@example.com")
        val notExists = userRepository.existsByEmail("nonexistent@example.com")

        assertTrue(exists)
        assertFalse(notExists)
    }

    @Test
    fun `should save new user`() {
        val user = User(
            email = "newuser@example.com",
            password = "encodedPassword",
            firstName = "New",
            lastName = "User",
            role = "USER",
            isActive = true
        )

        val saved = userRepository.save(user)

        assertNotNull(saved.id)
        assertEquals("newuser@example.com", saved.email)
        
        val found = userRepository.findByEmail("newuser@example.com")
        assertTrue(found.isPresent)
    }

    @Test
    fun `should update existing user`() {
        val user = User(
            email = "update@example.com",
            password = "oldPassword",
            firstName = "Old",
            lastName = "Name",
            role = "USER",
            isActive = true
        )
        entityManager.persist(user)
        entityManager.flush()

        val updatedUser = user.copy(firstName = "New", lastName = "Name")
        userRepository.save(updatedUser)
        entityManager.flush()
        entityManager.clear()

        val updated = userRepository.findByEmail("update@example.com")
        assertTrue(updated.isPresent)
        assertEquals("New", updated.get().firstName)
        assertEquals("Name", updated.get().lastName)
    }
}
