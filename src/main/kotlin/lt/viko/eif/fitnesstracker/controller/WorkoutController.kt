package lt.viko.eif.fitnesstracker.controller

import lt.viko.eif.fitnesstracker.dto.CreateWorkoutRequest
import lt.viko.eif.fitnesstracker.dto.WorkoutDto
import lt.viko.eif.fitnesstracker.entity.Workout
import lt.viko.eif.fitnesstracker.repository.WorkoutRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/workouts")
class WorkoutController(
    private val workoutRepository: WorkoutRepository
) {
    
    @GetMapping
    fun getAllWorkouts(@RequestParam userId: String): ResponseEntity<List<WorkoutDto>> {
        val workouts = workoutRepository.findByUserId(userId)
        return ResponseEntity.ok(workouts.map { it.toDto() })
    }
    
    @GetMapping("/{id}")
    fun getWorkout(@PathVariable id: String): ResponseEntity<WorkoutDto> {
        val workout = workoutRepository.findById(id)
            .orElseThrow { RuntimeException("Workout not found") }
        return ResponseEntity.ok(workout.toDto())
    }
    
    @PostMapping
    fun createWorkout(@RequestBody request: CreateWorkoutRequest, @RequestParam userId: String): ResponseEntity<WorkoutDto> {
        val workout = Workout(
            userId = userId,
            name = request.name,
            description = request.description,
            exercises = request.exercises,
            isTemplate = request.isTemplate,
            category = request.category
        )
        
        val saved = workoutRepository.save(workout)
        return ResponseEntity.ok(saved.toDto())
    }
    
    @DeleteMapping("/{id}")
    fun deleteWorkout(@PathVariable id: String): ResponseEntity<Void> {
        workoutRepository.deleteById(id)
        return ResponseEntity.noContent().build()
    }
    
    private fun Workout.toDto() = WorkoutDto(
        id = id,
        userId = userId,
        name = name,
        description = description,
        exercises = exercises,
        isTemplate = isTemplate,
        category = category
    )
}
