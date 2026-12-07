package it.studyflow.app.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class StudyInputValidatorTest {
    @Test fun blankTitleIsRejected() {
        assertEquals("Inserisci un titolo.", StudyInputValidator.validateTitle("  "))
    }

    @Test fun nonBlankTitleIsAccepted() {
        assertNull(StudyInputValidator.validateTitle("Ripassare algebra"))
    }

    @Test fun validDateIsParsed() {
        assertNotNull(StudyInputValidator.parseDueDate("2026-12-07"))
    }

    @Test fun impossibleDateIsRejected() {
        assertNull(StudyInputValidator.parseDueDate("2026-02-30"))
    }

    @Test fun dateWithTrailingTextIsRejected() {
        assertNull(StudyInputValidator.parseDueDate("2026-12-07abc"))
    }
}
