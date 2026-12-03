package br.com.xadrezmat.feature.reports;

import androidx.lifecycle.ViewModel;
import br.com.xadrezmat.core.database.*;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u00a2\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H\u00c6\u0003J9\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f\u00a8\u0006\u001a"}, d2 = {"Lbr/com/xadrezmat/feature/reports/ReportState;", "", "rows", "", "Lbr/com/xadrezmat/feature/reports/ReportRow;", "classes", "Lbr/com/xadrezmat/core/database/SchoolClassEntity;", "attempts", "Lbr/com/xadrezmat/core/database/MathAttemptEntity;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getRows", "()Ljava/util/List;", "getClasses", "getAttempts", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
public final class ReportState {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<br.com.xadrezmat.feature.reports.ReportRow> rows = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<br.com.xadrezmat.core.database.SchoolClassEntity> classes = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<br.com.xadrezmat.core.database.MathAttemptEntity> attempts = null;
    
    public ReportState(@org.jetbrains.annotations.NotNull()
    java.util.List<br.com.xadrezmat.feature.reports.ReportRow> rows, @org.jetbrains.annotations.NotNull()
    java.util.List<br.com.xadrezmat.core.database.SchoolClassEntity> classes, @org.jetbrains.annotations.NotNull()
    java.util.List<br.com.xadrezmat.core.database.MathAttemptEntity> attempts) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<br.com.xadrezmat.feature.reports.ReportRow> getRows() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<br.com.xadrezmat.core.database.SchoolClassEntity> getClasses() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<br.com.xadrezmat.core.database.MathAttemptEntity> getAttempts() {
        return null;
    }
    
    public ReportState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<br.com.xadrezmat.feature.reports.ReportRow> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<br.com.xadrezmat.core.database.SchoolClassEntity> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<br.com.xadrezmat.core.database.MathAttemptEntity> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final br.com.xadrezmat.feature.reports.ReportState copy(@org.jetbrains.annotations.NotNull()
    java.util.List<br.com.xadrezmat.feature.reports.ReportRow> rows, @org.jetbrains.annotations.NotNull()
    java.util.List<br.com.xadrezmat.core.database.SchoolClassEntity> classes, @org.jetbrains.annotations.NotNull()
    java.util.List<br.com.xadrezmat.core.database.MathAttemptEntity> attempts) {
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