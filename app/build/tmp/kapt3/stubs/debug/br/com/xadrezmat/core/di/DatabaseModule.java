package br.com.xadrezmat.core.di;

import android.content.Context;
import androidx.room.Room;
import androidx.sqlite.db.SupportSQLiteDatabase;
import br.com.xadrezmat.core.database.MathDao;
import br.com.xadrezmat.core.database.SchoolDao;
import br.com.xadrezmat.core.database.StudentDao;
import br.com.xadrezmat.core.database.XadrezMatDatabase;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0005H\u0007R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u000b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\n\u00a8\u0006\u0013"}, d2 = {"Lbr/com/xadrezmat/core/di/DatabaseModule;", "", "<init>", "()V", "provideDatabase", "Lbr/com/xadrezmat/core/database/XadrezMatDatabase;", "context", "Landroid/content/Context;", "MIGRATION_1_2", "Landroidx/room/migration/Migration;", "Landroidx/room/migration/Migration;", "MIGRATION_2_3", "provideMathDao", "Lbr/com/xadrezmat/core/database/MathDao;", "database", "provideSchoolDao", "Lbr/com/xadrezmat/core/database/SchoolDao;", "provideStudentDao", "Lbr/com/xadrezmat/core/database/StudentDao;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class DatabaseModule {
    @org.jetbrains.annotations.NotNull()
    private static final androidx.room.migration.Migration MIGRATION_1_2 = null;
    @org.jetbrains.annotations.NotNull()
    private static final androidx.room.migration.Migration MIGRATION_2_3 = null;
    @org.jetbrains.annotations.NotNull()
    public static final br.com.xadrezmat.core.di.DatabaseModule INSTANCE = null;
    
    private DatabaseModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final br.com.xadrezmat.core.database.XadrezMatDatabase provideDatabase(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final br.com.xadrezmat.core.database.MathDao provideMathDao(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.XadrezMatDatabase database) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final br.com.xadrezmat.core.database.SchoolDao provideSchoolDao(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.XadrezMatDatabase database) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final br.com.xadrezmat.core.database.StudentDao provideStudentDao(@org.jetbrains.annotations.NotNull()
    br.com.xadrezmat.core.database.XadrezMatDatabase database) {
        return null;
    }
}