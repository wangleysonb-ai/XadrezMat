package br.com.xadrezmat.core.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentDao {
    @Query("SELECT * FROM students ORDER BY displayName")
    fun observeAll(): Flow<List<StudentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(student: StudentEntity)

    // NOVO: EXCLUIR ESTUDANTE
    @Query("DELETE FROM students WHERE id = :studentId")
    suspend fun deleteById(studentId: String)

    @Query("DELETE FROM students")
    suspend fun deleteAll()
}