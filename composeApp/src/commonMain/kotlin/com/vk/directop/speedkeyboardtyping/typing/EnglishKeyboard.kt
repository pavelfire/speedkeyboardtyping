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
    lastErrorExpected: Char? = null,
    lastErrorWrong: Char? = null,
    modifier: Modifier = Modifier,
    show: Boolean = true,
) {
    if (!show) return

    val normalizedNext = nextChar?.let { normalizeCharForCompare(it) }
    val normalizedExpected = lastErrorExpected?.let { normalizeCharForCompare(it) }
    val normalizedWrong = lastErrorWrong?.let { normalizeCharForCompare(it) }
    val highlight = MaterialTheme.colorScheme.primary
    val errorColor = MaterialTheme.colorScheme.error
    val expectedColor = MaterialTheme.colorScheme.tertiary
    val keyBg = MaterialTheme.colorScheme.surfaceVariant

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        EnglishKeyboardRow(EnRow1, normalizedNext, normalizedExpected, normalizedWrong, highlight, expectedColor, errorColor, keyBg)
        EnglishKeyboardRow(EnRow2, normalizedNext, normalizedExpected, normalizedWrong, highlight, expectedColor, errorColor, keyBg)
        EnglishKeyboardRow(EnRow3, normalizedNext, normalizedExpected, normalizedWrong, highlight, expectedColor, errorColor, keyBg)
        val isSpace = normalizedNext == ' '
        val isSpaceWrong = normalizedWrong == ' '
        val isSpaceExpected = normalizedExpected == ' '
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = when {
                isSpace -> highlight
                isSpaceWrong -> errorColor
                isSpaceExpected -> expectedColor
                else -> keyBg
            },
            tonalElevation = if (isSpace || isSpaceWrong || isSpaceExpected) 2.dp else 0.dp,
            shadowElevation = if (isSpace || isSpaceWrong) 6.dp else 0.dp,
            modifier = Modifier
                .padding(horizontal = 6.dp)
                .width(420.dp)
        ) {
            Text(
                text = "SPACE",
                modifier = Modifier.padding(vertical = 10.dp),
                color = when {
                    isSpace -> MaterialTheme.colorScheme.onPrimary
                    isSpaceWrong -> MaterialTheme.colorScheme.onError
                    isSpaceExpected -> MaterialTheme.colorScheme.onTertiary
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                },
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
    expectedChar: Char?,
    wrongChar: Char?,
    highlight: Color,
    expectedColor: Color,
    errorColor: Color,
    keyBg: Color,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        keys.forEach { c ->
            val isNext = nextChar == c
            val isWrong = wrongChar == c
            val isExpected = expectedChar == c && !isNext
            val keyColor = when {
                isNext -> highlight
                isWrong -> errorColor
                isExpected -> expectedColor
                else -> keyBg
            }
            val textColor = when {
                isNext -> MaterialTheme.colorScheme.onPrimary
                isWrong -> MaterialTheme.colorScheme.onError
                isExpected -> MaterialTheme.colorScheme.onTertiary
                else -> MaterialTheme.colorScheme.onSurfaceVariant
            }
            val elevated = isNext || isWrong || isExpected
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = keyColor,
                tonalElevation = if (elevated) 2.dp else 0.dp,
                shadowElevation = if (isNext || isWrong) 6.dp else 0.dp,
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                        .width(28.dp)
                ) {
                    Text(
                        text = c.toString(),
                        color = textColor,
                        style = MaterialTheme.typography.labelMedium,
                    )
                }
            }
        }
    }
}
