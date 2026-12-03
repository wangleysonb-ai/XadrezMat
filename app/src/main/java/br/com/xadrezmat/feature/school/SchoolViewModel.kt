package br.com.xadrezmat.feature.school

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.xadrezmat.core.database.*
import br.com.xadrezmat.core.security.PasswordSecurity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class SchoolViewModel @Inject constructor(
    private val dao: SchoolDao
) : ViewModel() {

    val users = dao.observeUsers().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    val classes = dao.observeClasses().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    val students = dao.observeStudents().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    var currentUser = MutableStateFlow<UserEntity?>(null)
        private set

    val initialized = MutableStateFlow<Boolean?>(null)
    val message = MutableStateFlow<String?>(null)

    init {
        viewModelScope.launch {
            initialized.value = dao.userCount() > 0
        }
    }

    fun dismiss() { message.value = null }

    private fun runTask(block: suspend () -> Unit) = viewModelScope.launch {
        try { block() } catch (e: Exception) {
            message.value = "Operação não concluída: ${e.localizedMessage ?: "erro desconhecido"}"
        }
    }

    fun setup(name: String, username: String, password: String) = runTask {
        if (dao.userCount() != 0) { message.value = "Configuração inicial já realizada"; return@runTask }
        if (name.isBlank() || username.trim().length < 3 || password.length < 8) {
            message.value = "Informe nome, usuário (3+ caracteres) e senha (8+ caracteres)"; return@runTask
        }
        val salt = PasswordSecurity.newSalt()
        val user = UserEntity(UUID.randomUUID().toString(), username.trim().lowercase(), name.trim(), "ADMIN", PasswordSecurity.hash(password, salt), salt)
        dao.insertUser(user)
        initialized.value = true
        currentUser.value = user
    }

    fun login(username: String, password: String) = runTask {
        val user = dao.byUsername(username.trim().lowercase())
        if (user != null && user.active && PasswordSecurity.verify(password, user.salt, user.passwordHash)) {
            currentUser.value = user
        } else {
            message.value = "Usuário ou senha inválidos"
        }
    }

    fun logout() { currentUser.value = null }

    fun addTeacher(name: String, username: String, password: String) = runTask {
        if (currentUser.value?.role != "ADMIN") { message.value = "Acesso negado"; return@runTask }
        if (name.isBlank() || username.trim().length < 3 || password.length < 8) {
            message.value = "Nome, usuário (3+) e senha (8+) são obrigatórios"; return@runTask
        }
        if (dao.byUsername(username.trim().lowercase()) != null) {
            message.value = "Nome de usuário já cadastrado"; return@runTask
        }
        val salt = PasswordSecurity.newSalt()
        dao.insertUser(UserEntity(UUID.randomUUID().toString(), username.trim().lowercase(), name.trim(), "TEACHER", PasswordSecurity.hash(password, salt), salt))
        message.value = "Professor cadastrado"
    }

    fun setTeacherActive(userId: String, active: Boolean) = runTask {
        if (currentUser.value?.role != "ADMIN") { message.value = "Somente o administrador pode alterar o acesso"; return@runTask }
        val teacher = dao.observeUsers().first().firstOrNull { it.id == userId && it.role == "TEACHER" }
        if (teacher == null) { message.value = "Professor não encontrado"; return@runTask }
        val updated = dao.updateTeacherStatus(userId = userId, active = active)
        message.value = when {
            updated == 0 -> "Não foi possível atualizar o professor"
            active -> "Acesso do professor reativado"
            else -> "Acesso do professor bloqueado"
        }
    }

    // ===== NOVO: EXCLUIR PROFESSOR =====
    fun deleteTeacher(userId: String) = runTask {
        if (currentUser.value?.role != "ADMIN") { message.value = "Acesso negado"; return@runTask }
        dao.deleteUserById(userId)
        message.value = "Professor excluído permanentemente"
    }

    fun addClass(name: String, grade: Int, shift: String, teacherId: String?) = runTask {
        if (currentUser.value?.role != "ADMIN") { message.value = "Acesso negado"; return@runTask }
        if (name.isBlank() || grade !in 1..9) { message.value = "Informe turma e ano de 1 a 9"; return@runTask }
        dao.insertClass(SchoolClassEntity(UUID.randomUUID().toString(), name.trim(), grade, shift, teacherId))
        message.value = "Turma cadastrada"
    }

    // ===== NOVO: EXCLUIR TURMA =====
    fun deleteClass(classId: String) = runTask {
        if (currentUser.value?.role != "ADMIN") { message.value = "Acesso negado"; return@runTask }
        // Remove vínculo dos alunos antes de apagar a turma
        dao.clearClassFromStudents(classId)
        dao.deleteClassById(classId)
        message.value = "Turma excluída"
    }

    fun addStudent(name: String, grade: Int, classId: String?) = runTask {
        if (currentUser.value?.role !in listOf("ADMIN", "TEACHER")) { message.value = "Acesso negado"; return@runTask }
        if (name.isBlank() || grade !in 1..9) { message.value = "Informe estudante e ano de 1 a 9"; return@runTask }
        if (classId != null && classes.value.none { it.id == classId && it.grade == grade }) {
            message.value = "Turma incompatível com o ano"; return@runTask
        }
        dao.insertStudent(StudentEntity(UUID.randomUUID().toString(), name.trim(), grade, classId, System.currentTimeMillis()))
        message.value = "Estudante cadastrado"
    }

    fun moveStudent(student: StudentEntity, classId: String?) = runTask {
        if (currentUser.value?.role !in listOf("ADMIN", "TEACHER")) { message.value = "Acesso negado"; return@runTask }
        if (classId != null && classes.value.none { it.id == classId && it.grade == student.grade }) {
            message.value = "Turma incompatível"; return@runTask
        }
        dao.changeClass(student.id, classId, System.currentTimeMillis())
    }

    // ===== NOVO: EXCLUIR ESTUDANTE =====
    fun deleteStudent(studentId: String) = runTask {
        if (currentUser.value?.role !in listOf("ADMIN", "TEACHER")) { message.value = "Acesso negado"; return@runTask }
        dao.deleteStudentById(studentId)
        message.value = "Estudante excluído"
    }
}