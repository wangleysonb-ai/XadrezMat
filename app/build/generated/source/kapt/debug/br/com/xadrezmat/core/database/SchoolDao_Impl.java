package br.com.xadrezmat.core.database;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
import java.lang.Integer;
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
public final class SchoolDao_Impl implements SchoolDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<UserEntity> __insertAdapterOfUserEntity;

  private final EntityInsertAdapter<SchoolClassEntity> __insertAdapterOfSchoolClassEntity;

  private final EntityInsertAdapter<StudentEntity> __insertAdapterOfStudentEntity;

  public SchoolDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfUserEntity = new EntityInsertAdapter<UserEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `users` (`id`,`username`,`name`,`role`,`passwordHash`,`salt`,`active`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final UserEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getUsername() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getUsername());
        }
        if (entity.getName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getName());
        }
        if (entity.getRole() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getRole());
        }
        if (entity.getPasswordHash() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getPasswordHash());
        }
        if (entity.getSalt() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getSalt());
        }
        final int _tmp = entity.getActive() ? 1 : 0;
        statement.bindLong(7, _tmp);
      }
    };
    this.__insertAdapterOfSchoolClassEntity = new EntityInsertAdapter<SchoolClassEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `school_classes` (`id`,`name`,`grade`,`shift`,`teacherId`) VALUES (?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final SchoolClassEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getName());
        }
        statement.bindLong(3, entity.getGrade());
        if (entity.getShift() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getShift());
        }
        if (entity.getTeacherId() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getTeacherId());
        }
      }
    };
    this.__insertAdapterOfStudentEntity = new EntityInsertAdapter<StudentEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `students` (`id`,`displayName`,`grade`,`classId`,`updatedAt`) VALUES (?,?,?,?,?)";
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
  public Object insertUser(final UserEntity user, final Continuation<? super Unit> $completion) {
    if (user == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfUserEntity.insert(_connection, user);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object insertClass(final SchoolClassEntity value,
      final Continuation<? super Unit> $completion) {
    if (value == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfSchoolClassEntity.insert(_connection, value);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object insertStudent(final StudentEntity value,
      final Continuation<? super Unit> $completion) {
    if (value == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfStudentEntity.insert(_connection, value);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<UserEntity>> observeUsers() {
    final String _sql = "SELECT * FROM users ORDER BY name";
    return FlowUtil.createFlow(__db, false, new String[] {"users"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUsername = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "username");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfRole = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "role");
        final int _columnIndexOfPasswordHash = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "passwordHash");
        final int _columnIndexOfSalt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "salt");
        final int _columnIndexOfActive = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "active");
        final List<UserEntity> _result = new ArrayList<UserEntity>();
        while (_stmt.step()) {
          final UserEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpUsername;
          if (_stmt.isNull(_columnIndexOfUsername)) {
            _tmpUsername = null;
          } else {
            _tmpUsername = _stmt.getText(_columnIndexOfUsername);
          }
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpRole;
          if (_stmt.isNull(_columnIndexOfRole)) {
            _tmpRole = null;
          } else {
            _tmpRole = _stmt.getText(_columnIndexOfRole);
          }
          final String _tmpPasswordHash;
          if (_stmt.isNull(_columnIndexOfPasswordHash)) {
            _tmpPasswordHash = null;
          } else {
            _tmpPasswordHash = _stmt.getText(_columnIndexOfPasswordHash);
          }
          final String _tmpSalt;
          if (_stmt.isNull(_columnIndexOfSalt)) {
            _tmpSalt = null;
          } else {
            _tmpSalt = _stmt.getText(_columnIndexOfSalt);
          }
          final boolean _tmpActive;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfActive));
          _tmpActive = _tmp != 0;
          _item = new UserEntity(_tmpId,_tmpUsername,_tmpName,_tmpRole,_tmpPasswordHash,_tmpSalt,_tmpActive);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object byUsername(final String username,
      final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE username = ? LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (username == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, username);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUsername = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "username");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfRole = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "role");
        final int _columnIndexOfPasswordHash = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "passwordHash");
        final int _columnIndexOfSalt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "salt");
        final int _columnIndexOfActive = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "active");
        final UserEntity _result;
        if (_stmt.step()) {
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpUsername;
          if (_stmt.isNull(_columnIndexOfUsername)) {
            _tmpUsername = null;
          } else {
            _tmpUsername = _stmt.getText(_columnIndexOfUsername);
          }
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpRole;
          if (_stmt.isNull(_columnIndexOfRole)) {
            _tmpRole = null;
          } else {
            _tmpRole = _stmt.getText(_columnIndexOfRole);
          }
          final String _tmpPasswordHash;
          if (_stmt.isNull(_columnIndexOfPasswordHash)) {
            _tmpPasswordHash = null;
          } else {
            _tmpPasswordHash = _stmt.getText(_columnIndexOfPasswordHash);
          }
          final String _tmpSalt;
          if (_stmt.isNull(_columnIndexOfSalt)) {
            _tmpSalt = null;
          } else {
            _tmpSalt = _stmt.getText(_columnIndexOfSalt);
          }
          final boolean _tmpActive;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfActive));
          _tmpActive = _tmp != 0;
          _result = new UserEntity(_tmpId,_tmpUsername,_tmpName,_tmpRole,_tmpPasswordHash,_tmpSalt,_tmpActive);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object userCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM users";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Flow<List<SchoolClassEntity>> observeClasses() {
    final String _sql = "SELECT * FROM school_classes ORDER BY grade, name";
    return FlowUtil.createFlow(__db, false, new String[] {"school_classes"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfGrade = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "grade");
        final int _columnIndexOfShift = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "shift");
        final int _columnIndexOfTeacherId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "teacherId");
        final List<SchoolClassEntity> _result = new ArrayList<SchoolClassEntity>();
        while (_stmt.step()) {
          final SchoolClassEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final int _tmpGrade;
          _tmpGrade = (int) (_stmt.getLong(_columnIndexOfGrade));
          final String _tmpShift;
          if (_stmt.isNull(_columnIndexOfShift)) {
            _tmpShift = null;
          } else {
            _tmpShift = _stmt.getText(_columnIndexOfShift);
          }
          final String _tmpTeacherId;
          if (_stmt.isNull(_columnIndexOfTeacherId)) {
            _tmpTeacherId = null;
          } else {
            _tmpTeacherId = _stmt.getText(_columnIndexOfTeacherId);
          }
          _item = new SchoolClassEntity(_tmpId,_tmpName,_tmpGrade,_tmpShift,_tmpTeacherId);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object countStudentsInClass(final String id,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM students WHERE classId = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, id);
        }
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Flow<List<StudentEntity>> observeStudents() {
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
  public Object updateTeacherStatus(final String userId, final boolean active,
      final Continuation<? super Integer> $completion) {
    final String _sql = "\n"
            + "        UPDATE users\n"
            + "        SET active = ?\n"
            + "        WHERE id = ?\n"
            + "        AND role = 'TEACHER'\n"
            + "        ";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        final int _tmp = active ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        _stmt.step();
        return SQLiteConnectionUtil.getTotalChangedRows(_connection);
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteUserById(final String userId, final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM users WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteClass(final String id, final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM school_classes WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, id);
        }
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteClassById(final String classId,
      final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM school_classes WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (classId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, classId);
        }
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object clearClassFromStudents(final String classId, final long updatedAt,
      final Continuation<? super Unit> $completion) {
    final String _sql = "UPDATE students SET classId = NULL, updatedAt = ? WHERE classId = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, updatedAt);
        _argIndex = 2;
        if (classId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, classId);
        }
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object changeClass(final String studentId, final String classId, final long updatedAt,
      final Continuation<? super Unit> $completion) {
    final String _sql = "\n"
            + "        UPDATE students\n"
            + "        SET classId = ?,\n"
            + "            updatedAt = ?\n"
            + "        WHERE id = ?\n"
            + "        ";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (classId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, classId);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, updatedAt);
        _argIndex = 3;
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
  public Object deleteStudentById(final String studentId,
      final Continuation<? super Unit> $completion) {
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
