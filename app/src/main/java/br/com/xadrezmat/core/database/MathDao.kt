package br.com.xadrezmat.core.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MathDao {
    @Query("SELECT * FROM math_attempts ORDER BY createdAt DESC")
    fun allAttempts(): Flow<List<MathAttemptEntity>>
    @Insert(onConflict = OnConflictStrategy.IGNORE) suspend fun insertIgnore(attempt: MathAttemptEntity): Long
    @Insert suspend fun addAttempt(attempt: MathAttemptEntity)
    @Query("SELECT * FROM math_attempts WHERE studentId = :studentId ORDER BY createdAt DESC")
    fun attempts(studentId: String): Flow<List<MathAttemptEntity>>
}
