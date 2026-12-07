package it.studyflow.app.model

import java.text.ParsePosition
import java.text.SimpleDateFormat
import java.util.Locale

object StudyInputValidator {
    fun validateTitle(title: String): String? = if (title.isBlank()) "Inserisci un titolo." else null

    fun parseDueDate(value: String): Long? {
        val format = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply { isLenient = false }
        val position = ParsePosition(0)
        val parsed = format.parse(value, position) ?: return null
        return parsed.time.takeIf { position.index == value.length }
    }
}
