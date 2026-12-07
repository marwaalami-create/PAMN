package it.studyflow.app.model

data class StudyTask(
    val id: String,
    val title: String,
    val subject: String,
    val dueAt: Long,
    val done: Boolean = false
)

data class StudySubject(val id: String, val name: String)

data class StudyFlowState(
    val tasks: List<StudyTask> = emptyList(),
    val subjects: List<StudySubject> = emptyList(),
    val isLoaded: Boolean = false
)
