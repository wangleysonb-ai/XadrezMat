
package br.com.xadrezmat.feature.math

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import br.com.xadrezmat.R
import br.com.xadrezmat.domain.math.MathQuestionBank
import br.com.xadrezmat.feature.school.SchoolViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MathScreen(
    onBack: () -> Unit,
    school: SchoolViewModel,
    vm: MathViewModel = hiltViewModel()
) {
    val students by school.students.collectAsState()
    val attempts by vm.attempts.collectAsState()

    var studentId by remember { mutableStateOf<String?>(null) }
    var expanded by remember { mutableStateOf(false) }
    var index by remember(studentId) { mutableIntStateOf(0) }
    var input by remember(studentId, index) { mutableStateOf("") }
    var feedback by remember(studentId, index) {
        mutableStateOf<String?>(null)
    }

    val student = students.firstOrNull { it.id == studentId }
    val questions = student?.let {
        MathQuestionBank.forGrade(it.grade)
    }.orEmpty()

    val question = questions.getOrNull(index)
    val correctCount = attempts.count { it.correct }
    val points = attempts.sumOf { it.earnedPoints }

    val badge = when {
        points >= 150 -> "Mestre dos Números"
        points >= 80 -> "Estrategista"
        points >= 30 -> "Explorador"
        else -> "Iniciante"
    }

    val azulEscuro = Color(0xFF102B58)
    val azulTurquesa = Color(0xFF14D9E6)
    val branco = Color.White

    Box(modifier = Modifier.fillMaxSize()) {

        // FUNDO DA TELA
        Image(
            painter = painterResource(
                id = R.drawable.fundo_matematica_xadrez
            ),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(modifier = Modifier.fillMaxSize()) {

            // CABEÇALHO
            Surface(
                color = azulEscuro.copy(alpha = 0.94f),
                shape = RoundedCornerShape(
                    bottomStart = 20.dp,
                    bottomEnd = 20.dp
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onBack) {
                        Text("← Voltar", color = branco)
                    }

                    Spacer(Modifier.weight(1f))

                    Text(
                        text = "Matemática & Xadrez",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = branco
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                // APRESENTAÇÃO
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = azulEscuro.copy(alpha = 0.94f),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Missões matemáticas",
                            style = MaterialTheme.typography.titleLarge,
                            color = branco,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Desafios do 1º ao 9º ano",
                            color = azulTurquesa
                        )

                        Text(
                            text = "Escolha um estudante cadastrado para registrar o progresso offline.",
                            color = branco
                        )
                    }
                }

                // SELEÇÃO DO ESTUDANTE
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = branco.copy(alpha = 0.96f),
                    shape = RoundedCornerShape(20.dp),
                    shadowElevation = 5.dp
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Selecionar estudante",
                            style = MaterialTheme.typography.titleMedium,
                            color = azulEscuro,
                            fontWeight = FontWeight.Bold
                        )

                        ExposedDropdownMenuBox(
                            expanded = expanded,
                            onExpandedChange = { expanded = it }
                        ) {
                            OutlinedTextField(
                                value = student?.let {
                                    "${it.displayName} • ${it.grade}º ano"
                                } ?: "Selecione o estudante",
                                onValueChange = {},
                                readOnly = true,
                                modifier = Modifier
                                    .menuAnchor()
                                    .fillMaxWidth(),
                                label = { Text("Estudante") },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(
                                        expanded = expanded
                                    )
                                }
                            )

                            ExposedDropdownMenu(
                                expanded = expanded,
                                onDismissRequest = {
                                    expanded = false
                                }
                            ) {
                                students.forEach { s ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                "${s.displayName} • ${s.grade}º ano"
                                            )
                                        },
                                        onClick = {
                                            studentId = s.id
                                            vm.selectStudent(s.id)
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }

                        if (student == null) {
                            Text(
                                text = "Cadastre estudantes em Gestão Escolar e selecione um para começar.",
                                color = azulEscuro
                            )
                        }
                    }
                }

                if (student != null) {

                    // PROGRESSO DO ESTUDANTE
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = azulEscuro.copy(alpha = 0.94f),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Seu progresso",
                                style = MaterialTheme.typography.titleMedium,
                                color = branco,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "Pontos: $points  •  Acertos: $correctCount  •  Tentativas: ${attempts.size}",
                                color = branco
                            )

                            Text(
                                text = "Conquista: $badge",
                                color = azulTurquesa
                            )

                            LinearProgressIndicator(
                                progress = {
                                    (points / 150f).coerceIn(0f, 1f)
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    // MISSÃO MATEMÁTICA
                    if (question != null) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = branco.copy(alpha = 0.97f),
                            shape = RoundedCornerShape(20.dp),
                            shadowElevation = 5.dp
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = "Desafio ${index + 1} de ${questions.size} — ${question.title}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = azulEscuro,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = question.question,
                                    color = azulEscuro
                                )

                                OutlinedTextField(
                                    value = input,
                                    onValueChange = {
                                        input = it.filter { c ->
                                            c.isDigit() || c == '-'
                                        }
                                    },
                                    label = {
                                        Text("Resposta numérica")
                                    },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth()
                                )

                                Button(
                                    onClick = {
                                        val n = input.toIntOrNull()
                                            ?: return@Button

                                        val correct =
                                            n == question.answer

                                        vm.answer(
                                            question.id,
                                            question.grade,
                                            n,
                                            correct
                                        )

                                        feedback = if (correct) {
                                            "Correto! +10 pontos. ${question.explanation}"
                                        } else {
                                            "Ainda não. ${question.explanation} Resposta: ${question.answer}."
                                        }
                                    },
                                    enabled = input.toIntOrNull() != null &&
                                            feedback == null,
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = azulEscuro
                                    )
                                ) {
                                    Text("Conferir resposta")
                                }

                                feedback?.let { message ->
                                    Text(
                                        text = message,
                                        color = azulEscuro
                                    )

                                    Button(
                                        onClick = {
                                            index = (index + 1) %
                                                    questions.size
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            if (index == questions.lastIndex)
                                                "Recomeçar missões"
                                            else
                                                "Próxima missão"
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // OBSERVAÇÃO PEDAGÓGICA
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = azulEscuro.copy(alpha = 0.90f),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = "As atividades são exemplos iniciais para validação pedagógica; não substituem a avaliação do professor.",
                            modifier = Modifier.padding(14.dp),
                            style = MaterialTheme.typography.bodySmall,
                            color = branco
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
