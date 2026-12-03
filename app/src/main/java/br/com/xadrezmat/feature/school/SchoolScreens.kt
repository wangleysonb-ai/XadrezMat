package br.com.xadrezmat.feature.school

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import br.com.xadrezmat.R

@Composable
fun SchoolRoot(vm: SchoolViewModel, onModule: (String) -> Unit) {
    val initialized by vm.initialized.collectAsState()
    val user by vm.currentUser.collectAsState()
    val message by vm.message.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    LaunchedEffect(message) { if (message != null) { snackbar.showSnackbar(message!!); vm.dismiss() } }
    Scaffold(snackbarHost = { SnackbarHost(snackbar) }) { padding ->
        Box(Modifier.padding(padding)) {
            when {
                initialized == null -> CircularProgressIndicator()
                initialized == false -> CredentialsScreen(true, onSubmit = vm::setup)
                user == null -> CredentialsScreen(false, onSubmit = { _, u, p -> vm.login(u, p) })
                else -> SchoolDashboard(vm, user!!.name, user!!.role, onModule)
            }
        }
    }
}

@Composable
private fun CredentialsScreen(
    setup: Boolean,
    onSubmit: (String, String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.fundo_login_xadrezmat),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(modifier = Modifier.fillMaxSize().background(Color(0x99061530)))

        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "XadrezMat", style = MaterialTheme.typography.headlineLarge, color = Color.White)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = if (setup) "Configurar administrador local" else "Entrar na gestão escolar", color = Color.White)
            Spacer(modifier = Modifier.height(28.dp))
            if (setup) {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nome completo") }, modifier = Modifier.fillMaxWidth(), singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedLabelColor = Color.White, unfocusedLabelColor = Color.White, focusedBorderColor = Color.Cyan, unfocusedBorderColor = Color.White))
                Spacer(modifier = Modifier.height(12.dp))
            }
            OutlinedTextField(value = username, onValueChange = { username = it }, label = { Text("Usuário") }, modifier = Modifier.fillMaxWidth(), singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedLabelColor = Color.White, unfocusedLabelColor = Color.White, focusedBorderColor = Color.Cyan, unfocusedBorderColor = Color.White))
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Senha") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth(), singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedLabelColor = Color.White, unfocusedLabelColor = Color.White, focusedBorderColor = Color.Cyan, unfocusedBorderColor = Color.White))
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = { onSubmit(name, username, password) }, modifier = Modifier.fillMaxWidth().height(52.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00A9B7))) {
                Text(text = if (setup) "Cadastrar administrador" else "Entrar no XadrezMat", color = Color.White)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Acesso local neste aparelho. Não compartilhe credenciais.", style = MaterialTheme.typography.bodySmall, color = Color.White)
        }
    }
}

@Composable
private fun SchoolDashboard(vm: SchoolViewModel, name: String, role: String, onModule: (String) -> Unit) {
    var section by remember { mutableStateOf("home") }
    Box(modifier = Modifier.fillMaxSize()) {
        Image(painter = painterResource(id = R.drawable.fundo_dashboard_xadrezmat), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(text = "XadrezMat", style = MaterialTheme.typography.headlineMedium, color = Color.White)
                    Text(text = "Olá, $name", color = Color.White)
                }
                TextButton(onClick = vm::logout) { Text("Sair", color = Color.White) }
            }
            Spacer(Modifier.height(12.dp))
            when (section) {
                "home" -> {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        item { Text(text = "Gestão Escolar • Offline", style = MaterialTheme.typography.titleLarge, color = Color.White) }
                        item { Button(onClick = { section = "classes" }, modifier = Modifier.fillMaxWidth()) { Text("Turmas") } }
                        item { Button(onClick = { section = "students" }, modifier = Modifier.fillMaxWidth()) { Text("Estudantes") } }
                        if (role == "ADMIN") {
                            item { Button(onClick = { section = "teachers" }, modifier = Modifier.fillMaxWidth()) { Text("Professores") } }
                        }
                        item { OutlinedButton(onClick = { onModule("chess") }, modifier = Modifier.fillMaxWidth()) { Text("Xadrez", color = Color.White) } }
                        item { OutlinedButton(onClick = { onModule("math") }, modifier = Modifier.fillMaxWidth()) { Text("Matemática", color = Color.White) } }
                        item { OutlinedButton(onClick = { onModule("sync") }, modifier = Modifier.fillMaxWidth()) { Text("Transferência de Dados", color = Color.White) } }
                        item { OutlinedButton(onClick = { onModule("reports") }, modifier = Modifier.fillMaxWidth()) { Text("Relatórios", color = Color.White) } }
                    }
                }
                else -> {
                    TextButton(onClick = { section = "home" }) { Text("← Voltar ao painel", color = Color.White) }
                    when (section) {
                        "teachers" -> { if (role == "ADMIN") TeachersScreen(vm) else Text("Acesso negado") }
                        "classes" -> ClassesScreen(vm, admin = role == "ADMIN")
                        "students" -> StudentsScreen(vm)
                    }
                }
            }
        }
    }
}

@Composable
private fun TeachersScreen(vm: SchoolViewModel) {
    val users by vm.users.collectAsState()
    var name by remember { mutableStateOf("") }
    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var professorPendente by remember { mutableStateOf<br.com.xadrezmat.core.database.UserEntity?>(null) }
    var professorParaExcluir by remember { mutableStateOf<br.com.xadrezmat.core.database.UserEntity?>(null) }
    val professores = users.filter { it.role == "TEACHER" }
    val azulEscuro = Color(0xFF071B49)
    val azulTurquesa = Color(0xFF20DCE8)
    val branco = Color.White
    val textoEscuro = Color(0xFF17304F)

    professorPendente?.let { professor ->
        val bloquear = professor.active
        AlertDialog(
            onDismissRequest = { professorPendente = null },
            title = { Text(text = if (bloquear) "Bloquear professor?" else "Reativar professor?") },
            text = {
                Text(text = if (bloquear) "Deseja bloquear o acesso de ${professor.name}? O cadastro será preservado, mas o professor não poderá realizar novos logins."
                else "Deseja reativar o acesso de ${professor.name}? O professor poderá voltar a entrar no XadrezMat.")
            },
            confirmButton = {
                Button(onClick = { vm.setTeacherActive(userId = professor.id, active = !professor.active); professorPendente = null },
                    colors = ButtonDefaults.buttonColors(containerColor = if (bloquear) Color(0xFFC62828) else Color(0xFF16834A))) {
                    Text(text = if (bloquear) "Confirmar bloqueio" else "Confirmar reativação")
                }
            },
            dismissButton = { TextButton(onClick = { professorPendente = null }) { Text("Cancelar") } }
        )
    }

    professorParaExcluir?.let { professor ->
        AlertDialog(
            onDismissRequest = { professorParaExcluir = null },
            title = { Text("Excluir professor permanentemente?") },
            text = { Text("Deseja EXCLUIR ${professor.name} (@${professor.username})? Essa ação vai apagar o professor para sempre e não pode ser desfeita.") },
            confirmButton = {
                Button(onClick = { vm.deleteTeacher(professor.id); professorParaExcluir = null },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC62828))) {
                    Text("Excluir definitivamente")
                }
            },
            dismissButton = { TextButton(onClick = { professorParaExcluir = null }) { Text("Cancelar") } }
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 18.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Surface(modifier = Modifier.fillMaxWidth(), color = azulEscuro.copy(alpha = 0.94f), shape = RoundedCornerShape(18.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(text = "Professores", style = MaterialTheme.typography.headlineSmall, color = branco)
                    Text(text = "Cadastro e controle de acesso dos professores", style = MaterialTheme.typography.bodyMedium, color = branco.copy(alpha = 0.85f))
                }
            }
        }
        item {
            Surface(modifier = Modifier.fillMaxWidth(), color = branco.copy(alpha = 0.97f), shape = RoundedCornerShape(20.dp), shadowElevation = 5.dp) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(text = "Cadastrar professor", style = MaterialTheme.typography.titleLarge, color = textoEscuro)
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nome completo") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(value = login, onValueChange = { login = it }, label = { Text("Usuário") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Senha (mínimo 8 caracteres)") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth(), singleLine = true)
                    Button(onClick = { vm.addTeacher(name.trim(), login.trim(), password); name = ""; login = ""; password = "" },
                        enabled = name.isNotBlank() && login.trim().length >= 3 && password.length >= 8,
                        modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = azulTurquesa, contentColor = azulEscuro)) {
                        Text(text = "Cadastrar professor", style = MaterialTheme.typography.titleSmall)
                    }
                }
            }
        }
        item {
            Surface(modifier = Modifier.fillMaxWidth(), color = azulEscuro.copy(alpha = 0.94f), shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(text = "Professores cadastrados (${professores.size})", style = MaterialTheme.typography.titleMedium, color = branco)
                    Text(text = "Ativos: ${professores.count { it.active }}", color = Color(0xFF83F0B1))
                    Text(text = "Bloqueados: ${professores.count { !it.active }}", color = Color(0xFFFFC1C1))
                }
            }
        }
        items(items = professores, key = { it.id }) { professor ->
            Surface(modifier = Modifier.fillMaxWidth(), color = branco.copy(alpha = 0.97f), shape = RoundedCornerShape(18.dp), shadowElevation = 4.dp) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = professor.name, style = MaterialTheme.typography.titleMedium, color = textoEscuro)
                            Text(text = "@${professor.username}", style = MaterialTheme.typography.bodyMedium, color = textoEscuro.copy(alpha = 0.8f))
                        }
                        IconButton(onClick = { professorParaExcluir = professor }) {
                            Icon(Icons.Default.Delete, contentDescription = "Excluir professor", tint = Color(0xFFC62828))
                        }
                    }
                    Surface(color = if (professor.active) Color(0xFFE0F5E8) else Color(0xFFFFE5E5), shape = RoundedCornerShape(10.dp)) {
                        Text(text = if (professor.active) "● ATIVO" else "● BLOQUEADO", modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            color = if (professor.active) Color(0xFF13743B) else Color(0xFFB71C1C), style = MaterialTheme.typography.labelLarge)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        Button(onClick = { professorPendente = professor }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = if (professor.active) Color(0xFFC62828) else Color(0xFF16834A))) {
                            Text(text = if (professor.active) "Bloquear" else "Reativar")
                        }
                        OutlinedButton(onClick = { professorParaExcluir = professor }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                            Text("Excluir", color = Color(0xFFC62828))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ClassesScreen(vm: SchoolViewModel, admin: Boolean) {
    val classes by vm.classes.collectAsState()
    val users by vm.users.collectAsState()
    var name by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("1") }
    var shift by remember { mutableStateOf("Manhã") }
    var teacherId by remember { mutableStateOf<String?>(null) }
    val azulEscuro = Color(0xFF102C59)
    val azulTurquesa = Color(0xFF00BCD4)
    val branco = Color.White

    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 18.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Surface(color = azulEscuro.copy(alpha = 0.94f), shape = RoundedCornerShape(18.dp)) {
                Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
                    Text(text = "Turmas", style = MaterialTheme.typography.headlineSmall, color = branco)
                    Text(text = "Organização das turmas escolares", style = MaterialTheme.typography.bodyMedium, color = branco.copy(alpha = 0.85f))
                }
            }
        }
        if (admin) {
            item {
                Surface(modifier = Modifier.fillMaxWidth(), color = branco.copy(alpha = 0.96f), shape = RoundedCornerShape(20.dp), shadowElevation = 5.dp) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(text = "Cadastrar nova turma", style = MaterialTheme.typography.titleMedium, color = azulEscuro)
                        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Identificação da turma") }, placeholder = { Text("Ex.: 5º Ano A") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = grade, onValueChange = { grade = it.filter(Char::isDigit).take(1) }, label = { Text("Ano escolar (1 a 9)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), singleLine = true, modifier = Modifier.fillMaxWidth())
                        ChoiceField("Turno", shift, listOf("Manhã", "Tarde", "Integral"), { shift = it })
                        ChoiceField("Professor", teacherId ?: "Sem professor", listOf("Sem professor") + users.filter { it.role == "TEACHER" }.map { it.id },
                            { teacherId = it.takeUnless { value -> value == "Sem professor" } }, { id -> users.find { it.id == id }?.name ?: id })
                        Button(onClick = { vm.addClass(name, grade.toIntOrNull() ?: 0, shift, teacherId); name = "" }, enabled = name.isNotBlank() && (grade.toIntOrNull() in 1..9),
                            modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = azulTurquesa, contentColor = azulEscuro)) {
                            Text(text = "Cadastrar turma", style = MaterialTheme.typography.titleSmall)
                        }
                    }
                }
            }
        }
        item {
            Surface(color = azulEscuro.copy(alpha = 0.92f), shape = RoundedCornerShape(12.dp)) {
                Text(text = "Turmas cadastradas (${classes.size})", modifier = Modifier.fillMaxWidth().padding(14.dp), color = branco, style = MaterialTheme.typography.titleMedium)
            }
        }
        items(classes) { c ->
            ElevatedCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.elevatedCardColors(containerColor = branco.copy(alpha = 0.97f))) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = "${c.name} • ${c.grade}º ano", style = MaterialTheme.typography.titleMedium, color = azulEscuro)
                            Text(text = "Turno: ${c.shift}", style = MaterialTheme.typography.bodyMedium, color = Color.DarkGray)
                            Text(text = "Professor: ${users.find { it.id == c.teacherId }?.name ?: "Sem professor"}", style = MaterialTheme.typography.bodyMedium, color = Color.DarkGray)
                        }
                        if (admin) {
                            IconButton(onClick = { vm.deleteClass(c.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Excluir turma", tint = Color(0xFFC62828))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StudentsScreen(vm: SchoolViewModel) {
    val students by vm.students.collectAsState()
    val classes by vm.classes.collectAsState()
    var name by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("1") }
    var classId by remember { mutableStateOf<String?>(null) }
    var alunoParaExcluir by remember { mutableStateOf<br.com.xadrezmat.core.database.StudentEntity?>(null) }
    val g = grade.toIntOrNull()
    val options = classes.filter { it.grade == g }
    val azulEscuro = Color(0xFF071B49)
    val azulTurquesa = Color(0xFF20DCE8)
    val branco = Color.White
    val textoEscuro = Color(0xFF17304F)

    alunoParaExcluir?.let { aluno ->
        AlertDialog(
            onDismissRequest = { alunoParaExcluir = null },
            title = { Text("Excluir estudante?") },
            text = { Text("Deseja EXCLUIR ${aluno.displayName} do ${aluno.grade}º ano? Essa ação vai apagar o estudante para sempre.") },
            confirmButton = {
                Button(onClick = { vm.deleteStudent(aluno.id); alunoParaExcluir = null },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC62828))) {
                    Text("Excluir definitivamente")
                }
            },
            dismissButton = { TextButton(onClick = { alunoParaExcluir = null }) { Text("Cancelar") } }
        )
    }

    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 18.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Surface(modifier = Modifier.fillMaxWidth(), color = azulEscuro.copy(alpha = 0.94f), shape = RoundedCornerShape(18.dp)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(text = "Estudantes", style = MaterialTheme.typography.headlineSmall, color = branco)
                    Text(text = "Cadastro e organização dos estudantes", style = MaterialTheme.typography.bodyMedium, color = branco.copy(alpha = 0.85f))
                }
            }
        }
        item {
            Surface(modifier = Modifier.fillMaxWidth(), color = branco.copy(alpha = 0.97f), shape = RoundedCornerShape(20.dp), shadowElevation = 5.dp) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(text = "Cadastrar estudante", style = MaterialTheme.typography.titleLarge, color = textoEscuro)
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nome do estudante") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(value = grade, onValueChange = { grade = it.filter(Char::isDigit).take(1); classId = null }, label = { Text("Ano escolar (1 a 9)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth(), singleLine = true)
                    Text(text = "Turma", style = MaterialTheme.typography.titleSmall, color = textoEscuro)
                    ChoiceField("Turma", classId ?: "Sem turma", listOf("Sem turma") + options.map { it.id }, { classId = it.takeUnless { v -> v == "Sem turma" } }, { id -> classes.find { it.id == id }?.name ?: id })
                    Button(onClick = { vm.addStudent(name.trim(), g ?: 0, classId); name = "" }, enabled = name.isNotBlank() && g in 1..9,
                        modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = azulTurquesa, contentColor = azulEscuro)) {
                        Text(text = "Cadastrar estudante", style = MaterialTheme.typography.titleSmall)
                    }
                }
            }
        }
        item {
            Surface(modifier = Modifier.fillMaxWidth(), color = azulEscuro.copy(alpha = 0.94f), shape = RoundedCornerShape(16.dp)) {
                Text(text = "Estudantes cadastrados (${students.size})", modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium, color = branco)
            }
        }
        items(students) { s ->
            Surface(modifier = Modifier.fillMaxWidth(), color = branco.copy(alpha = 0.97f), shape = RoundedCornerShape(18.dp), shadowElevation = 4.dp) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(text = s.displayName, style = MaterialTheme.typography.titleMedium, color = textoEscuro, modifier = Modifier.weight(1f))
                        IconButton(onClick = { alunoParaExcluir = s }) {
                            Icon(Icons.Default.Delete, contentDescription = "Excluir estudante", tint = Color(0xFFC62828))
                        }
                    }
                    Text(text = "${s.grade}º ano", style = MaterialTheme.typography.bodyMedium, color = textoEscuro)
                    ChoiceField("Turma", s.classId ?: "Sem turma", listOf("Sem turma") + classes.filter { it.grade == s.grade }.map { it.id },
                        { id -> vm.moveStudent(s, id.takeUnless { it == "Sem turma" }) }, { id -> classes.find { it.id == id }?.name ?: id })
                }
            }
        }
    }
}

@Composable
private fun ChoiceField(label: String, selected: String, choices: List<String>, onSelect: (String) -> Unit, display: (String) -> String = { it }) {
    var expanded by remember { mutableStateOf(false) }
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium)
        Box {
            OutlinedButton(onClick = { expanded = true }) { Text(display(selected)) }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                choices.forEach { value -> DropdownMenuItem(text = { Text(display(value)) }, onClick = { onSelect(value); expanded = false }) }
            }
        }
    }
}