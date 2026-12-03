package br.com.xadrezmat.core.database;

import androidx.room.*;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\'J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u00a7@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u0014\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00040\u0003H\'J\u0016\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0018H\u00a7@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010 \u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ \u0010!\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020#H\u00a7@\u00a2\u0006\u0002\u0010$J\u0014\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00040\u0003H\'J\u0016\u0010\'\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020&H\u00a7@\u00a2\u0006\u0002\u0010(J(\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\u0006\u0010\"\u001a\u00020#H\u00a7@\u00a2\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\t\u00a8\u0006-"}, d2 = {"Lbr/com/xadrezmat/core/database/SchoolDao;", "", "observeUsers", "Lkotlinx/coroutines/flow/Flow;", "", "Lbr/com/xadrezmat/core/database/UserEntity;", "byUsername", "username", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertUser", "", "user", "(Lbr/com/xadrezmat/core/database/UserEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTeacherStatus", "userId", "active", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteUserById", "observeClasses", "Lbr/com/xadrezmat/core/database/SchoolClassEntity;", "insertClass", "value", "(Lbr/com/xadrezmat/core/database/SchoolClassEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteClass", "id", "deleteClassById", "classId", "countStudentsInClass", "clearClassFromStudents", "updatedAt", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeStudents", "Lbr/com/xadrezmat/core/database/StudentEntity;", "insertStudent", "(Lbr/com/xadrezmat/core/database/StudentEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changeClass", "studentId", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteStudentById", "app_debug"})
@androidx.room.Dao()
public abstract interface SchoolDao {
    
    @androidx.room.Query(value = "SELECT * FROM users ORDER BY name")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<br.com.xadrezmat.core.database.UserEntity>> observeUsers();
    
    @androidx.room.Query(value = "SELECT * FROM users WHERE username = :username LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object byUsername(@org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super br.com.xadrezmat.core.database.UserEntity> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM users")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object userCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Insert(onConflict = 3)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertUser(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.UserEntity user, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "\n        UPDATE users\n        SET active = :active\n        WHERE id = :userId\n        AND role = \'TEACHER\'\n        ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateTeacherStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, boolean active, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "DELETE FROM users WHERE id = :userId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteUserById(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM school_classes ORDER BY grade, name")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<br.com.xadrezmat.core.database.SchoolClassEntity>> observeClasses();
    
    @androidx.room.Insert(onConflict = 3)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertClass(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.SchoolClassEntity value, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM school_classes WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteClass(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM school_classes WHERE id = :classId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteClassById(@org.jetbrains.annotations.NotNull()
    java.lang.String classId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM students WHERE classId = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object countStudentsInClass(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "UPDATE students SET classId = NULL, updatedAt = :updatedAt WHERE classId = :classId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clearClassFromStudents(@org.jetbrains.annotations.NotNull()
    java.lang.String classId, long updatedAt, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM students ORDER BY displayName")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<br.com.xadrezmat.core.database.StudentEntity>> observeStudents();
    
    @androidx.room.Insert(onConflict = 3)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertStudent(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.StudentEntity value, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "\n        UPDATE students\n        SET classId = :classId,\n            updatedAt = :updatedAt\n        WHERE id = :studentId\n        ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object changeClass(@org.jetbrains.annotations.NotNull()
    java.lang.String studentId, @org.jetbrains.annotations.Nullable()
    java.lang.String classId, long updatedAt, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM students WHERE id = :studentId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteStudentById(@org.jetbrains.annotations.NotNull()
    java.lang.String studentId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @kotlin.Metadata(mv = {2, 1, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}