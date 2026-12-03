package br.com.xadrezmat.feature.math;

import androidx.lifecycle.ViewModel;
import br.com.xadrezmat.core.database.MathAttemptEntity;
import br.com.xadrezmat.core.database.MathDao;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import java.util.UUID;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\bJ&\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2 = {"Lbr/com/xadrezmat/feature/math/MathViewModel;", "Landroidx/lifecycle/ViewModel;", "dao", "Lbr/com/xadrezmat/core/database/MathDao;", "<init>", "(Lbr/com/xadrezmat/core/database/MathDao;)V", "selectedId", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "attempts", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lbr/com/xadrezmat/core/database/MathAttemptEntity;", "getAttempts", "()Lkotlinx/coroutines/flow/StateFlow;", "selectStudent", "", "id", "answer", "questionId", "grade", "", "correct", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class MathViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final br.com.xadrezmat.core.database.MathDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> selectedId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<br.com.xadrezmat.core.database.MathAttemptEntity>> attempts = null;
    
    @javax.inject.Inject()
    public MathViewModel(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.MathDao dao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<br.com.xadrezmat.core.database.MathAttemptEntity>> getAttempts() {
        return null;
    }
    
    public final void selectStudent(@org.jetbrains.annotations.Nullable()
    java.lang.String id) {
    }
    
    public final void answer(@org.jetbrains.annotations.NotNull()
    java.lang.String questionId, int grade, int answer, boolean correct) {
    }
}