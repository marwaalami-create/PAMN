package it.studyflow.app.model

/** Pure state transformations shared by the ViewModel and unit tests. */
object StudyFlowReducer {
    fun addTask(state: StudyFlowState, task: StudyTask): StudyFlowState =
        state.copy(tasks = (state.tasks + task).sortedBy { it.dueAt })

    fun updateTask(state: StudyFlowState, task: StudyTask): StudyFlowState =
        state.copy(tasks = state.tasks.map { if (it.id == task.id) task else it }.sortedBy { it.dueAt })

    fun deleteTask(state: StudyFlowState, taskId: String): StudyFlowState =
        state.copy(tasks = state.tasks.filterNot { it.id == taskId })

    fun renameSubject(state: StudyFlowState, subjectId: String, name: String): StudyFlowState? {
        val cleanName = name.trim()
        val current = state.subjects.firstOrNull { it.id == subjectId } ?: return null
        if (cleanName.isBlank() || state.subjects.any {
                it.id != subjectId && it.name.equals(cleanName, ignoreCase = true)
            }
        ) return null

        return state.copy(
            subjects = state.subjects.map { if (it.id == subjectId) it.copy(name = cleanName) else it },
            tasks = state.tasks.map { if (it.subject == current.name) it.copy(subject = cleanName) else it }
        )
    }

    fun deleteSubject(state: StudyFlowState, subjectId: String): StudyFlowState {
        val current = state.subjects.firstOrNull { it.id == subjectId } ?: return state
        return state.copy(
            subjects = state.subjects.filterNot { it.id == subjectId },
            tasks = state.tasks.map { if (it.subject == current.name) it.copy(subject = "") else it }
        )
    }

    fun pendingTasks(state: StudyFlowState): List<StudyTask> = state.tasks.filterNot { it.done }.sortedBy { it.dueAt }

    fun completedTasks(state: StudyFlowState): List<StudyTask> = state.tasks.filter { it.done }.sortedBy { it.dueAt }
}
