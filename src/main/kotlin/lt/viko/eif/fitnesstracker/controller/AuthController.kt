package lt.viko.eif.fitnesstracker.controller

import lt.viko.eif.fitnesstracker.dto.*
import lt.viko.eif.fitnesstracker.entity.User
import lt.viko.eif.fitnesstracker.repository.UserRepository
import lt.viko.eif.fitnesstracker.security.JwtTokenProvider
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtTokenProvider: JwtTokenProvider
) {
    
    @PostMapping("/register")
    fun register(@RequestBody request: RegisterRequest): ResponseEntity<AuthResponse> {
        if (userRepository.existsByEmail(request.email)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build()
        }
        
        val user = User(
            email = request.email,
            password = passwordEncoder.encode(request.password),
            firstName = request.firstName,
            lastName = request.lastName
        )
        
        val savedUser = userRepository.save(user)
        val token = jwtTokenProvider.generateToken(savedUser.email)
        
        return ResponseEntity.ok(
            AuthResponse(
                token = token,
                user = UserDto(
                    id = savedUser.id!!,
                    email = savedUser.email,
                    firstName = savedUser.firstName,
                    lastName = savedUser.lastName,
                    role = savedUser.role,
                    isActive = savedUser.isActive
                )
            )
        )
    }
    
    @PostMapping("/login")
    fun login(@RequestBody request: AuthRequest): ResponseEntity<AuthResponse> {
        val user = userRepository.findByEmail(request.email)
            .orElseThrow { RuntimeException("User not found") }
        
        if (!passwordEncoder.matches(request.password, user.password)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()
        }
        
        val token = jwtTokenProvider.generateToken(user.email)
        
        return ResponseEntity.ok(
            AuthResponse(
                token = token,
                user = UserDto(
                    id = user.id!!,
                    email = user.email,
                    firstName = user.firstName,
                    lastName = user.lastName,
                    role = user.role,
                    isActive = user.isActive
                )
            )
        )
    }
}
