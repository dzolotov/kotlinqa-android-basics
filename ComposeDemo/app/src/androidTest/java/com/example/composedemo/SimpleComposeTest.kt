package com.example.composedemo

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SimpleComposeTest {
    
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()
    
    @Test
    fun simpleTest_checkMainScreenLoaded() {
        // Wait for the activity to fully load
        Thread.sleep(1000)
        
        // Простой тест - проверяем, что есть какой-то текст
        composeTestRule
            .onNode(hasText("Добро пожаловать в Compose!", substring = true))
            .assertExists()
    }
    
    @Test
    fun simpleTest_navigateToCounter() {
        // Wait for the activity to fully load
        Thread.sleep(1000)
        
        // Находим элемент навигации по тексту и кликаем
        composeTestRule
            .onAllNodes(hasText("Счетчик"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Проверяем, что появился текст счетчика
        composeTestRule
            .onNode(hasText("Счетчик: 0", substring = true))
            .assertExists()
    }
    
    @Test
    fun simpleTest_clickCounterButton() {
        // Wait for the activity to fully load
        Thread.sleep(1000)
        
        // Переходим к счетчику
        composeTestRule
            .onAllNodes(hasText("Счетчик"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Кликаем на кнопку +1
        composeTestRule
            .onNode(hasText("+1"))
            .performClick()
        
        Thread.sleep(500)
        
        // Проверяем результат
        composeTestRule
            .onNode(hasText("Счетчик: 1", substring = true))
            .assertExists()
    }
}