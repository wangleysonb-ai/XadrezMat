package br.com.xadrezmat.core.sync;

import br.com.xadrezmat.core.database.XadrezMatDatabase;
import javax.inject.Inject;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lbr/com/xadrezmat/core/sync/AttemptSyncRepository;", "", "database", "Lbr/com/xadrezmat/core/database/XadrezMatDatabase;", "<init>", "(Lbr/com/xadrezmat/core/database/XadrezMatDatabase;)V", "exportJson", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importJson", "", "json", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class AttemptSyncRepository {
    @org.jetbrains.annotations.NotNull()
    private final br.com.xadrezmat.core.database.XadrezMatDatabase database = null;
    
    @javax.inject.Inject()
    public AttemptSyncRepository(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.XadrezMatDatabase database) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object exportJson(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    /**
     * Idempotent import: immutable attempts identified by UUID; duplicates ignored.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object importJson(@org.jetbrains.annotations.NotNull()
    java.lang.String json, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
}