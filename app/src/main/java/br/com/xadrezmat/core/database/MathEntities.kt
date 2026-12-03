package br.com.xadrezmat.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "math_attempts")
data class MathAttemptEntity(
    @PrimaryKey val id: String,
    val studentId: String,
    val questionId: String,
    val grade: Int,
    val answer: Int,
    val correct: Boolean,
    val earnedPoints: Int,
    val createdAt: Long
)
