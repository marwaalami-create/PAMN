package it.studyflow.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import it.studyflow.app.StudyFlowViewModel
import it.studyflow.app.model.StudyFlowState
import it.studyflow.app.model.StudySubject
import it.studyflow.app.model.StudyTask
import it.studyflow.app.model.StudyInputValidator
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Calendar
import java.util.Locale

private enum class Page(val label: String) { HOME("Hoy"), TASKS("Actividades"), SUBJECTS("Materias"), FOCUS("Enfoque") }

@Composable
fun StudyFlowApp(viewModel: StudyFlowViewModel) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var page by remember { mutableStateOf(Page.HOME) }
    var showAddTask by remember { mutableStateOf(false) }
    var showAddSubject by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                Page.entries.forEach { item ->
                    NavigationBarItem(
                        selected = page == item,
                        onClick = { page = item },
                        icon = { Text(listOf("⌂", "✓", "▤", "◷")[item.ordinal]) },
                        label = { Text(item.label) }
                    )
                }
            }
        },
        floatingActionButton = {
            when (page.takeIf { state.isLoaded }) {
                Page.HOME, Page.TASKS -> FloatingActionButton(onClick = { showAddTask = true }) { Text("＋") }
                Page.SUBJECTS -> FloatingActionButton(onClick = { showAddSubject = true }) { Text("＋") }
                Page.FOCUS, null -> Unit
            }
        }
    ) { padding ->
        when (page) {
            Page.HOME -> HomeScreen(state, Modifier.padding(padding), viewModel::toggle) { page = Page.FOCUS }
            Page.TASKS -> TaskScreen(state.tasks, Modifier.padding(padding), viewModel::toggle)
            Page.SUBJECTS -> SubjectScreen(state.subjects, Modifier.padding(padding))
            Page.FOCUS -> FocusScreen(Modifier.padding(padding))
        }
        if (!state.isLoaded) LoadingOverlay(Modifier.padding(padding))
        if (showAddTask) AddTaskDialog(state.subjects, { showAddTask = false }) { title, subject, dueAt ->
            viewModel.addTask(title, subject, dueAt)
            showAddTask = false
        }
        if (showAddSubject) AddSubjectDialog(state.subjects, { showAddSubject = false }) {
            viewModel.addSubject(it)
            showAddSubject = false
        }
    }
}

@Composable
private fun LoadingOverlay(modifier: Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
}

@Composable
private fun HomeScreen(state: StudyFlowState, modifier: Modifier, onToggle: (StudyTask) -> Unit, onFocus: () -> Unit) {
    val startOfToday = remember { Calendar.getInstance().apply { set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0); set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0) }.timeInMillis }
    val upcoming = state.tasks.filter { !it.done && it.dueAt >= startOfToday }.take(4)
    Column(modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("StudyFlow", style = MaterialTheme.typography.headlineMedium)
        Text("Un paso a la vez, con calma.", style = MaterialTheme.typography.bodyLarge)
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
            Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Tu próximo paso", style = MaterialTheme.typography.titleMedium)
                Text(upcoming.firstOrNull()?.title ?: "Añade tu primera actividad")
                Button(onClick = onFocus) { Text("Empezar una sesión") }
            }
        }
        Text("Próximas actividades", style = MaterialTheme.typography.titleLarge)
        if (upcoming.isEmpty()) Text("No tienes actividades pendientes. Pulsa + para añadir una.")
        upcoming.forEach { TaskRow(it, onToggle) }
    }
}

@Composable
private fun TaskScreen(tasks: List<StudyTask>, modifier: Modifier, onToggle: (StudyTask) -> Unit) {
    var showDone by remember { mutableStateOf(false) }
    val filtered = tasks.filter { it.done == showDone }.sortedBy { it.dueAt }
    Column(modifier.fillMaxSize().padding(20.dp)) {
        Text("Actividades", style = MaterialTheme.typography.headlineMedium)
        Row(verticalAlignment = Alignment.CenterVertically) {
            FilterChip(selected = !showDone, onClick = { showDone = false }, label = { Text("Pendientes") })
            Spacer(Modifier.width(8.dp))
            FilterChip(selected = showDone, onClick = { showDone = true }, label = { Text("Completadas") })
        }
        if (filtered.isEmpty()) Text(if (showDone) "Aún no has completado ninguna actividad." else "La lista está vacía: añade una actividad con +.", Modifier.padding(top = 16.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) { items(filtered, key = { it.id }) { TaskRow(it, onToggle) } }
    }
}

@Composable
private fun TaskRow(task: StudyTask, onToggle: (StudyTask) -> Unit) {
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp)) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = task.done, onCheckedChange = { onToggle(task) })
            Column(Modifier.weight(1f)) {
                Text(task.title, style = MaterialTheme.typography.titleMedium)
                Text("${task.subject.ifBlank { "Sin materia" }} · ${SimpleDateFormat("dd MMM", Locale.forLanguageTag("es-ES")).format(Date(task.dueAt))}", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun SubjectScreen(subjects: List<StudySubject>, modifier: Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp)) {
        Text("Materias", style = MaterialTheme.typography.headlineMedium)
        if (subjects.isEmpty()) Text("Crea una materia con + para organizar tus actividades.", Modifier.padding(top = 12.dp))
        subjects.forEach { subject ->
            Card(Modifier.fillMaxWidth().padding(top = 8.dp)) { Text(subject.name, Modifier.padding(18.dp), style = MaterialTheme.typography.titleMedium) }
        }
    }
}

@Composable
private fun AddSubjectDialog(subjects: List<StudySubject>, onDismiss: () -> Unit, onSave: (String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Nueva materia") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(name, { name = it; error = null }, label = { Text("Nombre") }, singleLine = true)
                error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            }
        },
        confirmButton = { TextButton(onClick = {
            when {
                name.isBlank() -> error = "Introduce un nombre."
                subjects.any { it.name.equals(name.trim(), ignoreCase = true) } -> error = "Esta materia ya existe."
                else -> onSave(name)
            }
        }) { Text("Guardar") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } }
    )
}

@Composable
private fun AddTaskDialog(subjects: List<StudySubject>, onDismiss: () -> Unit, onSave: (String, String, Long) -> Unit) {
    var title by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf(subjects.firstOrNull()?.name.orEmpty()) }
    var subjectMenuOpen by remember { mutableStateOf(false) }
    var date by remember { mutableStateOf(SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())) }
    var error by remember { mutableStateOf<String?>(null) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Nueva actividad") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(title, { title = it; error = null }, label = { Text("Título") }, singleLine = true)
                Box {
                    OutlinedTextField(
                        value = subject.ifBlank { "Sin materia" },
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Materia") },
                        modifier = Modifier.fillMaxWidth(),
                        trailingIcon = { TextButton(onClick = { subjectMenuOpen = true }) { Text("Elegir") } }
                    )
                    DropdownMenu(expanded = subjectMenuOpen, onDismissRequest = { subjectMenuOpen = false }) {
                        DropdownMenuItem(text = { Text("Sin materia") }, onClick = { subject = ""; subjectMenuOpen = false })
                        subjects.forEach { option ->
                            DropdownMenuItem(text = { Text(option.name) }, onClick = { subject = option.name; subjectMenuOpen = false })
                        }
                    }
                }
                OutlinedTextField(date, { date = it; error = null }, label = { Text("Fecha de entrega (AAAA-MM-DD)") }, singleLine = true)
                error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val titleError = StudyInputValidator.validateTitle(title)
                val parsed = StudyInputValidator.parseDueDate(date)
                if (titleError != null) error = titleError
                else if (parsed == null) error = "Introduce una fecha válida con el formato AAAA-MM-DD."
                else onSave(title, subject, parsed)
            }) { Text("Guardar") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } }
    )
}

@Composable
private fun FocusScreen(modifier: Modifier) {
    var seconds by remember { mutableIntStateOf(25 * 60) }
    var running by remember { mutableStateOf(false) }
    LaunchedEffect(running) {
        while (running && seconds > 0) { delay(1000); seconds-- }
        if (seconds == 0) running = false
    }
    Column(modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("Sesión de estudio", style = MaterialTheme.typography.headlineSmall)
        Text(String.format(Locale.forLanguageTag("es-ES"), "%02d:%02d", seconds / 60, seconds % 60), style = MaterialTheme.typography.displayLarge, modifier = Modifier.padding(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { running = !running }, enabled = seconds > 0) { Text(if (running) "Pausar" else "Iniciar") }
            OutlinedButton(onClick = { running = false; seconds = 25 * 60 }) { Text("Reiniciar") }
        }
    }
}
