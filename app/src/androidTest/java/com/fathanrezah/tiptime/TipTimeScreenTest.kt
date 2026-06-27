package com.fathanrezah.tiptime

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import com.fathanrezah.tiptime.ui.theme.TipTimeTheme
import org.junit.Rule
import org.junit.Test

class TipTimeScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun enteringBillAndCustomPercentage_updatesTipReactively() {
        composeTestRule.setContent {
            TipTimeTheme(dynamicColor = false) {
                TipTimeScreen()
            }
        }

        composeTestRule.onNodeWithTag("amount_input")
            .performTextInput("100000")

        composeTestRule.onNodeWithTag("tip_input")
            .performTextClearance()
        composeTestRule.onNodeWithTag("tip_input")
            .performTextInput("10")

        composeTestRule.onNodeWithTag("tip_result")
            .assertIsDisplayed()
            .assertTextContains("10.000")
    }
}
