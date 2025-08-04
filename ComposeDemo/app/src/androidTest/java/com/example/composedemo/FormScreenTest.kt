package com.example.composedemo

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.composedemo.ui.screens.FormScreen
import com.example.composedemo.ui.theme.ComposeDemoTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FormScreenTest {
    
    @get:Rule
    val composeTestRule = createComposeRule()
    
    @Test
    fun formScreen_initialState() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                FormScreen()
            }
        }
        
        // Проверяем заголовок
        composeTestRule
            .onNodeWithTag("form_title")
            .assertTextEquals("Регистрация")
        
        // Проверяем наличие полей ввода
        composeTestRule
            .onNodeWithTag("name_input")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithTag("email_input")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithTag("password_input")
            .assertIsDisplayed()
        
        // Проверяем кнопку отправки
        composeTestRule
            .onNodeWithTag("submit_button")
            .assertIsDisplayed()
            .assertHasClickAction()
    }
    
    @Test
    fun formScreen_emptyFieldsShowErrors() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                FormScreen()
            }
        }
        
        // Нажимаем кнопку отправки без заполнения полей
        composeTestRule
            .onNodeWithTag("submit_button")
            .performClick()
        
        // Проверяем ошибки валидации
        composeTestRule
            .onNodeWithText("Имя не может быть пустым")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithText("Email не может быть пустым")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithText("Пароль не может быть пустым")
            .assertIsDisplayed()
    }
    
    @Test
    fun formScreen_invalidEmailShowsError() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                FormScreen()
            }
        }
        
        // Заполняем форму с неверным email
        composeTestRule
            .onNodeWithTag("name_input")
            .performTextInput("Тест Пользователь")
        
        composeTestRule
            .onNodeWithTag("email_input")
            .performTextInput("invalid-email")
        
        composeTestRule
            .onNodeWithTag("password_input")
            .performTextInput("password123")
        
        // Отправляем форму
        composeTestRule
            .onNodeWithTag("submit_button")
            .performClick()
        
        // Проверяем ошибку email
        composeTestRule
            .onNodeWithText("Неверный формат email")
            .assertIsDisplayed()
    }
    
    @Test
    fun formScreen_shortPasswordShowsError() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                FormScreen()
            }
        }
        
        // Заполняем форму с коротким паролем
        composeTestRule
            .onNodeWithTag("name_input")
            .performTextInput("Тест Пользователь")
        
        composeTestRule
            .onNodeWithTag("email_input")
            .performTextInput("test@example.com")
        
        composeTestRule
            .onNodeWithTag("password_input")
            .performTextInput("123")
        
        // Отправляем форму
        composeTestRule
            .onNodeWithTag("submit_button")
            .performClick()
        
        // Проверяем ошибку пароля
        composeTestRule
            .onNodeWithText("Пароль должен содержать минимум 6 символов")
            .assertIsDisplayed()
    }
    
    @Test
    fun formScreen_validFormShowsSuccess() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                FormScreen()
            }
        }
        
        // Заполняем форму корректными данными
        composeTestRule
            .onNodeWithTag("name_input")
            .performTextInput("Тест Пользователь")
        
        composeTestRule
            .onNodeWithTag("email_input")
            .performTextInput("test@example.com")
        
        composeTestRule
            .onNodeWithTag("password_input")
            .performTextInput("password123")
        
        // Отправляем форму
        composeTestRule
            .onNodeWithTag("submit_button")
            .performClick()
        
        // Проверяем сообщение об успехе
        composeTestRule
            .onNodeWithTag("success_message")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithText("Форма отправлена успешно!")
            .assertIsDisplayed()
    }
    
    @Test
    fun formScreen_errorsClearOnInput() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                FormScreen()
            }
        }
        
        // Сначала создаем ошибку
        composeTestRule
            .onNodeWithTag("submit_button")
            .performClick()
        
        // Проверяем, что ошибка появилась
        composeTestRule
            .onNodeWithText("Имя не может быть пустым")
            .assertIsDisplayed()
        
        // Вводим текст в поле имени
        composeTestRule
            .onNodeWithTag("name_input")
            .performTextInput("Тест")
        
        // Проверяем, что ошибка исчезла
        composeTestRule
            .onNodeWithText("Имя не может быть пустым")
            .assertDoesNotExist()
    }
    
    @Test
    fun formScreen_complexValidationScenarios() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                FormScreen()
            }
        }
        
        // Сценарий 1: Только имя заполнено
        composeTestRule.onNodeWithTag("name_input").performTextInput("Тест")
        composeTestRule.onNodeWithTag("submit_button").performClick()
        
        composeTestRule.onNodeWithText("Email не может быть пустым").assertIsDisplayed()
        composeTestRule.onNodeWithText("Пароль не может быть пустым").assertIsDisplayed()
        composeTestRule.onNodeWithText("Имя не может быть пустым").assertDoesNotExist()
        
        // Сценарий 2: Добавляем email, но он невалидный
        composeTestRule.onNodeWithTag("email_input").performTextInput("test")
        composeTestRule.onNodeWithTag("submit_button").performClick()
        
        composeTestRule.onNodeWithText("Неверный формат email").assertIsDisplayed()
        composeTestRule.onNodeWithText("Email не может быть пустым").assertDoesNotExist()
        
        // Сценарий 3: Исправляем email, добавляем короткий пароль
        composeTestRule.onNodeWithTag("email_input").performTextClearance()
        composeTestRule.onNodeWithTag("email_input").performTextInput("test@example.com")
        composeTestRule.onNodeWithTag("password_input").performTextInput("12")
        composeTestRule.onNodeWithTag("submit_button").performClick()
        
        composeTestRule.onNodeWithText("Пароль должен содержать минимум 6 символов").assertIsDisplayed()
        composeTestRule.onNodeWithText("Неверный формат email").assertDoesNotExist()
    }
    
    @Test
    fun formScreen_multipleErrorsAndClearance() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                FormScreen()
            }
        }
        
        // Создаем все возможные ошибки
        composeTestRule.onNodeWithTag("email_input").performTextInput("invalid")
        composeTestRule.onNodeWithTag("password_input").performTextInput("123")
        composeTestRule.onNodeWithTag("submit_button").performClick()
        
        // Проверяем, что все ошибки отображаются
        composeTestRule.onNodeWithText("Имя не может быть пустым").assertIsDisplayed()
        composeTestRule.onNodeWithText("Неверный формат email").assertIsDisplayed()
        composeTestRule.onNodeWithText("Пароль должен содержать минимум 6 символов").assertIsDisplayed()
        
        // Исправляем все поля поочередно
        composeTestRule.onNodeWithTag("name_input").performTextInput("Тест")
        composeTestRule.onNodeWithText("Имя не может быть пустым").assertDoesNotExist()
        
        composeTestRule.onNodeWithTag("email_input").performTextClearance()
        composeTestRule.onNodeWithTag("email_input").performTextInput("test@example.com")
        composeTestRule.onNodeWithText("Неверный формат email").assertDoesNotExist()
        
        composeTestRule.onNodeWithTag("password_input").performTextClearance()
        composeTestRule.onNodeWithTag("password_input").performTextInput("password123")
        composeTestRule.onNodeWithText("Пароль должен содержать минимум 6 символов").assertDoesNotExist()
    }
    
    @Test
    fun formScreen_inputFieldsAcceptText() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                FormScreen()
            }
        }
        
        val testName = "Иван Иванов"
        val testEmail = "ivan@example.com"
        val testPassword = "secure123"
        
        // Вводим данные
        composeTestRule.onNodeWithTag("name_input").performTextInput(testName)
        composeTestRule.onNodeWithTag("email_input").performTextInput(testEmail)
        composeTestRule.onNodeWithTag("password_input").performTextInput(testPassword)
        
        // Проверяем, что данные корректно введены
        composeTestRule.onNodeWithTag("name_input").assertTextContains(testName)
        composeTestRule.onNodeWithTag("email_input").assertTextContains(testEmail)
        // Пароль скрыт, поэтому его содержимое проверить нельзя напрямую
    }
    
    @Test
    fun formScreen_edgeEmailCases() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                FormScreen()
            }
        }
        
        // Заполняем обязательные поля
        composeTestRule.onNodeWithTag("name_input").performTextInput("Тест")
        composeTestRule.onNodeWithTag("password_input").performTextInput("password123")
        
        // Тест различных email форматов
        val invalidEmails = listOf("test", "test@", "@example.com", "test..test@example.com")
        val validEmails = listOf("test@example.com", "user.name@domain.co.uk", "123@456.org")
        
        invalidEmails.forEach { email ->
            composeTestRule.onNodeWithTag("email_input").performTextClearance()
            composeTestRule.onNodeWithTag("email_input").performTextInput(email)
            composeTestRule.onNodeWithTag("submit_button").performClick()
            composeTestRule.onNodeWithText("Неверный формат email").assertIsDisplayed()
        }
        
        validEmails.forEach { email ->
            composeTestRule.onNodeWithTag("email_input").performTextClearance()
            composeTestRule.onNodeWithTag("email_input").performTextInput(email)
            composeTestRule.onNodeWithTag("submit_button").performClick()
            composeTestRule.onNodeWithText("Неверный формат email").assertDoesNotExist()
            composeTestRule.onNodeWithTag("success_message").assertIsDisplayed()
        }
    }
}