package com.vk.directop.speedkeyboardtyping.typing

/**
 * Метрики считаются по “параллельному” сравнению целевого текста и введенных символов.
 * Если пользователь печатает с Shift (верхний регистр), считаем это корректным совпадением.
 */
fun countCorrectChars(target: String, typed: String): Int {
    val max = minOf(target.length, typed.length)
    var correct = 0
    for (i in 0 until max) {
        val t = normalizeCharForCompare(target[i])
        val u = normalizeCharForCompare(typed[i])
        if (t == u) correct++
    }
    return correct
}

fun buildColoredTarget(
    target: String,
    typed: String,
): List<CharState> {
    val max = typed.length.coerceAtMost(target.length)
    val out = ArrayList<CharState>(target.length)
    for (i in target.indices) {
        val state = if (i < max) {
            val t = normalizeCharForCompare(target[i])
            val u = normalizeCharForCompare(typed[i])
            if (t == u) CharState.Correct else CharState.Wrong
        } else {
            CharState.Pending
        }
        out.add(state)
    }
    return out
}

enum class CharState {
    Correct,
    Wrong,
    Pending,
}

