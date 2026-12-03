package br.com.xadrezmat.feature.sync

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import br.com.xadrezmat.R

@Composable
fun SyncScreen(
    onBack: () -> Unit,
    vm: SyncViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val status by vm.status.collectAsState()

    var pendingExport by remember {
        mutableStateOf<String?>(null)
    }

    val azulEscuro = Color(0xFF102D60)
    val verde = Color(0xFF116B49)
    val branco = Color.White

    val save = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        val text = pendingExport

        if (uri != null && text != null) {
            runCatching {
                context.contentResolver
                    .openOutputStream(uri)
                    ?.use {
                        it.write(text.toByteArray(Charsets.UTF_8))
                    }
                    ?: error("Sem acesso ao arquivo")
            }.onFailure {
                vm.error("Falha ao salvar: ${it.message}")
            }
        }

        pendingExport = null
    }

    val open = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver
                    .openInputStream(uri)
                    ?.bufferedReader()
                    ?.use { it.readText() }
                    ?: error("Arquivo inacessível")
            }.onSuccess {
                vm.import(it)
            }.onFailure {
                vm.error("Falha ao ler: ${it.message}")
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // FUNDO TEMÁTICO DO XADREZMAT
        Image(
            painter = painterResource(
                id = R.drawable.fundo_dashboard_xadrezmat
            ),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            // CABEÇALHO
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = azulEscuro.copy(alpha = 0.94f),
                shape = RoundedCornerShape(18.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onBack) {
                        Text(
                            text = "← Voltar",
                            color = branco
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Text(
                        text = "Transferência Offline",
                        color = branco,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // APRESENTAÇÃO
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = azulEscuro.copy(alpha = 0.94f),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Compartilhamento de dados",
                        style = MaterialTheme.typography.titleLarge,
                        color = branco,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Transfira tentativas das atividades matemáticas entre dispositivos utilizando arquivos JSON.",
                        color = branco
                    )

                    Text(
                        text = "A transferência não inclui usuários, senhas, turmas ou estudantes.",
                        color = Color(0xFF7DE4F3)
                    )
                }
            }

            // CARTÃO DE TRANSFERÊNCIA
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = branco.copy(alpha = 0.96f),
                shape = RoundedCornerShape(20.dp),
                shadowElevation = 5.dp
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Transferir tentativas",
                        style = MaterialTheme.typography.titleMedium,
                        color = azulEscuro,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Escolha uma das opções abaixo:",
                        color = azulEscuro
                    )

                    Button(
                        onClick = {
                            vm.export { data ->
                                pendingExport = data
                                save.launch(
                                    "xadrezmat_tentativas.json"
                                )
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = verde,
                            contentColor = branco
                        )
                    ) {
                        Text("Exportar tentativas")
                    }

                    OutlinedButton(
                        onClick = {
                            open.launch(
                                arrayOf(
                                    "application/json",
                                    "text/plain"
                                )
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = "Importar tentativas",
                            color = verde
                        )
                    }
                }
            }

            // SEGURANÇA DOS DADOS
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = branco.copy(alpha = 0.96f),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Segurança dos dados",
                        style = MaterialTheme.typography.titleMedium,
                        color = azulEscuro,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Os identificadores dos estudantes são pseudônimos, mas continuam sendo dados educacionais.",
                        color = azulEscuro
                    )

                    Text(
                        text = "Compartilhe os arquivos apenas por canais autorizados.",
                        color = verde,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // STATUS DA TRANSFERÊNCIA
            if (status.isNotBlank()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = azulEscuro.copy(alpha = 0.94f),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Status da transferência",
                            color = Color(0xFF7DE4F3),
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = status,
                            color = branco
                        )
                    }
                }
            }

            // INFORMAÇÕES COMPLEMENTARES
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = azulEscuro.copy(alpha = 0.94f),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Informações importantes",
                        color = branco,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Para consolidar relatórios entre aparelhos, cadastre os mesmos IDs de estudante em cada instalação.",
                        color = branco,
                        style = MaterialTheme.typography.bodySmall
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "A sincronização automática em nuvem ainda não está disponível.",
                        color = Color(0xFF7DE4F3),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
