package com.vk.directop.speedkeyboardtyping.typing

import kotlin.random.Random

object TypingCourseData {
    // Простая базовая программа для “входа” за пару часов:
    // фокус на моторике и распределении между руками, без словаря.
    val russianCourse = TypingCourse(
        title = "Курс: слепая печать (MVP)",
        lessons = listOf(
            TypingLesson(
                id = "l1_home_left",
                title = "Левая рука: дом. ряд",
                description = "Повторяем базовые клавиши левой руки: ФЫВА.",
                allowedChars = listOf('ф', 'ы', 'в', 'а', ' '),
                targetLength = 420,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "l2_home_right",
                title = "Правая рука: дом. ряд",
                description = "Повторяем базовые клавиши правой руки: ОЛДЖ.",
                allowedChars = listOf('о', 'л', 'д', 'ж', ' '),
                targetLength = 420,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "l3_home_merge",
                title = "Обе руки вместе",
                description = "Домашние клавиши обеих рук в потоке.",
                allowedChars = listOf('ф', 'ы', 'в', 'а', 'о', 'л', 'д', 'ж', ' '),
                targetLength = 480,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "l4_top_left",
                title = "Верхний ряд: слева",
                description = "Учим верхний ряд слева: ЙЦУКЕН.",
                allowedChars = listOf('й', 'ц', 'у', 'к', 'е', 'н', ' ', 'г'),
                targetLength = 520,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "l5_top_right",
                title = "Верхний ряд: справа",
                description = "Учим верхний ряд справа: ГШЩЗХ.",
                allowedChars = listOf('ш', 'щ', 'з', 'х', 'г', ' '),
                targetLength = 520,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "l6_top_merge",
                title = "Склейка верхнего ряда",
                description = "Весь верхний ряд в потоке: ЙЦУКЕНГШЩ.",
                allowedChars = listOf('й', 'ц', 'у', 'к', 'е', 'н', 'г', 'ш', 'щ', ' ', 'з'),
                targetLength = 560,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "l7_bottom_left",
                title = "Нижний ряд: слева",
                description = "Повторяем: ЯЧСМ.",
                allowedChars = listOf('я', 'ч', 'с', 'м', ' ', 'и'),
                targetLength = 520,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "l8_bottom_right",
                title = "Нижний ряд: справа",
                description = "Повторяем: ТЬБЮ.",
                allowedChars = listOf('т', 'ь', 'б', 'ю', ' ', 'а'),
                targetLength = 520,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "l9_full_home_top",
                title = "Почти весь алфавит",
                description = "Поток для обеих рук: ФЫВА + ОЛДЖ + верхние буквы.",
                allowedChars = listOf('й', 'ц', 'у', 'к', 'е', 'н', 'г', 'ш', 'щ', 'з', 'х', 'ф', 'ы', 'в', 'а', 'п', 'р', 'о', 'л', 'д', 'ж', 'э', ' ', 'ь'),
                targetLength = 700,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "l10_full_keyboard",
                title = "Вся клавиатура (буквы)",
                description = "Максимально широкий поток: тренируем скорость и точность.",
                allowedChars = listOf('й', 'ц', 'у', 'к', 'е', 'н', 'г', 'ш', 'щ', 'з', 'х', 'ъ', 'ф', 'ы', 'в', 'а', 'п', 'р', 'о', 'л', 'д', 'ж', 'э', 'я', 'ч', 'с', 'м', 'и', 'т', 'ь', 'б', 'ю', ' ', ' '),
                targetLength = 900,
                durationMs = 12L * 60L * 1000L
            ),
        ),
    )

    val englishCourse = TypingCourse(
        title = "Blind typing course (MVP)",
        lessons = listOf(
            TypingLesson(
                id = "en_l1_home_left",
                title = "Left hand: home row",
                description = "Practice base keys of left hand: ASDF.",
                allowedChars = listOf('a', 's', 'd', 'f', ' '),
                targetLength = 420,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "en_l2_home_right",
                title = "Right hand: home row",
                description = "Practice base keys of right hand: JKL;.",
                allowedChars = listOf('j', 'k', 'l', ';', ' '),
                targetLength = 420,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "en_l3_home_merge",
                title = "Both hands together",
                description = "Home row keys of both hands in a stream.",
                allowedChars = listOf('a', 's', 'd', 'f', 'j', 'k', 'l', ';', ' '),
                targetLength = 480,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "en_l4_top_left",
                title = "Top row: left",
                description = "Learn top row left: QWERT.",
                allowedChars = listOf('q', 'w', 'e', 'r', 't', ' ', 'y'),
                targetLength = 520,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "en_l5_top_right",
                title = "Top row: right",
                description = "Learn top row right: YUIOP.",
                allowedChars = listOf('y', 'u', 'i', 'o', 'p', ' '),
                targetLength = 520,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "en_l6_top_merge",
                title = "Top row combined",
                description = "Full top row: QWERTYUIOP.",
                allowedChars = listOf('q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'p', ' '),
                targetLength = 560,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "en_l7_bottom_left",
                title = "Bottom row: left",
                description = "Practice: ZXCV.",
                allowedChars = listOf('z', 'x', 'c', 'v', ' ', 'b'),
                targetLength = 520,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "en_l8_bottom_right",
                title = "Bottom row: right",
                description = "Practice: BNM,.",
                allowedChars = listOf('b', 'n', 'm', ',', '.', ' '),
                targetLength = 520,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "en_l9_full",
                title = "Almost full alphabet",
                description = "Stream for both hands: home + top rows.",
                allowedChars = listOf('q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'p', 'a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l', ';', ' ', 'z', 'x', 'c', 'v', 'b', 'n', 'm', ',', '.'),
                targetLength = 700,
                durationMs = 10L * 60L * 1000L
            ),
            TypingLesson(
                id = "en_l10_full_keyboard",
                title = "Full keyboard (letters)",
                description = "Wide stream: speed and accuracy training.",
                allowedChars = listOf('q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'p', 'a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l', ';', 'z', 'x', 'c', 'v', 'b', 'n', 'm', ',', '.', '/', ' '),
                targetLength = 900,
                durationMs = 12L * 60L * 1000L
            ),
        ),
    )

    fun courseFor(layout: KeyboardLayout): TypingCourse = when (layout) {
        KeyboardLayout.Russian -> russianCourse
        KeyboardLayout.English -> englishCourse
    }
}

/**
 * Генерирует целевой текст фиксированной длины.
 * Поскольку это MVP: без словаря, только поток символов.
 */
fun generateTargetText(
    lesson: TypingLesson,
    seed: Int,
): String {
    val rnd = Random(seed)
    val allowed = lesson.allowedChars
    require(allowed.isNotEmpty()) { "allowedChars is empty" }

    val sb = StringBuilder(lesson.targetLength)
    var lastWasSpace = false
    while (sb.length < lesson.targetLength) {
        val c = allowed[rnd.nextInt(allowed.size)]
        val out = if (c == ' ') {
            if (lastWasSpace) continue
            lastWasSpace = true
            ' '
        } else {
            lastWasSpace = false
            c
        }
        sb.append(out)
    }
    return sb.toString()
}

/**
 * Удобно: “склеить” сравнение с учетом регистра.
 */
fun normalizeCharForCompare(c: Char): Char {
    // uppercase/lowercase для кириллицы поддерживается корретно.
    return c.lowercaseChar()
}
