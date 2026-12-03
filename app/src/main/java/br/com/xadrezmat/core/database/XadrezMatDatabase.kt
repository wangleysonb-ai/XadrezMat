package br.com.xadrezmat.core.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [StudentEntity::class, UserEntity::class, SchoolClassEntity::class, MathAttemptEntity::class], version = 3, exportSchema = false)
abstract class XadrezMatDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao
    abstract fun schoolDao(): SchoolDao
    abstract fun mathDao(): MathDao
}
