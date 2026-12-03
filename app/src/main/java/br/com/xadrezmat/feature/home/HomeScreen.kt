package br.com.xadrezmat.feature.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import br.com.xadrezmat.domain.model.LearningModule

private val modules = listOf(
    LearningModule("♞  Aprender Xadrez", "Tabuleiro, regras e desafios", "chess"),
    LearningModule("∑  Matemática", "Atividades do 1º ao 9º ano", "math"),
    LearningModule("▦  Turmas", "Organização escolar", "classes"),
    LearningModule("▥  Relatórios", "Acompanhamento pedagógico", "reports")
)

@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("XadrezMat", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text("Aprender, Pensar e Jogar", style = MaterialTheme.typography.titleMedium)
                Text("Escola de Cidadania Francisco Carlos de Pinho", style = MaterialTheme.typography.bodyMedium)
                AssistChip(onClick = {}, label = { Text("Etapa 1 • Fundação Android") }, enabled = false)
                Spacer(Modifier.height(8.dp))
                Text("O que vamos aprender?", style = MaterialTheme.typography.titleLarge)
            }
        }
        items(modules) { module ->
            Card(onClick = { onNavigate(module.route) }, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(module.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                        Text(module.description, style = MaterialTheme.typography.bodyMedium)
                    }
                    Text("›", style = MaterialTheme.typography.headlineMedium)
                }
            }
        }
        item { Text("Funcionalidades educacionais serão adicionadas nas próximas etapas.", style = MaterialTheme.typography.bodySmall) }
    }
}
