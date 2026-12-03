package br.com.xadrezmat.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(@PrimaryKey val id: String, val username: String, val name: String, val role: String, val passwordHash: String, val salt: String, val active: Boolean = true)

@Entity(tableName = "school_classes")
data class SchoolClassEntity(@PrimaryKey val id: String, val name: String, val grade: Int, val shift: String, val teacherId: String? = null)
