package com.miguelaguilar.financebalance.utils

import android.icu.lang.UCharacter
import android.icu.lang.UProperty
import android.text.InputFilter
import android.text.Spanned
import android.util.Patterns
import android.widget.EditText
import androidx.compose.foundation.text.input.TextFieldBuffer

fun isValidEmail(email : String) : Boolean = Patterns.EMAIL_ADDRESS.matcher(email).matches()
fun isValidPassword(pass : String) : Boolean = pass.length >= 8

fun Double.formattedAmount() : Double= String.format("%.2f", this).toDouble()

fun Int.toDoubledFormattedAmount(): Double {
    return this / 100.0
}

fun Double.toUnformattedAmount(): Int {
    return this.times(100).toInt()

}

class NoEmojiOrSpecialCharFilter : InputFilter {
    // Regex válido para Kotlin: permite letras (con acento), números, guiones y espacios
    private val regex = Regex("[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ0-9\\-\\s]")
    override fun filter(
        source: CharSequence?,
        start: Int,
        end: Int,
        dest: Spanned?,
        dstart: Int,
        dend: Int
    ): CharSequence? {
        if (source == null) return null
        val filtered = source.filter { char ->
            regex.matches(char.toString())
        }
        return if (filtered.length == source.length) null else filtered
    }
}

class NoEmojiSpecialCharNumbersFilter : InputFilter {
    // Regex válido para Kotlin: permite solo letras (con acento) y espacios
    private val regex = Regex("[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ\\s]")
    override fun filter(
        source: CharSequence?,
        start: Int,
        end: Int,
        dest: Spanned?,
        dstart: Int,
        dend: Int
    ): CharSequence? {
        if (source == null) return null
        val filtered = source.filter { char ->
            regex.matches(char.toString())
        }
        return if (filtered.length == source.length) null else filtered
    }
}

class NoEmojisFilter : InputFilter{
    override fun filter(
        source: CharSequence?,
        start: Int,
        end: Int,
        dest: Spanned?,
        dstart: Int,
        dend: Int
    ): CharSequence? {
        if (source == null) return null
        val filtered = source.subSequence(start, end).filterNoEmojis()
        return if (filtered.length == end - start) null else filtered
    }
}

fun EditText.setNoEmojiOrSpecialCharFilter() {
    val currentFilters = this.filters?.toMutableList() ?: mutableListOf()
    currentFilters.add(NoEmojiOrSpecialCharFilter())
    this.filters = currentFilters.toTypedArray()
}

fun String.setNoEmojisNoNumbersNoSpecialCharFilter(): String {
    val allowedCharacters = Regex("[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ\\s]")
    return filter { char -> allowedCharacters.matches(char.toString()) }
}

fun TextFieldBuffer.filterNoEmojis() {
    toString().emojiRanges().asReversed().forEach { range ->
        replace(range.first, range.last + 1, "")
    }
}

private fun CharSequence.emojiRanges(): List<IntRange> {
    val ranges = mutableListOf<IntRange>()
    var index = 0
    var rangeStart = -1

    while (index < length) {
        val codePoint = Character.codePointAt(this, index)
        val nextIndex = index + Character.charCount(codePoint)
        val nextCodePoint = if (nextIndex < length) Character.codePointAt(this, nextIndex) else -1
        val remove = UCharacter.hasBinaryProperty(codePoint, UProperty.EMOJI_PRESENTATION) ||
            UCharacter.hasBinaryProperty(codePoint, UProperty.EMOJI_MODIFIER) ||
            codePoint == 0x200D ||
            codePoint == 0x20E3 ||
            codePoint == 0xFE0F ||
            codePoint in 0xE0020..0xE007F ||
            (nextCodePoint == 0xFE0F || nextCodePoint == 0x20E3) &&
            UCharacter.hasBinaryProperty(codePoint, UProperty.EMOJI)

        if (remove) {
            if (rangeStart < 0) rangeStart = index
        } else if (rangeStart >= 0) {
            ranges.add(rangeStart until index)
            rangeStart = -1
        }
        index = nextIndex
    }

    if (rangeStart >= 0) ranges.add(rangeStart until length)
    return ranges
}

private fun CharSequence.filterNoEmojis(): String {
    val ranges = emojiRanges()
    if (ranges.isEmpty()) return toString()

    return buildString {
        var index = 0
        ranges.forEach { range ->
            append(subSequence(index, range.first))
            index = range.last + 1
        }
        append(subSequence(index, length))
    }
}

fun EditText.setNoEmojisNoNumbersNoSpecialCharFilter(){
    val currentFilters = this.filters?.toMutableList() ?: mutableListOf()
    currentFilters.add(NoEmojiSpecialCharNumbersFilter())
    this.filters = currentFilters.toTypedArray()
}

fun EditText.setNoEmojiFilter(){
    val currentFilters = this.filters?.toMutableList() ?: mutableListOf()
    currentFilters.add(NoEmojisFilter())
    this.filters = currentFilters.toTypedArray()
}
