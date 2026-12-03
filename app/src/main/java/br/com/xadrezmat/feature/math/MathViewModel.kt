package br.com.xadrezmat.feature.math

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.xadrezmat.core.database.MathAttemptEntity
import br.com.xadrezmat.core.database.MathDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class MathViewModel @Inject constructor(private val dao: MathDao): ViewModel() {
    private val selectedId = MutableStateFlow<String?>(null)
    val attempts = selectedId.flatMapLatest { id -> if (id == null) flowOf(emptyList()) else dao.attempts(id) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    fun selectStudent(id: String?) { selectedId.value = id }
    fun answer(questionId: String, grade: Int, answer: Int, correct: Boolean) {
        val studentId = selectedId.value ?: return
        viewModelScope.launch { dao.addAttempt(MathAttemptEntity(UUID.randomUUID().toString(), studentId, questionId, grade, answer, correct, if (correct) 10 else 0, System.currentTimeMillis())) }
    }
}
