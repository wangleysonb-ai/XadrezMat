package br.com.xadrezmat.feature.sync

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.xadrezmat.core.sync.AttemptSyncRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class SyncViewModel @Inject constructor(private val repo: AttemptSyncRepository): ViewModel() {
    private val _status = MutableStateFlow("Transferência manual: somente tentativas de Matemática.")
    val status = _status.asStateFlow()
    fun export(onReady: (String) -> Unit) = viewModelScope.launch {
        runCatching { withContext(Dispatchers.IO) { repo.exportJson() } }
            .onSuccess { onReady(it); _status.value = "Arquivo pronto para salvar." }
            .onFailure { _status.value = "Falha na exportação: ${it.message}" }
    }
    fun import(json: String) = viewModelScope.launch {
        runCatching { withContext(Dispatchers.IO) { repo.importJson(json) } }
            .onSuccess { _status.value = "$it novas tentativas importadas. Duplicatas ignoradas." }
            .onFailure { _status.value = "Arquivo rejeitado: ${it.message}" }
    }
    fun error(message: String) { _status.value = message }
}
