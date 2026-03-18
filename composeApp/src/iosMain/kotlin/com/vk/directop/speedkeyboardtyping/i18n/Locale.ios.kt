package com.vk.directop.speedkeyboardtyping.i18n

import platform.Foundation.NSLocale

actual fun getSystemLocaleTag(): String {
    return try {
        @Suppress("UNCHECKED_CAST")
        val preferred = NSLocale.preferredLanguages as? List<*>
        val first = preferred?.firstOrNull() as? String ?: return "en"
        first.substringBefore('-').lowercase()
    } catch (_: Throwable) {
        "en"
    }
}
