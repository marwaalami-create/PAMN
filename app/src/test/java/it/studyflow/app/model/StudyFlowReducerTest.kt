package it.studyflow.app.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class StudyFlowReducerTest {
    private val early = StudyTask("a", "Repasar", "Matemáticas", 10L)
    private val late = StudyTask("b", "Leer", "Historia", 30L)
    private val done = StudyTask("c", "Entregar", "Historia", 20L, done = true)

    @Test fun addTaskKeepsTasksOrderedByDueDate() {
        val result = StudyFlowReducer.addTask(StudyFlowState(tasks = listOf(late)), early)
        assertEquals(listOf(early, late), result.tasks)
    }

    @Test fun pendingAndCompletedTasksAreSeparatedAndOrdered() {
        val state = StudyFlowState(tasks = listOf(late, done, early))
        assertEquals(listOf(early, late), StudyFlowReducer.pendingTasks(state))
        assertEquals(listOf(done), StudyFlowReducer.completedTasks(state))
    }

    @Test fun editTaskUpdatesFieldsAndResortsTasks() {
        val state = StudyFlowState(tasks = listOf(early, late))
        val updated = late.copy(title = "Leer capítulo", dueAt = 5L)
        val result = StudyFlowReducer.updateTask(state, updated)
        assertEquals(listOf(updated, early), result.tasks)
    }

    @Test fun deleteTaskRemovesOnlyTheSelectedTask() {
        val result = StudyFlowReducer.deleteTask(StudyFlowState(tasks = listOf(early, late)), early.id)
        assertEquals(listOf(late), result.tasks)
    }

    @Test fun renameSubjectUpdatesTasksThatUseIt() {
        val subject = StudySubject("math", "Matemáticas")
        val state = StudyFlowState(tasks = listOf(early), subjects = listOf(subject))
        val result = StudyFlowReducer.renameSubject(state, subject.id, " Álgebra ")
        assertEquals("Álgebra", result?.subjects?.single()?.name)
        assertEquals("Álgebra", result?.tasks?.single()?.subject)
    }

    @Test fun renameSubjectRejectsBlankAndDuplicateNames() {
        val first = StudySubject("math", "Matemáticas")
        val second = StudySubject("history", "Historia")
        val state = StudyFlowState(subjects = listOf(first, second))
        assertNull(StudyFlowReducer.renameSubject(state, first.id, "  "))
        assertNull(StudyFlowReducer.renameSubject(state, first.id, " historia "))
    }

    @Test fun deleteSubjectLeavesActivitiesWithoutSubject() {
        val subject = StudySubject("math", "Matemáticas")
        val state = StudyFlowState(tasks = listOf(early), subjects = listOf(subject))
        val result = StudyFlowReducer.deleteSubject(state, subject.id)
        assertTrue(result.subjects.isEmpty())
        assertEquals("", result.tasks.single().subject)
        assertEquals(early.id, result.tasks.single().id)
    }
}
