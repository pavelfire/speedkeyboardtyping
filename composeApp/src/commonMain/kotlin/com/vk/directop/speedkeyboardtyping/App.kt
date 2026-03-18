package com.vk.directop.speedkeyboardtyping
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import kotlin.random.Random
import com.vk.directop.speedkeyboardtyping.typing.TypingCourseData
import com.vk.directop.speedkeyboardtyping.typing.TypingPracticeScreen
import com.vk.directop.speedkeyboardtyping.typing.TypingSessionResult

private fun newSeed(): Int = Random.nextInt(Int.MAX_VALUE)

private sealed class Screen {
    data object Course : Screen()
    data class Practice(val lessonIndex: Int) : Screen()
    data class Summary(val lessonIndex: Int, val result: TypingSessionResult) : Screen()
}

@Composable
@Preview
fun App() {
    MaterialTheme {
        val course = TypingCourseData.course
        var screen by remember { mutableStateOf<Screen>(Screen.Course) }
        var showKeyboard by remember { mutableStateOf(true) }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .safeContentPadding()
        ) {
            when (val s = screen) {
                Screen.Course -> {
                    CourseScreen(
                        courseTitle = course.title,
                        lessons = course.lessons,
                        showKeyboard = showKeyboard,
                        onToggleKeyboard = { showKeyboard = !showKeyboard },
                        onStart = { idx ->
                            screen = Screen.Practice(lessonIndex = idx)
                        }
                    )
                }

                is Screen.Practice -> {
                    val lesson = course.lessons[s.lessonIndex]
                    TypingPracticeScreen(
                        lesson = lesson,
                        seed = newSeed(),
                        onBack = { screen = Screen.Course },
                        onFinished = { result ->
                            screen = Screen.Summary(lessonIndex = s.lessonIndex, result = result)
                        },
                        showKeyboard = showKeyboard,
                    )
                }

                is Screen.Summary -> {
                    SummaryScreen(
                        result = s.result,
                        lessonTitle = course.lessons[s.lessonIndex].title,
                        onBackToCourse = { screen = Screen.Course },
                        onRepeat = {
                            screen = Screen.Practice(lessonIndex = s.lessonIndex)
                        },
                        onNext = {
                            val next = s.lessonIndex + 1
                            screen = if (next < course.lessons.size) {
                                Screen.Practice(lessonIndex = next)
                            } else {
                                Screen.Course
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun CourseScreen(
    courseTitle: String,
    lessons: List<com.vk.directop.speedkeyboardtyping.typing.TypingLesson>,
    showKeyboard: Boolean,
    onToggleKeyboard: () -> Unit,
    onStart: (Int) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = courseTitle,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(top = 10.dp, bottom = 6.dp),
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            val kbText = if (showKeyboard) "вкл" else "выкл"
            Text(text = "Клавиатура подсказки: $kbText")
            OutlinedButton(onClick = onToggleKeyboard) {
                Text(if (showKeyboard) "Скрыть" else "Показать")
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            itemsIndexed(lessons) { idx, lesson ->
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    tonalElevation = 0.dp,
                    shadowElevation = 0.dp,
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(text = "${idx + 1}. ${lesson.title}", style = MaterialTheme.typography.titleMedium)
                        Text(text = lesson.description, style = MaterialTheme.typography.bodyMedium)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(text = "Длительность: ${lesson.durationMs / 60000L} мин")
                            Button(onClick = { onStart(idx) }) { Text("Старт") }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryScreen(
    result: TypingSessionResult,
    lessonTitle: String,
    onBackToCourse: () -> Unit,
    onRepeat: () -> Unit,
    onNext: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(text = "Итоги: $lessonTitle", style = MaterialTheme.typography.headlineSmall)
        Spacer8()
        Text(text = "WPM: ${result.wpm.toInt()}", style = MaterialTheme.typography.titleMedium)
        Text(text = "Точность: ${result.accuracy.toInt()}%", style = MaterialTheme.typography.titleMedium)
        Text(text = "Время: ${result.elapsedMs / 1000}s", style = MaterialTheme.typography.bodyMedium)
        Spacer8()

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(onClick = onRepeat, modifier = Modifier.fillMaxWidth()) { Text("Повторить урок") }
            Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) { Text("Следующий урок") }
            OutlinedButton(onClick = onBackToCourse, modifier = Modifier.fillMaxWidth()) { Text("К выбору уроков") }
        }
    }
}

@Composable
private fun Spacer8() {
    Box(modifier = Modifier.padding(vertical = 8.dp))
}