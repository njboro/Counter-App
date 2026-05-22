package com.example.counterapp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CounterUITest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun initialCount_isZero() {
        // Check if the initial count is 0
        composeTestRule.onNodeWithText("Count: 0").assertIsDisplayed()
    }

    @Test
    fun incrementButton_increasesCount() {
        // Click on the Increment button
        composeTestRule.onNodeWithText("Increment").performClick()

        // Check if the count has increased to 1
        composeTestRule.onNodeWithText("Count: 1").assertIsDisplayed()
    }

    @Test
    fun decrementButton_decreasesCount() {
        // Click on the Increment button first to make count 1
        composeTestRule.onNodeWithText("Increment").performClick()
        
        // Click on the Decrement button
        composeTestRule.onNodeWithText("Decrement").performClick()

        // Check if the count has decreased back to 0
        composeTestRule.onNodeWithText("Count: 0").assertIsDisplayed()
    }

    @Test
    fun resetButton_resetsCount() {
        // Click on the Increment button a few times
        repeat(3) {
            composeTestRule.onNodeWithText("Increment").performClick()
        }
        
        // Verify count is 3
        composeTestRule.onNodeWithText("Count: 3").assertIsDisplayed()

        // Click on the Reset button
        composeTestRule.onNodeWithText("Reset").performClick()

        // Check if the count has been reset to 0
        composeTestRule.onNodeWithText("Count: 0").assertIsDisplayed()
    }
}
