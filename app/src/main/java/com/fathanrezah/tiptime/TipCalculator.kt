package com.fathanrezah.tiptime

import java.text.NumberFormat
import java.util.Locale
import kotlin.math.ceil

/**
 * Pure business-logic function. It has no dependency on Compose, so it can be
 * tested independently from the user interface.
 */
fun calculateTip(
    amount: Double,
    tipPercent: Double,
    roundUp: Boolean,
): Double {
    if (amount <= 0.0 || tipPercent < 0.0) return 0.0

    val rawTip = amount * tipPercent / 100.0
    return if (roundUp) ceil(rawTip) else rawTip
}

/** Converts Indonesian or international decimal input safely. */
fun String.toDecimalOrNull(): Double? =
    trim()
        .replace(',', '.')
        .takeIf { it.isNotEmpty() }
        ?.toDoubleOrNull()

/**
 * Allows an empty value while the user is editing and limits the input to a
 * single decimal separator with at most two decimal digits.
 */
fun isValidDecimalInput(value: String, maxIntegerDigits: Int): Boolean {
    if (value.isEmpty()) return true
    val pattern = Regex("^\\d{0,$maxIntegerDigits}([.,]\\d{0,2})?$")
    return pattern.matches(value)
}

fun formatRupiah(value: Double): String =
    NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID")).format(value)
