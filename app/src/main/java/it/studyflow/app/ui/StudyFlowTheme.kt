package it.studyflow.app.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val StudyFlowColors = lightColorScheme(
    primary = Color(0xFF4258B7),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDCE2FF),
    onPrimaryContainer = Color(0xFF111D62),
    secondary = Color(0xFF006B63),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFB4EFE7),
    onSecondaryContainer = Color(0xFF00201C),
    tertiary = Color(0xFF7E4E79),
    background = Color(0xFFF8F7FC),
    surface = Color(0xFFF8F7FC),
    error = Color(0xFFBA1A1A)
)

@Composable
fun StudyFlowTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = StudyFlowColors, content = content)
}
