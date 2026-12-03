package br.com.xadrezmat.core.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@kotlin.Metadata(mv = {2, 1, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&\u00a8\u0006\n"}, d2 = {"Lbr/com/xadrezmat/core/database/XadrezMatDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "studentDao", "Lbr/com/xadrezmat/core/database/StudentDao;", "schoolDao", "Lbr/com/xadrezmat/core/database/SchoolDao;", "mathDao", "Lbr/com/xadrezmat/core/database/MathDao;", "app_debug"})
@androidx.room.Database(entities = {br.com.xadrezmat.core.database.StudentEntity.class, br.com.xadrezmat.core.database.UserEntity.class, br.com.xadrezmat.core.database.SchoolClassEntity.class, br.com.xadrezmat.core.database.MathAttemptEntity.class}, version = 3, exportSchema = false)
public abstract class XadrezMatDatabase extends androidx.room.RoomDatabase {
    
    public XadrezMatDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract br.com.xadrezmat.core.database.StudentDao studentDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract br.com.xadrezmat.core.database.SchoolDao schoolDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract br.com.xadrezmat.core.database.MathDao mathDao();
}