package br.com.xadrezmat.feature.school;

import androidx.lifecycle.ViewModel;
import br.com.xadrezmat.core.database.*;
import br.com.xadrezmat.core.security.PasswordSecurity;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import java.util.UUID;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u001d\u001a\u00020\u001eJ+\u0010\u001f\u001a\u00020 2\u001c\u0010!\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0#\u0012\u0006\u0012\u0004\u0018\u00010$0\"H\u0002\u00a2\u0006\u0002\u0010%J\u001e\u0010&\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u001bJ\u0016\u0010*\u001a\u00020 2\u0006\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u001bJ\u0006\u0010+\u001a\u00020\u001eJ\u001e\u0010,\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u001bJ\u0016\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020\u0018J\u000e\u00100\u001a\u00020 2\u0006\u0010.\u001a\u00020\u001bJ(\u00101\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u001b2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u001b2\b\u00105\u001a\u0004\u0018\u00010\u001bJ\u000e\u00106\u001a\u00020 2\u0006\u00107\u001a\u00020\u001bJ \u00108\u001a\u00020 2\u0006\u0010\'\u001a\u00020\u001b2\u0006\u00102\u001a\u0002032\b\u00107\u001a\u0004\u0018\u00010\u001bJ\u0018\u00109\u001a\u00020 2\u0006\u0010:\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u00010\u001bJ\u000e\u0010;\u001a\u00020 2\u0006\u0010<\u001a\u00020\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR.\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00132\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0013@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016\u00a8\u0006="}, d2 = {"Lbr/com/xadrezmat/feature/school/SchoolViewModel;", "Landroidx/lifecycle/ViewModel;", "dao", "Lbr/com/xadrezmat/core/database/SchoolDao;", "<init>", "(Lbr/com/xadrezmat/core/database/SchoolDao;)V", "users", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lbr/com/xadrezmat/core/database/UserEntity;", "getUsers", "()Lkotlinx/coroutines/flow/StateFlow;", "classes", "Lbr/com/xadrezmat/core/database/SchoolClassEntity;", "getClasses", "students", "Lbr/com/xadrezmat/core/database/StudentEntity;", "getStudents", "value", "Lkotlinx/coroutines/flow/MutableStateFlow;", "currentUser", "getCurrentUser", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "initialized", "", "getInitialized", "message", "", "getMessage", "dismiss", "", "runTask", "Lkotlinx/coroutines/Job;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/Job;", "setup", "name", "username", "password", "login", "logout", "addTeacher", "setTeacherActive", "userId", "active", "deleteTeacher", "addClass", "grade", "", "shift", "teacherId", "deleteClass", "classId", "addStudent", "moveStudent", "student", "deleteStudent", "studentId", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SchoolViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final br.com.xadrezmat.core.database.SchoolDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<br.com.xadrezmat.core.database.UserEntity>> users = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<br.com.xadrezmat.core.database.SchoolClassEntity>> classes = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<br.com.xadrezmat.core.database.StudentEntity>> students = null;
    @org.jetbrains.annotations.NotNull()
    private kotlinx.coroutines.flow.MutableStateFlow<br.com.xadrezmat.core.database.UserEntity> currentUser;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> initialized = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> message = null;
    
    @javax.inject.Inject()
    public SchoolViewModel(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.SchoolDao dao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<br.com.xadrezmat.core.database.UserEntity>> getUsers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<br.com.xadrezmat.core.database.SchoolClassEntity>> getClasses() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<br.com.xadrezmat.core.database.StudentEntity>> getStudents() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.MutableStateFlow<br.com.xadrezmat.core.database.UserEntity> getCurrentUser() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> getInitialized() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getMessage() {
        return null;
    }
    
    public final void dismiss() {
    }
    
    private final kotlinx.coroutines.Job runTask(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> block) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job setup(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    java.lang.String password) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job login(@org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    java.lang.String password) {
        return null;
    }
    
    public final void logout() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job addTeacher(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    java.lang.String password) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job setTeacherActive(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, boolean active) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job deleteTeacher(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job addClass(@org.jetbrains.annotations.NotNull()
    java.lang.String name, int grade, @org.jetbrains.annotations.NotNull()
    java.lang.String shift, @org.jetbrains.annotations.Nullable()
    java.lang.String teacherId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job deleteClass(@org.jetbrains.annotations.NotNull()
    java.lang.String classId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job addStudent(@org.jetbrains.annotations.NotNull()
    java.lang.String name, int grade, @org.jetbrains.annotations.Nullable()
    java.lang.String classId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job moveStudent(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.StudentEntity student, @org.jetbrains.annotations.Nullable()
    java.lang.String classId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job deleteStudent(@org.jetbrains.annotations.NotNull()
    java.lang.String studentId) {
        return null;
    }
}