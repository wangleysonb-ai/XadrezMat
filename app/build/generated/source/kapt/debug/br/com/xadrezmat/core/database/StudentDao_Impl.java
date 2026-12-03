package br.com.xadrezmat.core.database;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class StudentDao_Impl implements StudentDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<StudentEntity> __insertAdapterOfStudentEntity;

  public StudentDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfStudentEntity = new EntityInsertAdapter<StudentEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `students` (`id`,`displayName`,`grade`,`classId`,`updatedAt`) VALUES (?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final StudentEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getDisplayName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getDisplayName());
        }
        statement.bindLong(3, entity.getGrade());
        if (entity.getClassId() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getClassId());
        }
        statement.bindLong(5, entity.getUpdatedAt());
      }
    };
  }

  @Override
  public Object upsert(final StudentEntity student, final Continuation<? super Unit> $completion) {
    if (student == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfStudentEntity.insert(_connection, student);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<StudentEntity>> observeAll() {
    final String _sql = "SELECT * FROM students ORDER BY displayName";
    return FlowUtil.createFlow(__db, false, new String[] {"students"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfDisplayName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "displayName");
        final int _columnIndexOfGrade = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "grade");
        final int _columnIndexOfClassId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "classId");
        final int _columnIndexOfUpdatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "updatedAt");
        final List<StudentEntity> _result = new ArrayList<StudentEntity>();
        while (_stmt.step()) {
          final StudentEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpDisplayName;
          if (_stmt.isNull(_columnIndexOfDisplayName)) {
            _tmpDisplayName = null;
          } else {
            _tmpDisplayName = _stmt.getText(_columnIndexOfDisplayName);
          }
          final int _tmpGrade;
          _tmpGrade = (int) (_stmt.getLong(_columnIndexOfGrade));
          final String _tmpClassId;
          if (_stmt.isNull(_columnIndexOfClassId)) {
            _tmpClassId = null;
          } else {
            _tmpClassId = _stmt.getText(_columnIndexOfClassId);
          }
          final long _tmpUpdatedAt;
          _tmpUpdatedAt = _stmt.getLong(_columnIndexOfUpdatedAt);
          _item = new StudentEntity(_tmpId,_tmpDisplayName,_tmpGrade,_tmpClassId,_tmpUpdatedAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object deleteById(final String studentId, final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM students WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (studentId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, studentId);
        }
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteAll(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM students";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
