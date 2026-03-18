package com.vk.directop.speedkeyboardtyping.i18n

actual fun getSystemLocaleTag(): String {
    return try {
        val lang = js("(typeof navigator !== 'undefined' && navigator.language) ? navigator.language : 'en'") as String
        lang.substringBefore('-').lowercase()
    } catch (_: Throwable) {
        "en"
    }
}
