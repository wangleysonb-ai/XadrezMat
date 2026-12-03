package br.com.xadrezmat.core.database;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import java.lang.Class;
import java.lang.Long;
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
public final class MathDao_Impl implements MathDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<MathAttemptEntity> __insertAdapterOfMathAttemptEntity;

  private final EntityInsertAdapter<MathAttemptEntity> __insertAdapterOfMathAttemptEntity_1;

  public MathDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfMathAttemptEntity = new EntityInsertAdapter<MathAttemptEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `math_attempts` (`id`,`studentId`,`questionId`,`grade`,`answer`,`correct`,`earnedPoints`,`createdAt`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final MathAttemptEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getStudentId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getStudentId());
        }
        if (entity.getQuestionId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getQuestionId());
        }
        statement.bindLong(4, entity.getGrade());
        statement.bindLong(5, entity.getAnswer());
        final int _tmp = entity.getCorrect() ? 1 : 0;
        statement.bindLong(6, _tmp);
        statement.bindLong(7, entity.getEarnedPoints());
        statement.bindLong(8, entity.getCreatedAt());
      }
    };
    this.__insertAdapterOfMathAttemptEntity_1 = new EntityInsertAdapter<MathAttemptEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `math_attempts` (`id`,`studentId`,`questionId`,`grade`,`answer`,`correct`,`earnedPoints`,`createdAt`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final MathAttemptEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getStudentId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getStudentId());
        }
        if (entity.getQuestionId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getQuestionId());
        }
        statement.bindLong(4, entity.getGrade());
        statement.bindLong(5, entity.getAnswer());
        final int _tmp = entity.getCorrect() ? 1 : 0;
        statement.bindLong(6, _tmp);
        statement.bindLong(7, entity.getEarnedPoints());
        statement.bindLong(8, entity.getCreatedAt());
      }
    };
  }

  @Override
  public Object insertIgnore(final MathAttemptEntity attempt,
      final Continuation<? super Long> arg1) {
    if (attempt == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfMathAttemptEntity.insertAndReturnId(_connection, attempt);
    }, arg1);
  }

  @Override
  public Object addAttempt(final MathAttemptEntity attempt, final Continuation<? super Unit> arg1) {
    if (attempt == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfMathAttemptEntity_1.insert(_connection, attempt);
      return Unit.INSTANCE;
    }, arg1);
  }

  @Override
  public Flow<List<MathAttemptEntity>> allAttempts() {
    final String _sql = "SELECT * FROM math_attempts ORDER BY createdAt DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"math_attempts"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfStudentId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "studentId");
        final int _columnIndexOfQuestionId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "questionId");
        final int _columnIndexOfGrade = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "grade");
        final int _columnIndexOfAnswer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "answer");
        final int _columnIndexOfCorrect = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "correct");
        final int _columnIndexOfEarnedPoints = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "earnedPoints");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final List<MathAttemptEntity> _result = new ArrayList<MathAttemptEntity>();
        while (_stmt.step()) {
          final MathAttemptEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpStudentId;
          if (_stmt.isNull(_columnIndexOfStudentId)) {
            _tmpStudentId = null;
          } else {
            _tmpStudentId = _stmt.getText(_columnIndexOfStudentId);
          }
          final String _tmpQuestionId;
          if (_stmt.isNull(_columnIndexOfQuestionId)) {
            _tmpQuestionId = null;
          } else {
            _tmpQuestionId = _stmt.getText(_columnIndexOfQuestionId);
          }
          final int _tmpGrade;
          _tmpGrade = (int) (_stmt.getLong(_columnIndexOfGrade));
          final int _tmpAnswer;
          _tmpAnswer = (int) (_stmt.getLong(_columnIndexOfAnswer));
          final boolean _tmpCorrect;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfCorrect));
          _tmpCorrect = _tmp != 0;
          final int _tmpEarnedPoints;
          _tmpEarnedPoints = (int) (_stmt.getLong(_columnIndexOfEarnedPoints));
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          _item = new MathAttemptEntity(_tmpId,_tmpStudentId,_tmpQuestionId,_tmpGrade,_tmpAnswer,_tmpCorrect,_tmpEarnedPoints,_tmpCreatedAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<MathAttemptEntity>> attempts(final String studentId) {
    final String _sql = "SELECT * FROM math_attempts WHERE studentId = ? ORDER BY createdAt DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"math_attempts"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (studentId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, studentId);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfStudentId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "studentId");
        final int _columnIndexOfQuestionId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "questionId");
        final int _columnIndexOfGrade = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "grade");
        final int _columnIndexOfAnswer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "answer");
        final int _columnIndexOfCorrect = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "correct");
        final int _columnIndexOfEarnedPoints = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "earnedPoints");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final List<MathAttemptEntity> _result = new ArrayList<MathAttemptEntity>();
        while (_stmt.step()) {
          final MathAttemptEntity _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpStudentId;
          if (_stmt.isNull(_columnIndexOfStudentId)) {
            _tmpStudentId = null;
          } else {
            _tmpStudentId = _stmt.getText(_columnIndexOfStudentId);
          }
          final String _tmpQuestionId;
          if (_stmt.isNull(_columnIndexOfQuestionId)) {
            _tmpQuestionId = null;
          } else {
            _tmpQuestionId = _stmt.getText(_columnIndexOfQuestionId);
          }
          final int _tmpGrade;
          _tmpGrade = (int) (_stmt.getLong(_columnIndexOfGrade));
          final int _tmpAnswer;
          _tmpAnswer = (int) (_stmt.getLong(_columnIndexOfAnswer));
          final boolean _tmpCorrect;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfCorrect));
          _tmpCorrect = _tmp != 0;
          final int _tmpEarnedPoints;
          _tmpEarnedPoints = (int) (_stmt.getLong(_columnIndexOfEarnedPoints));
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          _item = new MathAttemptEntity(_tmpId,_tmpStudentId,_tmpQuestionId,_tmpGrade,_tmpAnswer,_tmpCorrect,_tmpEarnedPoints,_tmpCreatedAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
