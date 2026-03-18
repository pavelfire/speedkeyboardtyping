package com.vk.directop.speedkeyboardtyping.typing

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

private val EnRow1 = listOf('q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o', 'p')
private val EnRow2 = listOf('a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l', ';')
private val EnRow3 = listOf('z', 'x', 'c', 'v', 'b', 'n', 'm', ',', '.', '/')

@Composable
fun EnglishKeyboard(
    nextChar: Char?,
    modifier: Modifier = Modifier,
    show: Boolean = true,
) {
    if (!show) return

    val normalizedNext = nextChar?.let { normalizeCharForCompare(it) }
    val highlight = MaterialTheme.colorScheme.primary
    val keyBg = MaterialTheme.colorScheme.surfaceVariant

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        EnglishKeyboardRow(EnRow1, normalizedNext, highlight, keyBg)
        EnglishKeyboardRow(EnRow2, normalizedNext, highlight, keyBg)
        EnglishKeyboardRow(EnRow3, normalizedNext, highlight, keyBg)
        val isSpace = normalizedNext == ' '
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = if (isSpace) highlight else keyBg,
            tonalElevation = if (isSpace) 2.dp else 0.dp,
            shadowElevation = if (isSpace) 6.dp else 0.dp,
            modifier = Modifier
                .padding(horizontal = 6.dp)
                .width(420.dp)
        ) {
            Text(
                text = "SPACE",
                modifier = Modifier.padding(vertical = 10.dp),
                color = if (isSpace) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

@Composable
private fun EnglishKeyboardRow(
    keys: List<Char>,
    nextChar: Char?,
    highlight: Color,
    keyBg: Color,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        keys.forEach { c ->
            val isHighlighted = nextChar == c
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (isHighlighted) highlight else keyBg,
                tonalElevation = if (isHighlighted) 2.dp else 0.dp,
                shadowElevation = if (isHighlighted) 6.dp else 0.dp,
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                        .width(28.dp)
                ) {
                    Text(
                        text = c.toString(),
                        color = if (isHighlighted) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.labelMedium,
                    )
                }
            }
        }
    }
}
