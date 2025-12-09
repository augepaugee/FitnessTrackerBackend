package lt.viko.eif.fitnesstracker.repository

import lt.viko.eif.fitnesstracker.entity.Workout
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface WorkoutRepository : JpaRepository<Workout, String> {
    fun findByUserId(userId: String): List<Workout>
}
