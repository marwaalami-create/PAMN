package it.studyflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import it.studyflow.app.ui.StudyFlowApp
import it.studyflow.app.ui.StudyFlowTheme

class MainActivity : ComponentActivity() {
    private val viewModel by viewModels<StudyFlowViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { StudyFlowTheme { StudyFlowApp(viewModel) } }
    }
}
