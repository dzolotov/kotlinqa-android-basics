package com.example.composedemo

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {
    
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()
    
    @Test
    fun app_displaysHomeScreen() {
        // Проверяем, что главный экран загружается
        composeTestRule
            .onNodeWithText("Добро пожаловать в Compose!")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithText("Демонстрация возможностей Jetpack Compose")
            .assertIsDisplayed()
    }
    
    @Test
    fun app_navigatesToCounterScreen() {
        // Нажимаем на навигационную кнопку счетчика
        composeTestRule
            .onNodeWithText("Счетчик")
            .performClick()
        
        // Проверяем, что мы на экране счетчика
        composeTestRule
            .onNodeWithText("Счетчик: 0")
            .assertIsDisplayed()
        
        // Проверяем кнопки
        composeTestRule
            .onNodeWithText("+1")
            .assertIsDisplayed()
            .assertHasClickAction()
    }
    
    @Test
    fun app_navigatesToFormScreen() {
        // Нажимаем на навигационную кнопку формы
        composeTestRule
            .onNodeWithText("Форма")
            .performClick()
        
        // Проверяем, что мы на экране формы
        composeTestRule
            .onNodeWithText("Регистрация")
            .assertIsDisplayed()
        
        // Проверяем наличие полей
        composeTestRule
            .onNodeWithText("Имя")
            .assertIsDisplayed()
    }
    
    @Test
    fun app_navigatesToSettingsScreen() {
        // Нажимаем на навигационную кнопку настроек
        composeTestRule
            .onNodeWithText("Настройки")
            .performClick()
        
        // Проверяем, что мы на экране настроек
        composeTestRule
            .onNodeWithText("Настройки")
            .assertIsDisplayed()
        
        // Проверяем наличие переключателей
        composeTestRule
            .onNodeWithText("Темная тема")
            .assertIsDisplayed()
    }
    
    @Test
    fun app_counterFunctionality() {
        // Переходим к счетчику
        composeTestRule
            .onNodeWithText("Счетчик")
            .performClick()
        
        // Проверяем начальное значение
        composeTestRule
            .onNodeWithText("Счетчик: 0")
            .assertIsDisplayed()
        
        // Увеличиваем счетчик
        composeTestRule
            .onNodeWithText("+1")
            .performClick()
        
        // Проверяем новое значение
        composeTestRule
            .onNodeWithText("Счетчик: 1")
            .assertIsDisplayed()
        
        // Уменьшаем счетчик
        composeTestRule
            .onNodeWithText("-1")
            .performClick()
        
        // Проверяем, что вернулись к 0
        composeTestRule
            .onNodeWithText("Счетчик: 0")
            .assertIsDisplayed()
    }
    
    @Test
    fun app_formValidation() {
        // Переходим к форме
        composeTestRule
            .onNodeWithText("Форма")
            .performClick()
        
        // Пытаемся отправить пустую форму
        composeTestRule
            .onNodeWithText("Отправить")
            .performClick()
        
        // Проверяем ошибки валидации
        composeTestRule
            .onNodeWithText("Имя не может быть пустым")
            .assertIsDisplayed()
    }
    
    @Test
    fun app_settingsToggle() {
        // Переходим к настройкам
        composeTestRule
            .onNodeWithText("Настройки")
            .performClick()
        
        // Находим переключатель темной темы
        composeTestRule
            .onNode(
                hasText("Темная тема") and 
                hasAnyDescendant(hasTestTag("dark_theme_switch"))
            )
            .assertIsDisplayed()
        
        // Проверяем начальное состояние
        composeTestRule
            .onNodeWithText("• Темная тема: выключена")
            .assertIsDisplayed()
    }
    
    @Test
    fun app_navigationBetweenScreens() {
        // Домашний экран -> Счетчик
        composeTestRule
            .onNodeWithText("Счетчик")
            .performClick()
        
        composeTestRule
            .onNodeWithText("Счетчик: 0")
            .assertIsDisplayed()
        
        // Счетчик -> Форма
        composeTestRule
            .onNodeWithText("Форма")
            .performClick()
        
        composeTestRule
            .onNodeWithText("Регистрация")
            .assertIsDisplayed()
        
        // Форма -> Настройки
        composeTestRule
            .onNodeWithText("Настройки")
            .performClick()
        
        composeTestRule
            .onNodeWithText("Темная тема")
            .assertIsDisplayed()
        
        // Настройки -> Главная
        composeTestRule
            .onNodeWithText("Главная")
            .performClick()
        
        composeTestRule
            .onNodeWithText("Добро пожаловать в Compose!")
            .assertIsDisplayed()
    }
}