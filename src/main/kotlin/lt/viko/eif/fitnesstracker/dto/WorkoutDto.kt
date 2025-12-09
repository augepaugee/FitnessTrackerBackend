package lt.viko.eif.fitnesstracker.dto

data class WorkoutDto(
    val id: String?,
    val userId: String,
    val name: String,
    val description: String,
    val exercises: String,
    val isTemplate: Boolean = false,
    val category: String? = null
)

data class CreateWorkoutRequest(
    val name: String,
    val description: String,
    val exercises: String,
    val isTemplate: Boolean = false,
    val category: String? = null
)
