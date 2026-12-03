package br.com.xadrezmat.feature.reports

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import br.com.xadrezmat.R
import java.nio.charset.StandardCharsets

private val AzulEscuro = Color(0xE812305F)
private val AzulTexto = Color(0xFF102C57)
private val VerdeBotao = Color(0xFF116B4A)
private val Ciano = Color(0xFF28D9FF)

private fun csvCell(value: String): String =
    "\"" + value.replace("\"", "\"\"") + "\""

private fun exportCsv(rows: List<ReportRow>): String = buildString {
    appendLine(
        "Estudante;Ano;Turma;Tentativas;Acertos;Aproveitamento (%);Pontos"
    )

    rows.forEach { r ->
        appendLine(
            listOf(
                r.student.displayName,
                r.student.grade.toString(),
                r.className,
                r.attempts.toString(),
                r.correct.toString(),
                r.rate.toString(),
                r.points.toString()
            ).joinToString(";") { csvCell(it) }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(
    onBack: () -> Unit,
    vm: ReportsViewModel = hiltViewModel()
) {
    val state by vm.state.collectAsState()
    val context = LocalContext.current

    var selectedClass by remember { mutableStateOf("ALL") }
    var selectedGrade by remember { mutableIntStateOf(0) }
    var selectedStudent by remember { mutableStateOf("ALL") }

    var expandedClasses by remember { mutableStateOf(false) }
    var expandedGrades by remember { mutableStateOf(false) }
    var expandedStudents by remember { mutableStateOf(false) }

    var message by remember { mutableStateOf<String?>(null) }
    var pendingCsv by remember { mutableStateOf<String?>(null) }

    val filtered = state.rows.filter {
        (selectedClass == "ALL" ||
                it.student.classId == selectedClass) &&
                (selectedGrade == 0 ||
                        it.student.grade == selectedGrade) &&
                (selectedStudent == "ALL" ||
                        it.student.id == selectedStudent)
    }

    val attempts = filtered.sumOf { it.attempts }
    val correct = filtered.sumOf { it.correct }
    val points = filtered.sumOf { it.points }

    val rate = if (attempts == 0) {
        "—"
    } else {
        "${correct * 100 / attempts}%"
    }

    val ids = filtered.map { it.student.id }.toSet()

    val errors = state.attempts
        .filter { it.studentId in ids && !it.correct }
        .groupingBy { it.questionId }
        .eachCount()
        .entries
        .sortedByDescending { it.value }
        .take(5)

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("text/csv")
    ) { uri ->
        val csv = pendingCsv

        if (uri != null && csv != null) {
            try {
                val stream = context.contentResolver
                    .openOutputStream(uri)
                    ?: error("Não foi possível abrir o arquivo")

                stream.use {
                    // BOM facilita a leitura de acentos no Excel.
                    it.write(byteArrayOf(
                        0xEF.toByte(),
                        0xBB.toByte(),
                        0xBF.toByte()
                    ))
                    it.write(
                        csv.toByteArray(StandardCharsets.UTF_8)
                    )
                }

                message = "Relatório exportado com sucesso!"
            } catch (e: Exception) {
                message = "Falha na exportação: ${e.localizedMessage}"
            }
        }

        pendingCsv = null
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(
                id = R.drawable.fundo_dashboard_xadrezmat
            ),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 24.dp,
                bottom = 40.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = AzulEscuro
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = onBack) {
                            Text("← Voltar", color = Color.White)
                        }

                        Spacer(Modifier.weight(1f))

                        Text(
                            "Painel pedagógico",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = AzulEscuro
                    )
                ) {
                    Column(
                        Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            "Acompanhamento pedagógico",
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            "Matemática • resultados offline",
                            color = Ciano
                        )

                        Text(
                            "Acompanhe o desempenho dos estudantes, " +
                                    "identifique dificuldades e exporte relatórios.",
                            color = Color.White
                        )

                        Text(
                            "Sem tentativas registradas, o " +
                                    "aproveitamento não é calculado.",
                            color = Color.White.copy(alpha = 0.8f),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.95f)
                    )
                ) {
                    Column(
                        Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            "Filtrar resultados",
                            color = AzulTexto,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium
                        )

                        ExposedDropdownMenuBox(
                            expanded = expandedClasses,
                            onExpandedChange = {
                                expandedClasses = it
                            }
                        ) {
                            OutlinedTextField(
                                value = state.classes.firstOrNull {
                                    it.id == selectedClass
                                }?.name ?: "Todas as turmas",
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Turma") },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(
                                        expanded = expandedClasses
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor()
                            )

                            ExposedDropdownMenu(
                                expanded = expandedClasses,
                                onDismissRequest = {
                                    expandedClasses = false
                                }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Todas as turmas") },
                                    onClick = {
                                        selectedClass = "ALL"
                                        selectedStudent = "ALL"
                                        expandedClasses = false
                                    }
                                )

                                state.classes.forEach { turma ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                "${turma.name} • " +
                                                        "${turma.grade}º ano"
                                            )
                                        },
                                        onClick = {
                                            selectedClass = turma.id
                                            selectedStudent = "ALL"
                                            expandedClasses = false
                                        }
                                    )
                                }
                            }
                        }

                        ExposedDropdownMenuBox(
                            expanded = expandedGrades,
                            onExpandedChange = {
                                expandedGrades = it
                            }
                        ) {
                            OutlinedTextField(
                                value = if (selectedGrade == 0) {
                                    "Todos os anos"
                                } else {
                                    "${selectedGrade}º ano"
                                },
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Ano escolar") },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(
                                        expanded = expandedGrades
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor()
                            )

                            ExposedDropdownMenu(
                                expanded = expandedGrades,
                                onDismissRequest = {
                                    expandedGrades = false
                                }
                            ) {
                                (0..9).forEach { grade ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                if (grade == 0) {
                                                    "Todos os anos"
                                                } else {
                                                    "${grade}º ano"
                                                }
                                            )
                                        },
                                        onClick = {
                                            selectedGrade = grade
                                            selectedStudent = "ALL"
                                            expandedGrades = false
                                        }
                                    )
                                }
                            }
                        }

                        ExposedDropdownMenuBox(
                            expanded = expandedStudents,
                            onExpandedChange = {
                                expandedStudents = it
                            }
                        ) {
                            OutlinedTextField(
                                value = state.rows.firstOrNull {
                                    it.student.id == selectedStudent
                                }?.student?.displayName
                                    ?: "Todos os estudantes",
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Estudante") },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(
                                        expanded = expandedStudents
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor()
                            )

                            ExposedDropdownMenu(
                                expanded = expandedStudents,
                                onDismissRequest = {
                                    expandedStudents = false
                                }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Todos os estudantes") },
                                    onClick = {
                                        selectedStudent = "ALL"
                                        expandedStudents = false
                                    }
                                )

                                state.rows.filter {
                                    (selectedClass == "ALL" ||
                                            it.student.classId == selectedClass) &&
                                            (selectedGrade == 0 ||
                                                    it.student.grade == selectedGrade)
                                }.forEach { row ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(row.student.displayName)
                                        },
                                        onClick = {
                                            selectedStudent = row.student.id
                                            expandedStudents = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = AzulEscuro
                    )
                ) {
                    Column(
                        Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            "Indicadores de aprendizagem",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ReportSummaryCard(
                                "Estudantes",
                                "${filtered.size}",
                                Modifier.weight(1f)
                            )

                            ReportSummaryCard(
                                "Tentativas",
                                "$attempts",
                                Modifier.weight(1f)
                            )
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ReportSummaryCard(
                                "Acertos",
                                "$correct",
                                Modifier.weight(1f)
                            )

                            ReportSummaryCard(
                                "Aproveitamento",
                                rate,
                                Modifier.weight(1f)
                            )
                        }

                        Text(
                            "Pontos acumulados: $points",
                            color = Ciano,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.95f)
                    )
                ) {
                    Column(
                        Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            "Exportação de resultados",
                            color = AzulTexto,
                            fontWeight = FontWeight.Bold
                        )

                        Button(
                            onClick = {
                                pendingCsv = exportCsv(filtered)
                                launcher.launch("xadrezmat_relatorio.csv")
                            },
                            enabled = filtered.isNotEmpty(),
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = VerdeBotao
                            )
                        ) {
                            Text("Exportar relatório CSV")
                        }

                        message?.let {
                            Text(
                                it,
                                color = AzulTexto,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }

            item {
                ReportSectionTitle("Resultados por estudante")
            }

            if (filtered.isEmpty()) {
                item {
                    ReportInfoCard(
                        "Nenhum estudante encontrado para os " +
                                "filtros selecionados."
                    )
                }
            }

            items(
                items = filtered,
                key = { it.student.id }
            ) { row ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.95f)
                    )
                ) {
                    Column(
                        Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            row.student.displayName,
                            color = AzulTexto,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            "${row.student.grade}º ano • ${row.className}",
                            color = AzulTexto
                        )

                        Text(
                            "${row.attempts} tentativas • " +
                                    "${row.correct} acertos • " +
                                    "${row.points} pontos",
                            color = AzulTexto
                        )

                        if (row.attempts > 0) {
                            LinearProgressIndicator(
                                progress = {
                                    (row.correct.toFloat() / row.attempts)
                                        .coerceIn(0f, 1f)
                                },
                                modifier = Modifier.fillMaxWidth(),
                                color = VerdeBotao
                            )

                            Text(
                                "Aproveitamento: ${row.rate}%",
                                color = AzulTexto
                            )
                        } else {
                            Text(
                                "Ainda sem atividades realizadas",
                                color = AzulTexto
                            )
                        }
                    }
                }
            }

            item {
                ReportSectionTitle("Questões com mais erros")
            }

            if (errors.isEmpty()) {
                item {
                    ReportInfoCard(
                        "Ainda não há erros registrados neste recorte."
                    )
                }
            }

            items(errors) { entry ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.95f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        "Questão ${entry.key}: ${entry.value} erro(s)",
                        modifier = Modifier.padding(14.dp),
                        color = AzulTexto
                    )
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = AzulEscuro
                    )
                ) {
                    Text(
                        "Os indicadores são descritivos e não " +
                                "substituem a avaliação pedagógica. " +
                                "Os resultados das partidas de xadrez " +
                                "ainda não são registrados neste painel.",
                        modifier = Modifier.padding(14.dp),
                        color = Color.White,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Composable
private fun ReportSummaryCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.94f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                title,
                color = AzulTexto,
                style = MaterialTheme.typography.labelMedium
            )

            Text(
                value,
                color = VerdeBotao,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ReportSectionTitle(title: String) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = AzulEscuro
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            title,
            modifier = Modifier.padding(14.dp),
            color = Color.White,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Composable
private fun ReportInfoCard(message: String) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.95f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            message,
            modifier = Modifier.padding(16.dp),
            color = AzulTexto
        )
    }
}
