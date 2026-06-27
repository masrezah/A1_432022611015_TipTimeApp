package com.fathanrezah.tiptime

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TipCalculatorTest {

    @Test
    fun calculateTip_standardPercentage_returnsAccurateValue() {
        val result = calculateTip(
            amount = 150_000.0,
            tipPercent = 10.0,
            roundUp = false,
        )

        assertEquals(15_000.0, result, 0.001)
    }

    @Test
    fun calculateTip_roundUpEnabled_roundsToNextWholeNumber() {
        val result = calculateTip(
            amount = 101.0,
            tipPercent = 15.0,
            roundUp = true,
        )

        assertEquals(16.0, result, 0.001)
    }

    @Test
    fun calculateTip_emptyOrInvalidEquivalent_returnsZero() {
        assertEquals(0.0, calculateTip(0.0, 15.0, false), 0.001)
        assertEquals(0.0, calculateTip(100.0, -1.0, false), 0.001)
    }

    @Test
    fun decimalParser_acceptsCommaAndDot() {
        assertEquals(12.5, "12,5".toDecimalOrNull() ?: 0.0, 0.001)
        assertEquals(12.5, "12.5".toDecimalOrNull() ?: 0.0, 0.001)
        assertNull("".toDecimalOrNull())
        assertNull("abc".toDecimalOrNull())
    }

    @Test
    fun decimalInputValidation_rejectsUnsafeCharactersAndMultipleSeparators() {
        assertTrue(isValidDecimalInput("", maxIntegerDigits = 12))
        assertTrue(isValidDecimalInput("100000,50", maxIntegerDigits = 12))
        assertFalse(isValidDecimalInput("10.000,50", maxIntegerDigits = 12))
        assertFalse(isValidDecimalInput("12abc", maxIntegerDigits = 12))
        assertFalse(isValidDecimalInput("12,3,4", maxIntegerDigits = 12))
    }
}
