package com.example.composedemo

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.composedemo.ui.screens.CounterScreen
import com.example.composedemo.ui.theme.ComposeDemoTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CounterScreenTest {
    
    @get:Rule
    val composeTestRule = createComposeRule()
    
    @Test
    fun counterScreen_initialState() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                CounterScreen()
            }
        }
        
        // Проверяем начальное значение счетчика
        composeTestRule
            .onNodeWithTag("counter_display")
            .assertTextContains("Счетчик: 0")
        
        // Проверяем, что кнопка уменьшения отключена
        composeTestRule
            .onNodeWithTag("decrement_button")
            .assertIsNotEnabled()
        
        // Проверяем, что кнопка увеличения включена
        composeTestRule
            .onNodeWithTag("increment_button")
            .assertIsEnabled()
        
        // Проверяем, что кнопка сброса отключена
        composeTestRule
            .onNodeWithTag("reset_button")
            .assertIsNotEnabled()
    }
    
    @Test
    fun counterScreen_incrementWorks() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                CounterScreen()
            }
        }
        
        // Увеличиваем счетчик
        composeTestRule
            .onNodeWithTag("increment_button")
            .performClick()
        
        // Проверяем новое значение
        composeTestRule
            .onNodeWithTag("counter_display")
            .assertTextContains("Счетчик: 1")
        
        // Проверяем, что кнопка уменьшения теперь активна
        composeTestRule
            .onNodeWithTag("decrement_button")
            .assertIsEnabled()
        
        // Проверяем, что кнопка сброса активна
        composeTestRule
            .onNodeWithTag("reset_button")
            .assertIsEnabled()
    }
    
    @Test
    fun counterScreen_decrementWorks() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                CounterScreen()
            }
        }
        
        // Сначала увеличиваем счетчик
        composeTestRule
            .onNodeWithTag("increment_button")
            .performClick()
        
        // Потом уменьшаем
        composeTestRule
            .onNodeWithTag("decrement_button")
            .performClick()
        
        // Проверяем, что счетчик вернулся к 0
        composeTestRule
            .onNodeWithTag("counter_display")
            .assertTextContains("Счетчик: 0")
        
        // Проверяем, что кнопка уменьшения снова отключена
        composeTestRule
            .onNodeWithTag("decrement_button")
            .assertIsNotEnabled()
    }
    
    @Test
    fun counterScreen_resetWorks() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                CounterScreen()
            }
        }
        
        // Увеличиваем счетчик несколько раз
        repeat(5) {
            composeTestRule
                .onNodeWithTag("increment_button")
                .performClick()
        }
        
        // Проверяем значение
        composeTestRule
            .onNodeWithTag("counter_display")
            .assertTextContains("Счетчик: 5")
        
        // Сбрасываем счетчик
        composeTestRule
            .onNodeWithTag("reset_button")
            .performClick()
        
        // Проверяем сброс
        composeTestRule
            .onNodeWithTag("counter_display")
            .assertTextContains("Счетчик: 0")
    }
    
    @Test
    fun counterScreen_milestoneCardAppears() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                CounterScreen()
            }
        }
        
        // Увеличиваем счетчик до 10
        repeat(10) {
            composeTestRule
                .onNodeWithTag("increment_button")
                .performClick()
        }
        
        // Проверяем появление карточки достижения
        composeTestRule
            .onNodeWithTag("milestone_card")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithText("🎉 Вы достигли 10!")
            .assertIsDisplayed()
    }
    
    @Test 
    fun counterScreen_milestoneCardNotVisibleBelow10() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                CounterScreen()
            }
        }
        
        // Увеличиваем счетчик до 9
        repeat(9) {
            composeTestRule
                .onNodeWithTag("increment_button")
                .performClick()
        }
        
        // Проверяем, что карточка не отображается
        composeTestRule
            .onNodeWithTag("milestone_card")
            .assertDoesNotExist()
    }
    
    @Test
    fun counterScreen_milestoneCardDisappearsAfterReset() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                CounterScreen()
            }
        }
        
        // Увеличиваем счетчик до 10
        repeat(10) {
            composeTestRule
                .onNodeWithTag("increment_button")
                .performClick()
        }
        
        // Проверяем появление карточки
        composeTestRule
            .onNodeWithTag("milestone_card")
            .assertIsDisplayed()
        
        // Сбрасываем счетчик
        composeTestRule
            .onNodeWithTag("reset_button")
            .performClick()
        
        // Проверяем, что карточка исчезла
        composeTestRule
            .onNodeWithTag("milestone_card")
            .assertDoesNotExist()
    }
    
    @Test
    fun counterScreen_rapidClicks() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                CounterScreen()
            }
        }
        
        // Быстрые клики по увеличению
        repeat(15) {
            composeTestRule
                .onNodeWithTag("increment_button")
                .performClick()
        }
        
        // Проверяем корректное значение
        composeTestRule
            .onNodeWithTag("counter_display")
            .assertTextContains("Счетчик: 15")
        
        // Быстрые клики по уменьшению
        repeat(7) {
            composeTestRule
                .onNodeWithTag("decrement_button")
                .performClick()
        }
        
        // Проверяем корректное значение
        composeTestRule
            .onNodeWithTag("counter_display")
            .assertTextContains("Счетчик: 8")
    }
    
    @Test
    fun counterScreen_buttonStatesUpdateCorrectly() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                CounterScreen()
            }
        }
        
        // Начальное состояние (0)
        composeTestRule.onNodeWithTag("decrement_button").assertIsNotEnabled()
        composeTestRule.onNodeWithTag("increment_button").assertIsEnabled()
        composeTestRule.onNodeWithTag("reset_button").assertIsNotEnabled()
        
        // После увеличения (1)
        composeTestRule.onNodeWithTag("increment_button").performClick()
        composeTestRule.onNodeWithTag("decrement_button").assertIsEnabled()
        composeTestRule.onNodeWithTag("increment_button").assertIsEnabled()
        composeTestRule.onNodeWithTag("reset_button").assertIsEnabled()
        
        // После уменьшения обратно до 0
        composeTestRule.onNodeWithTag("decrement_button").performClick()
        composeTestRule.onNodeWithTag("decrement_button").assertIsNotEnabled()
        composeTestRule.onNodeWithTag("increment_button").assertIsEnabled()
        composeTestRule.onNodeWithTag("reset_button").assertIsNotEnabled()
    }
}