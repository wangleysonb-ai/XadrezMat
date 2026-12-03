package br.com.xadrezmat.feature.reports

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.xadrezmat.core.database.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

/** Estatísticas derivadas de tentativas persistidas; não altera os resultados originais. */
data class ReportRow(val student: StudentEntity, val className: String, val attempts: Int, val correct: Int, val points: Int) {
    val rate: Int get() = if (attempts == 0) 0 else correct * 100 / attempts
}
data class ReportState(val rows: List<ReportRow> = emptyList(), val classes: List<SchoolClassEntity> = emptyList(), val attempts: List<MathAttemptEntity> = emptyList())

@HiltViewModel
class ReportsViewModel @Inject constructor(schoolDao: SchoolDao, mathDao: MathDao) : ViewModel() {
    val state: StateFlow<ReportState> = combine(schoolDao.observeStudents(), schoolDao.observeClasses(), mathDao.allAttempts()) { students, classes, attempts ->
        val grouped = attempts.groupBy { it.studentId }
        ReportState(students.map { student ->
            val items = grouped[student.id].orEmpty()
            ReportRow(student, classes.firstOrNull { it.id == student.classId }?.name ?: "Sem turma", items.size, items.count { it.correct }, items.sumOf { it.earnedPoints })
        }, classes, attempts)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ReportState())
}
