package br.com.xadrezmat.core.di

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import br.com.xadrezmat.core.database.MathDao
import br.com.xadrezmat.core.database.SchoolDao
import br.com.xadrezmat.core.database.StudentDao
import br.com.xadrezmat.core.database.XadrezMatDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): XadrezMatDatabase =
        Room.databaseBuilder(context, XadrezMatDatabase::class.java, "xadrezmat.db")
            .addMigrations(MIGRATION_1_2, MIGRATION_2_3).build()

    private val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL("CREATE TABLE IF NOT EXISTS `users` (`id` TEXT NOT NULL, `username` TEXT NOT NULL, `name` TEXT NOT NULL, `role` TEXT NOT NULL, `passwordHash` TEXT NOT NULL, `salt` TEXT NOT NULL, `active` INTEGER NOT NULL, PRIMARY KEY(`id`))")
            db.execSQL("CREATE TABLE IF NOT EXISTS `school_classes` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `grade` INTEGER NOT NULL, `shift` TEXT NOT NULL, `teacherId` TEXT, PRIMARY KEY(`id`))")
        }
    }

    private val MIGRATION_2_3 = object : Migration(2, 3) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL("CREATE TABLE IF NOT EXISTS `math_attempts` (`id` TEXT NOT NULL, `studentId` TEXT NOT NULL, `questionId` TEXT NOT NULL, `grade` INTEGER NOT NULL, `answer` INTEGER NOT NULL, `correct` INTEGER NOT NULL, `earnedPoints` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))")
        }
    }

    @Provides
    fun provideMathDao(database: XadrezMatDatabase): MathDao = database.mathDao()

    @Provides
    fun provideSchoolDao(database: XadrezMatDatabase): SchoolDao = database.schoolDao()

    @Provides
    fun provideStudentDao(database: XadrezMatDatabase): StudentDao = database.studentDao()
}
