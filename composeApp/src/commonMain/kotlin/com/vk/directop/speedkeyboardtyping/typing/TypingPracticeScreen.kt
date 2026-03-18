package com.vk.directop.speedkeyboardtyping.typing

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.unit.dp
import com.vk.directop.speedkeyboardtyping.i18n.Strings
import com.vk.directop.speedkeyboardtyping.i18n.UiLanguage
import kotlinx.coroutines.delay
import kotlin.math.max
import kotlin.time.TimeMark
import kotlin.time.TimeSource

@Composable
fun TypingPracticeScreen(
    lesson: TypingLesson,
    seed: Int,
    layout: KeyboardLayout,
    uiLanguage: UiLanguage,
    modifier: Modifier = Modifier,
    onBack: () -> Unit,
    onFinished: (TypingSessionResult) -> Unit,
    showKeyboard: Boolean,
) {
    val target = remember(lesson.id, seed) { generateTargetText(lesson, seed) }
    var typed by remember { mutableStateOf("") }
    var hasFocus by remember { mutableStateOf(false) }

    var startedAt: TimeMark? by remember { mutableStateOf(null) }
    var finished by remember { mutableStateOf(false) }
    var tick by remember { mutableStateOf(0) }

    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        // Иногда браузер/desktop не отдаёт фокус без пользовательского клика.
        // Поэтому ниже есть кнопка “Начать”, которая гарантирует фокус.
        focusRequester.requestFocus()
    }

    // Тикер для обновления таймера/WPM.
    LaunchedEffect(lesson.id, seed) {
        while (!finished) {
            delay(100L)
            tick++
        }
    }

    val elapsedMs = startedAt?.elapsedNow()?.inWholeMilliseconds ?: 0L
    val remainingMs = (lesson.durationMs - elapsedMs).coerceAtLeast(0L)

    val correctChars = countCorrectChars(target, typed)
    val progress = typed.length.coerceAtMost(target.length)
    val nextChar = if (progress < target.length) target[progress] else null
    val lastError = if (typed.isNotEmpty() && progress > 0) {
        val idx = progress - 1
        val expected = normalizeCharForCompare(target[idx])
        val actual = normalizeCharForCompare(typed[idx])
        if (expected != actual) Pair(expected, actual) else null
    } else null

    // Конец урока: либо набрали весь целевой текст, либо время вышло.
    LaunchedEffect(typed, startedAt, tick, finished) {
        if (finished) return@LaunchedEffect
        val timeUp = startedAt != null && elapsedMs >= lesson.durationMs
        val reachedEnd = typed.length >= target.length
        if (timeUp || reachedEnd) {
            finished = true
            val result = TypingSessionResult(
                lessonId = lesson.id,
                target = target,
                typed = typed,
                elapsedMs = elapsedMs,
                correctChars = correctChars,
                totalTypedChars = typed.length,
            )
            onFinished(result)
        }
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TopBar(uiLanguage = uiLanguage, onBack = onBack)

            // Метрики/таймер.
            StatsRow(
                uiLanguage = uiLanguage,
                wpm = TypingSessionResult(
                    lessonId = lesson.id,
                    target = target,
                    typed = typed,
                    elapsedMs = elapsedMs,
                    correctChars = correctChars,
                    totalTypedChars = typed.length,
                ).wpm,
                accuracy = TypingSessionResult(
                    lessonId = lesson.id,
                    target = target,
                    typed = typed,
                    elapsedMs = elapsedMs,
                    correctChars = correctChars,
                    totalTypedChars = typed.length,
                ).accuracy,
                remainingMs = remainingMs,
                progress = progress,
                total = target.length,
            )

            // Целевой текст с подсветкой.
            TargetText(target = target, typed = typed)

            // Скрытый ввод.
            HiddenInput(
                focusRequester = focusRequester,
                onFocusChanged = { hasFocus = it },
                onTypedChange = { newValue ->
                    if (finished) return@HiddenInput
                    if (startedAt == null && newValue.isNotEmpty()) {
                        startedAt = TimeSource.Monotonic.markNow()
                    }
                    typed = newValue.take(target.length)
                },
                typed = typed,
            )

            if (!hasFocus && typed.isEmpty()) {
                StartOverlay(
                    uiLanguage = uiLanguage,
                    onStart = { focusRequester.requestFocus() },
                )
            }

            KeyboardSection(
                layout = layout,
                showKeyboard = showKeyboard,
                nextChar = nextChar,
                lastErrorExpected = lastError?.first,
                lastErrorWrong = lastError?.second,
            )
        }
    }
}

@Composable
private fun TopBar(uiLanguage: UiLanguage, onBack: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = Strings.blindTyping(uiLanguage),
            style = MaterialTheme.typography.titleMedium,
        )
        OutlinedButton(onClick = onBack) { Text(Strings.toCourse(uiLanguage)) }
    }
}

@Composable
private fun StatsRow(
    uiLanguage: UiLanguage,
    wpm: Float,
    accuracy: Float,
    remainingMs: Long,
    progress: Int,
    total: Int,
) {
    val remainingSec = (remainingMs / 1000L).coerceAtLeast(0L)
    val mm = remainingSec / 60L
    val ss = remainingSec % 60L
    val timeText = "${twoDigits(mm)}:${twoDigits(ss)}"

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        StatChip(title = "WPM", value = wpm.toInt().toString())
        StatChip(title = Strings.accuracy(uiLanguage), value = "${accuracy.toInt()}%")
        StatChip(title = Strings.remaining(uiLanguage), value = timeText)
        StatChip(title = Strings.progress(uiLanguage), value = "${progress}/${total}")
    }
}

private fun twoDigits(v: Long): String = if (v < 10) "0$v" else v.toString()

@Composable
private fun StatChip(title: String, value: String) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
        color = MaterialTheme.colorScheme.surfaceVariant,
        modifier = Modifier.width(110.dp)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(title, style = MaterialTheme.typography.labelSmall)
            Text(value, style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun TargetText(target: String, typed: String) {
    val colors = buildAnnotatedString {
        val typedLen = typed.length.coerceAtMost(target.length)

        // Для Web/Large target показываем только небольшой кусок около текущего места.
        val windowSize = 240
        val windowStart = (typedLen - 80).coerceAtLeast(0)
        val windowEnd = (windowStart + windowSize).coerceAtMost(target.length)

        if (windowStart > 0) {
            pushStyle(SpanStyle(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)))
            append("…")
            pop()
        }

        for (i in windowStart until windowEnd) {
            val expected = target[i]
            val typedChar = if (i < typedLen) typed[i] else null
            val ch = if (expected == ' ') '·' else expected
            val spanStyle = when {
                i < typedLen && normalizeCharForCompare(typedChar!!) != normalizeCharForCompare(expected) ->
                    SpanStyle(color = MaterialTheme.colorScheme.error)
                i < typedLen ->
                    SpanStyle(color = MaterialTheme.colorScheme.primary)
                else ->
                    SpanStyle(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f))
            }
            pushStyle(spanStyle)
            append(ch)
            pop()
        }

        if (windowEnd < target.length) {
            pushStyle(SpanStyle(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f)))
            append("…")
            pop()
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = colors,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Unspecified,
            )
        }
    }
}

private class BulletVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val bullets = "•".repeat(text.text.length)
        return TransformedText(
            text = AnnotatedString(bullets),
            offsetMapping = OffsetMapping.Identity
        )
    }
}

@Composable
private fun HiddenInput(
    focusRequester: FocusRequester,
    onFocusChanged: (Boolean) -> Unit,
    onTypedChange: (String) -> Unit,
    typed: String,
) {
    val visualTransformation = remember { BulletVisualTransformation() }

    // Важно: на Web фокус без взаимодействия может не появляться.
    BasicTextField(
        value = typed,
        onValueChange = { onTypedChange(it) },
        modifier = Modifier
            .size(1.dp)
            .background(Color.Transparent)
            .focusRequester(focusRequester)
            .onFocusChanged { onFocusChanged(it.isFocused) }
            .padding(0.dp),
        cursorBrush = SolidColor(Color.Transparent),
        visualTransformation = visualTransformation,
        singleLine = true,
    )
}

@Composable
private fun StartOverlay(uiLanguage: UiLanguage, onStart: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
    ) {
        Button(
            onClick = onStart,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(Strings.startClickFocus(uiLanguage))
        }
    }
}

@Composable
private fun KeyboardSection(
    layout: KeyboardLayout,
    showKeyboard: Boolean,
    nextChar: Char?,
    lastErrorExpected: Char?,
    lastErrorWrong: Char?,
) {
    Box(modifier = Modifier.fillMaxWidth()) {
        when (layout) {
            KeyboardLayout.Russian -> RussianKeyboard(
                nextChar = nextChar,
                lastErrorExpected = lastErrorExpected,
                lastErrorWrong = lastErrorWrong,
                show = showKeyboard,
            )
            KeyboardLayout.English -> EnglishKeyboard(
                nextChar = nextChar,
                lastErrorExpected = lastErrorExpected,
                lastErrorWrong = lastErrorWrong,
                show = showKeyboard,
            )
        }
    }
}

