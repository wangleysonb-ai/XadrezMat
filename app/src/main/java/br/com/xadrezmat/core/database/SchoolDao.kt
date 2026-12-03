package br.com.xadrezmat.core.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface SchoolDao {

    // USUÁRIOS

    @Query("SELECT * FROM users ORDER BY name")
    fun observeUsers(): Flow<List<UserEntity>>

    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    suspend fun byUsername(username: String): UserEntity?

    @Query("SELECT COUNT(*) FROM users")
    suspend fun userCount(): Int

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertUser(user: UserEntity)

    // ATIVAR OU BLOQUEAR PROFESSOR

    @Query(
        """
        UPDATE users
        SET active = :active
        WHERE id = :userId
        AND role = 'TEACHER'
        """
    )
    suspend fun updateTeacherStatus(
        userId: String,
        active: Boolean
    ): Int

    // EXCLUIR PROFESSOR - NOVO
    @Query("DELETE FROM users WHERE id = :userId")
    suspend fun deleteUserById(userId: String)

    // TURMAS

    @Query("SELECT * FROM school_classes ORDER BY grade, name")
    fun observeClasses(): Flow<List<SchoolClassEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertClass(value: SchoolClassEntity)

    @Query("DELETE FROM school_classes WHERE id = :id")
    suspend fun deleteClass(id: String)

    // Alias para compatibilidade com ViewModel
    @Query("DELETE FROM school_classes WHERE id = :classId")
    suspend fun deleteClassById(classId: String)

    @Query("SELECT COUNT(*) FROM students WHERE classId = :id")
    suspend fun countStudentsInClass(id: String): Int

    // LIMPAR VÍNCULO QUANDO EXCLUIR TURMA - NOVO
    @Query("UPDATE students SET classId = NULL, updatedAt = :updatedAt WHERE classId = :classId")
    suspend fun clearClassFromStudents(classId: String, updatedAt: Long = System.currentTimeMillis())

    // ESTUDANTES

    @Query("SELECT * FROM students ORDER BY displayName")
    fun observeStudents(): Flow<List<StudentEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertStudent(value: StudentEntity)

    @Query(
        """
        UPDATE students
        SET classId = :classId,
            updatedAt = :updatedAt
        WHERE id = :studentId
        """
    )
    suspend fun changeClass(
        studentId: String,
        classId: String?,
        updatedAt: Long
    )

    // EXCLUIR ESTUDANTE - NOVO
    @Query("DELETE FROM students WHERE id = :studentId")
    suspend fun deleteStudentById(studentId: String)
}