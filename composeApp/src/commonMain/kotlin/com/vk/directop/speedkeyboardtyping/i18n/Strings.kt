package com.vk.directop.speedkeyboardtyping.i18n

enum class UiLanguage {
    Russian,
    English,
}

object Strings {
    fun chooseLayout(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Выберите раскладку"
        UiLanguage.English -> "Choose keyboard layout"
    }

    fun layoutRussian(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Русская"
        UiLanguage.English -> "Russian"
    }

    fun layoutEnglish(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "English"
        UiLanguage.English -> "English"
    }

    fun uiLanguage(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Язык интерфейса"
        UiLanguage.English -> "Interface language"
    }

    fun langRussian(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Русский"
        UiLanguage.English -> "Russian"
    }

    fun langEnglish(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "English"
        UiLanguage.English -> "English"
    }

    fun back(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "← Назад"
        UiLanguage.English -> "← Back"
    }

    fun keyboardHints(lang: UiLanguage, onOff: String) = when (lang) {
        UiLanguage.Russian -> "Клавиатура подсказки: $onOff"
        UiLanguage.English -> "Keyboard hints: $onOff"
    }

    fun hide(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Скрыть"
        UiLanguage.English -> "Hide"
    }

    fun show(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Показать"
        UiLanguage.English -> "Show"
    }

    fun onOff(lang: UiLanguage, isOn: Boolean) = when (lang) {
        UiLanguage.Russian -> if (isOn) "вкл" else "выкл"
        UiLanguage.English -> if (isOn) "on" else "off"
    }

    fun durationMinutes(lang: UiLanguage, min: Long) = when (lang) {
        UiLanguage.Russian -> "Длительность: $min мин"
        UiLanguage.English -> "Duration: $min min"
    }

    fun start(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Старт"
        UiLanguage.English -> "Start"
    }

    fun blindTyping(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Слепая печать"
        UiLanguage.English -> "Blind typing"
    }

    fun toCourse(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "К курсу"
        UiLanguage.English -> "To course"
    }

    fun accuracy(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Точность"
        UiLanguage.English -> "Accuracy"
    }

    fun remaining(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Осталось"
        UiLanguage.English -> "Remaining"
    }

    fun progress(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Прогресс"
        UiLanguage.English -> "Progress"
    }

    fun startClickFocus(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Начать: кликните, чтобы дать фокус вводу"
        UiLanguage.English -> "Start: click to focus input"
    }

    fun results(lang: UiLanguage, lessonTitle: String) = when (lang) {
        UiLanguage.Russian -> "Итоги: $lessonTitle"
        UiLanguage.English -> "Results: $lessonTitle"
    }

    fun time(lang: UiLanguage, sec: Long) = when (lang) {
        UiLanguage.Russian -> "Время: ${sec}s"
        UiLanguage.English -> "Time: ${sec}s"
    }

    fun repeatLesson(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Повторить урок"
        UiLanguage.English -> "Repeat lesson"
    }

    fun nextLesson(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Следующий урок"
        UiLanguage.English -> "Next lesson"
    }

    fun toCourseSelect(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "К выбору уроков"
        UiLanguage.English -> "To lessons"
    }

    fun selectLayout(lang: UiLanguage) = when (lang) {
        UiLanguage.Russian -> "Выбрать раскладку"
        UiLanguage.English -> "Select layout"
    }
}

expect fun getSystemLocaleTag(): String

fun defaultUiLanguage(): UiLanguage {
    val tag = getSystemLocaleTag().lowercase()
    return if (tag.startsWith("ru")) UiLanguage.Russian else UiLanguage.English
}
