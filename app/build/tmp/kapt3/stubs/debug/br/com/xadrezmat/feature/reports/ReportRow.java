package br.com.xadrezmat.feature.reports;

import androidx.lifecycle.ViewModel;
import br.com.xadrezmat.core.database.*;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

/**
 * Estatísticas derivadas de tentativas persistidas; não altera os resultados originais.
 */
@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0007H\u00c6\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020\u0007H\u00d6\u0001J\t\u0010 \u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011\u00a8\u0006!"}, d2 = {"Lbr/com/xadrezmat/feature/reports/ReportRow;", "", "student", "Lbr/com/xadrezmat/core/database/StudentEntity;", "className", "", "attempts", "", "correct", "points", "<init>", "(Lbr/com/xadrezmat/core/database/StudentEntity;Ljava/lang/String;III)V", "getStudent", "()Lbr/com/xadrezmat/core/database/StudentEntity;", "getClassName", "()Ljava/lang/String;", "getAttempts", "()I", "getCorrect", "getPoints", "rate", "getRate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class ReportRow {
    @org.jetbrains.annotations.NotNull()
    private final br.com.xadrezmat.core.database.StudentEntity student = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String className = null;
    private final int attempts = 0;
    private final int correct = 0;
    private final int points = 0;
    
    public ReportRow(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.StudentEntity student, @org.jetbrains.annotations.NotNull()
    java.lang.String className, int attempts, int correct, int points) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final br.com.xadrezmat.core.database.StudentEntity getStudent() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getClassName() {
        return null;
    }
    
    public final int getAttempts() {
        return 0;
    }
    
    public final int getCorrect() {
        return 0;
    }
    
    public final int getPoints() {
        return 0;
    }
    
    public final int getRate() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final br.com.xadrezmat.core.database.StudentEntity component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    public final int component3() {
        return 0;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final int component5() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final br.com.xadrezmat.feature.reports.ReportRow copy(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.StudentEntity student, @org.jetbrains.annotations.NotNull()
    java.lang.String className, int attempts, int correct, int points) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}