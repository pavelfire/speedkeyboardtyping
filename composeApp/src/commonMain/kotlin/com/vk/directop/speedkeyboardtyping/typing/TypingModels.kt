package com.vk.directop.speedkeyboardtyping.typing

/**
 * Урок = правила генерации целевой строки и ограничение по времени.
 * Для простого MVP в рамках "пары часов" используем поток букв/пробелов
 * (без словаря), чтобы быстро нарастить моторную память.
 */
data class TypingLesson(
    val id: String,
    val title: String,
    val description: String,
    val allowedChars: List<Char>,
    val targetLength: Int,
    val durationMs: Long,
)

data class TypingCourse(
    val title: String,
    val lessons: List<TypingLesson>,
)

data class TypingSessionResult(
    val lessonId: String,
    val target: String,
    val typed: String,
    val elapsedMs: Long,
    val correctChars: Int,
    val totalTypedChars: Int,
) {
    val accuracy: Float
        get() = if (totalTypedChars == 0) 0f else (correctChars.toFloat() / totalTypedChars.toFloat()) * 100f

    val wpm: Float
        get() {
            val minutes = elapsedMs / 60000f
            if (minutes <= 0f) return 0f
            // Классическая формула: 1 слово = 5 символов
            return (correctChars.toFloat() / 5f) / minutes
        }
}

