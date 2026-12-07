package it.studyflow.app.data

import android.app.Application
import it.studyflow.app.model.StudySubject
import it.studyflow.app.model.StudyTask
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

/** Small local store; all serialization runs away from the UI thread. */
class LocalStudyStore(app: Application) {
    private val preferences = app.getSharedPreferences("studyflow", 0)

    suspend fun load(): Pair<List<StudyTask>, List<StudySubject>> = withContext(Dispatchers.IO) {
        val tasks = runCatching {
            JSONArray(preferences.getString("tasks", "[]")).let { array ->
                (0 until array.length()).map { index ->
                    array.getJSONObject(index).let { json ->
                        StudyTask(
                            id = json.getString("id"),
                            title = json.getString("title"),
                            subject = json.getString("subject"),
                            dueAt = json.getLong("dueAt"),
                            done = json.getBoolean("done")
                        )
                    }
                }
            }
        }.getOrDefault(emptyList())
        val subjects = runCatching {
            JSONArray(preferences.getString("subjects", "[]")).let { array ->
                (0 until array.length()).map { index ->
                    array.getJSONObject(index).let { StudySubject(it.getString("id"), it.getString("name")) }
                }
            }
        }.getOrDefault(emptyList())
        tasks to subjects
    }

    suspend fun save(tasks: List<StudyTask>, subjects: List<StudySubject>) = withContext(Dispatchers.IO) {
        val taskJson = JSONArray().apply {
            tasks.forEach { put(JSONObject().put("id", it.id).put("title", it.title).put("subject", it.subject).put("dueAt", it.dueAt).put("done", it.done)) }
        }
        val subjectJson = JSONArray().apply {
            subjects.forEach { put(JSONObject().put("id", it.id).put("name", it.name)) }
        }
        preferences.edit().putString("tasks", taskJson.toString()).putString("subjects", subjectJson.toString()).apply()
    }
}
