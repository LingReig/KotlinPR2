package com.example.module2tasks

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WaterTrackerTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    private fun openTracker() {
        rule.onNodeWithText("Задание 8 — трекер воды").performClick()
    }

    @Test
    fun addWaterButtonIncreasesCounter() {
        openTracker()
        rule.onNodeWithText("+250 мл").assertExists().performClick()
        rule.onNodeWithText("250 мл").assertExists()
    }

    @Test
    fun finishDayResetsWaterAndAdvancesStreakAtThreshold() {
        openTracker()
        rule.onNodeWithText("Завершить день").assertExists()
        repeat(6) { rule.onNodeWithText("+250 мл").performClick() }
        rule.onNodeWithText("1500 мл").assertExists()
        rule.onNodeWithText("Завершить день").performClick()
        rule.onNodeWithText("0 мл").assertExists()
        rule.onNodeWithText("Дней подряд с 1500 мл и больше: 1").assertExists()
    }

    @Test
    fun streakTextResetsAfterShortDay() {
        openTracker()
        repeat(6) { rule.onNodeWithText("+250 мл").performClick() }
        rule.onNodeWithText("Завершить день").performClick()
        rule.onNodeWithText("Дней подряд с 1500 мл и больше: 1").assertExists()
        rule.onNodeWithText("+250 мл").performClick()
        rule.onNodeWithText("Завершить день").performClick()
        rule.onNodeWithText("Дней подряд с 1500 мл и больше: 0").assertExists()
    }
}
