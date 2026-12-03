package br.com.xadrezmat.feature.reports;

import androidx.lifecycle.ViewModel;
import br.com.xadrezmat.core.database.*;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\r"}, d2 = {"Lbr/com/xadrezmat/feature/reports/ReportsViewModel;", "Landroidx/lifecycle/ViewModel;", "schoolDao", "Lbr/com/xadrezmat/core/database/SchoolDao;", "mathDao", "Lbr/com/xadrezmat/core/database/MathDao;", "<init>", "(Lbr/com/xadrezmat/core/database/SchoolDao;Lbr/com/xadrezmat/core/database/MathDao;)V", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lbr/com/xadrezmat/feature/reports/ReportState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ReportsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<br.com.xadrezmat.feature.reports.ReportState> state = null;
    
    @javax.inject.Inject()
    public ReportsViewModel(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.SchoolDao schoolDao, @org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.MathDao mathDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<br.com.xadrezmat.feature.reports.ReportState> getState() {
        return null;
    }
}