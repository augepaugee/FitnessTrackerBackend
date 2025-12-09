package lt.viko.eif.fitnesstracker.entity

import jakarta.persistence.*

@Entity
@Table(name = "workouts")
data class Workout(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: String? = null,
    
    @Column(nullable = false)
    val userId: String,
    
    @Column(nullable = false)
    val name: String,
    
    @Column(length = 1000)
    val description: String,
    
    @Column(columnDefinition = "TEXT")
    val exercises: String, // JSON string
    
    val isTemplate: Boolean = false,
    val category: String? = null
)
