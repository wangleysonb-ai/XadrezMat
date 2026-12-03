package br.com.xadrezmat.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "students")
data class StudentEntity(
    @PrimaryKey val id: String,
    val displayName: String,
    val grade: Int,
    val classId: String?,
    val updatedAt: Long
)
