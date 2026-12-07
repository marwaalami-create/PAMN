package it.studyflow.app

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import it.studyflow.app.data.LocalStudyStore
import it.studyflow.app.model.StudyFlowState
import it.studyflow.app.model.StudySubject
import it.studyflow.app.model.StudyTask
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.UUID

class StudyFlowViewModel(app: Application) : AndroidViewModel(app) {
    private val store = LocalStudyStore(app)
    private val _state = MutableStateFlow(StudyFlowState())
    val state: StateFlow<StudyFlowState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val (tasks, subjects) = store.load()
            _state.value = StudyFlowState(tasks.sortedBy { it.dueAt }, subjects, isLoaded = true)
        }
    }

    fun addSubject(name: String) {
        val cleanName = name.trim()
        val current = _state.value
        if (!current.isLoaded || cleanName.isBlank() || current.subjects.any { it.name.equals(cleanName, ignoreCase = true) }) return
        update(current.copy(subjects = current.subjects + StudySubject(UUID.randomUUID().toString(), cleanName)))
    }

    fun addTask(title: String, subject: String, dueAt: Long) {
        val cleanTitle = title.trim()
        val current = _state.value
        if (!current.isLoaded || cleanTitle.isBlank()) return
        val task = StudyTask(UUID.randomUUID().toString(), cleanTitle, subject.trim(), dueAt)
        update(current.copy(tasks = (current.tasks + task).sortedBy { it.dueAt }))
    }

    fun toggle(task: StudyTask) {
        val current = _state.value
        if (!current.isLoaded) return
        update(current.copy(tasks = current.tasks.map { if (it.id == task.id) it.copy(done = !it.done) else it }))
    }

    private fun update(newState: StudyFlowState) {
        _state.value = newState
        val snapshot = newState
        viewModelScope.launch { withContext(Dispatchers.IO) { store.save(snapshot.tasks, snapshot.subjects) } }
    }
}
