package com.example.composedemo

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WorkingComposeTest {
    
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()
    
    @Before
    fun setup() {
        // Убеждаемся, что Activity запущена
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule
                .onAllNodes(hasText("Главная"))
                .fetchSemanticsNodes().isNotEmpty()
        }
    }
    
    @Test
    fun test_mainScreenIsDisplayed() {
        // Проверяем, что главный экран отображается
        composeTestRule
            .onNodeWithText("Добро пожаловать в Compose!")
            .assertIsDisplayed()
    }
    
    @Test
    fun test_navigationToCounter() {
        // Переходим к счетчику
        composeTestRule
            .onNodeWithText("Счетчик")
            .performClick()
        
        // Ждем загрузки экрана
        composeTestRule.waitForIdle()
        
        // Проверяем, что мы на экране счетчика
        composeTestRule
            .onNode(hasText("Счетчик: 0", substring = true))
            .assertIsDisplayed()
    }
    
    @Test
    fun test_counterIncrement() {
        // Переходим к счетчику
        composeTestRule
            .onNodeWithText("Счетчик")
            .performClick()
        
        composeTestRule.waitForIdle()
        
        // Увеличиваем счетчик
        composeTestRule
            .onNodeWithText("+1")
            .performClick()
        
        composeTestRule.waitForIdle()
        
        // Проверяем результат
        composeTestRule
            .onNode(hasText("Счетчик: 1", substring = true))
            .assertIsDisplayed()
    }
    
    @Test
    fun test_formValidation() {
        // Переходим к форме
        composeTestRule
            .onNodeWithText("Форма")
            .performClick()
        
        composeTestRule.waitForIdle()
        
        // Пытаемся отправить пустую форму
        composeTestRule
            .onNodeWithText("Отправить")
            .performClick()
        
        composeTestRule.waitForIdle()
        
        // Проверяем ошибки
        composeTestRule
            .onNode(hasText("Имя не может быть пустым"))
            .assertIsDisplayed()
    }
    
    @Test
    fun test_settingsToggle() {
        // Переходим к настройкам
        composeTestRule
            .onNodeWithText("Настройки")
            .performClick()
        
        composeTestRule.waitForIdle()
        
        // Проверяем начальное состояние
        composeTestRule
            .onNode(hasText("• Темная тема: выключена"))
            .assertIsDisplayed()
        
        // Находим и кликаем переключатель
        composeTestRule
            .onAllNodes(isToggleable())
            .filter(hasAnyAncestor(hasText("Темная тема")))
            .onFirst()
            .performClick()
        
        composeTestRule.waitForIdle()
        
        // Проверяем новое состояние
        composeTestRule
            .onNode(hasText("• Темная тема: включена"))
            .assertIsDisplayed()
    }
    
    @Test
    fun test_multiScreenNavigation() {
        val screens = listOf(
            "Счетчик" to "Счетчик:",
            "Форма" to "Регистрация",
            "Настройки" to "Настройки",
            "Главная" to "Добро пожаловать"
        )
        
        screens.forEach { (navItem, expectedText) ->
            composeTestRule
                .onNodeWithText(navItem)
                .performClick()
            
            composeTestRule.waitForIdle()
            
            composeTestRule
                .onNode(hasText(expectedText, substring = true))
                .assertIsDisplayed()
        }
    }
}