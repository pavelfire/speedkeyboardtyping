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
import androidx.compose.foundation.layout.size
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
import com.vk.directop.speedkeyboardtyping.i18n.Strings
import com.vk.directop.speedkeyboardtyping.i18n.UiLanguage
import com.vk.directop.speedkeyboardtyping.i18n.defaultUiLanguage
import com.vk.directop.speedkeyboardtyping.typing.KeyboardLayout
import com.vk.directop.speedkeyboardtyping.typing.TypingCourseData
import com.vk.directop.speedkeyboardtyping.typing.TypingPracticeScreen
import com.vk.directop.speedkeyboardtyping.typing.TypingSessionResult

private fun newSeed(): Int = Random.nextInt(Int.MAX_VALUE)

private sealed class Screen {
    data object LayoutSelection : Screen()
    data class Course(val uiLanguage: UiLanguage, val layout: KeyboardLayout) : Screen()
    data class Practice(val uiLanguage: UiLanguage, val layout: KeyboardLayout, val lessonIndex: Int) : Screen()
    data class Summary(val uiLanguage: UiLanguage, val layout: KeyboardLayout, val lessonIndex: Int, val result: TypingSessionResult) : Screen()
}

@Composable
@Preview
fun App() {
    MaterialTheme {
        var screen by remember { mutableStateOf<Screen>(Screen.LayoutSelection) }
        var showKeyboard by remember { mutableStateOf(true) }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .safeContentPadding()
        ) {
            when (val s = screen) {
                Screen.LayoutSelection -> {
                    LayoutSelectionScreen(
                        onSelect = { uiLang, layout ->
                            screen = Screen.Course(uiLanguage = uiLang, layout = layout)
                        }
                    )
                }

                is Screen.Course -> {
                    val course = TypingCourseData.courseFor(s.layout)
                    CourseScreen(
                        uiLanguage = s.uiLanguage,
                        courseTitle = course.title,
                        lessons = course.lessons,
                        showKeyboard = showKeyboard,
                        onToggleKeyboard = { showKeyboard = !showKeyboard },
                        onBack = { screen = Screen.LayoutSelection },
                        onStart = { idx ->
                            screen = Screen.Practice(uiLanguage = s.uiLanguage, layout = s.layout, lessonIndex = idx)
                        }
                    )
                }

                is Screen.Practice -> {
                    val course = TypingCourseData.courseFor(s.layout)
                    val lesson = course.lessons[s.lessonIndex]
                    TypingPracticeScreen(
                        lesson = lesson,
                        seed = newSeed(),
                        layout = s.layout,
                        uiLanguage = s.uiLanguage,
                        onBack = { screen = Screen.Course(uiLanguage = s.uiLanguage, layout = s.layout) },
                        onFinished = { result ->
                            screen = Screen.Summary(uiLanguage = s.uiLanguage, layout = s.layout, lessonIndex = s.lessonIndex, result = result)
                        },
                        showKeyboard = showKeyboard,
                    )
                }

                is Screen.Summary -> {
                    val course = TypingCourseData.courseFor(s.layout)
                    SummaryScreen(
                        uiLanguage = s.uiLanguage,
                        result = s.result,
                        lessonTitle = course.lessons[s.lessonIndex].title,
                        onBackToCourse = { screen = Screen.Course(uiLanguage = s.uiLanguage, layout = s.layout) },
                        onBackToLayout = { screen = Screen.LayoutSelection },
                        onRepeat = {
                            screen = Screen.Practice(uiLanguage = s.uiLanguage, layout = s.layout, lessonIndex = s.lessonIndex)
                        },
                        onNext = {
                            val next = s.lessonIndex + 1
                            screen = if (next < course.lessons.size) {
                                Screen.Practice(uiLanguage = s.uiLanguage, layout = s.layout, lessonIndex = next)
                            } else {
                                Screen.Course(uiLanguage = s.uiLanguage, layout = s.layout)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun LayoutSelectionScreen(
    onSelect: (UiLanguage, KeyboardLayout) -> Unit,
) {
    var uiLanguage by remember { mutableStateOf(defaultUiLanguage()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = Strings.uiLanguage(uiLanguage),
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(bottom = 8.dp),
        )
        Row(
            modifier = Modifier.padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            OutlinedButton(
                onClick = { uiLanguage = UiLanguage.Russian },
                modifier = Modifier.size(height = 40.dp, width = 120.dp),
            ) {
                Text(Strings.langRussian(uiLanguage))
            }
            OutlinedButton(
                onClick = { uiLanguage = UiLanguage.English },
                modifier = Modifier.size(height = 40.dp, width = 120.dp),
            ) {
                Text(Strings.langEnglish(uiLanguage))
            }
        }

        Text(
            text = Strings.chooseLayout(uiLanguage),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp),
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterHorizontally),
        ) {
            Button(
                onClick = { onSelect(uiLanguage, KeyboardLayout.Russian) },
                modifier = Modifier.size(width = 180.dp, height = 80.dp),
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(Strings.layoutRussian(uiLanguage), style = MaterialTheme.typography.titleMedium)
                    Text("АБВГД…", style = MaterialTheme.typography.bodySmall)
                }
            }
            Button(
                onClick = { onSelect(uiLanguage, KeyboardLayout.English) },
                modifier = Modifier.size(width = 180.dp, height = 80.dp),
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(Strings.layoutEnglish(uiLanguage), style = MaterialTheme.typography.titleMedium)
                    Text("QWERTY…", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun CourseScreen(
    uiLanguage: UiLanguage,
    courseTitle: String,
    lessons: List<com.vk.directop.speedkeyboardtyping.typing.TypingLesson>,
    showKeyboard: Boolean,
    onToggleKeyboard: () -> Unit,
    onBack: () -> Unit,
    onStart: (Int) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            OutlinedButton(onClick = onBack) { Text(Strings.back(uiLanguage)) }
            Text(text = courseTitle, style = MaterialTheme.typography.headlineSmall)
            Box(modifier = Modifier.size(90.dp, 48.dp))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(text = Strings.keyboardHints(uiLanguage, Strings.onOff(uiLanguage, showKeyboard)))
            OutlinedButton(onClick = onToggleKeyboard) {
                Text(if (showKeyboard) Strings.hide(uiLanguage) else Strings.show(uiLanguage))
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
                            Text(text = Strings.durationMinutes(uiLanguage, lesson.durationMs / 60000L))
                            Button(onClick = { onStart(idx) }) { Text(Strings.start(uiLanguage)) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryScreen(
    uiLanguage: UiLanguage,
    result: TypingSessionResult,
    lessonTitle: String,
    onBackToCourse: () -> Unit,
    onBackToLayout: () -> Unit,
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
        Text(text = Strings.results(uiLanguage, lessonTitle), style = MaterialTheme.typography.headlineSmall)
        Spacer8()
        Text(text = "WPM: ${result.wpm.toInt()}", style = MaterialTheme.typography.titleMedium)
        Text(text = "${Strings.accuracy(uiLanguage)}: ${result.accuracy.toInt()}%", style = MaterialTheme.typography.titleMedium)
        Text(text = Strings.time(uiLanguage, result.elapsedMs / 1000), style = MaterialTheme.typography.bodyMedium)
        Spacer8()

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Button(onClick = onRepeat, modifier = Modifier.fillMaxWidth()) { Text(Strings.repeatLesson(uiLanguage)) }
            Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) { Text(Strings.nextLesson(uiLanguage)) }
            OutlinedButton(onClick = onBackToCourse, modifier = Modifier.fillMaxWidth()) { Text(Strings.toCourseSelect(uiLanguage)) }
            OutlinedButton(onClick = onBackToLayout, modifier = Modifier.fillMaxWidth()) { Text(Strings.selectLayout(uiLanguage)) }
        }
    }
}

@Composable
private fun Spacer8() {
    Box(modifier = Modifier.padding(vertical = 8.dp))
}