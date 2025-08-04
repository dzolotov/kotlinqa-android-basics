package com.example.composedemo

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AdvancedComposeTest {
    
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()
    
    @Test
    fun test_complexNavigationFlow() {
        // Ждем загрузки приложения
        Thread.sleep(1000)
        
        // Начинаем с главного экрана
        composeTestRule
            .onNodeWithText("Добро пожаловать в Compose!")
            .assertExists()
        
        // Переходим к счетчику
        composeTestRule
            .onAllNodes(hasText("Счетчик"))
            .onFirst()
            .performClick()
        
        // Увеличиваем счетчик несколько раз
        repeat(5) {
            composeTestRule
                .onNodeWithText("+1")
                .performClick()
            
            composeTestRule.waitForIdle()
        }
        
        // Проверяем значение
        composeTestRule
            .onNodeWithText("Счетчик: 5", substring = true)
            .assertExists()
        
        // Переходим к форме
        composeTestRule
            .onAllNodes(hasText("Форма"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Заполняем форму
        composeTestRule
            .onNode(hasText("Имя") and hasClickAction())
            .performClick()
            .performTextInput("Тестовый Пользователь")
        
        composeTestRule
            .onNode(hasText("Email") and hasClickAction())
            .performClick()
            .performTextInput("test@example.com")
        
        composeTestRule
            .onNode(hasText("Пароль") and hasClickAction())
            .performClick()
            .performTextInput("securepass123")
        
        // Отправляем форму
        composeTestRule
            .onNodeWithText("Отправить")
            .performClick()
        
        Thread.sleep(500)
        
        // Проверяем сообщение об успехе
        composeTestRule
            .onNodeWithText("Форма отправлена успешно!", substring = true)
            .assertExists()
        
        // Возвращаемся на главный экран
        composeTestRule
            .onAllNodes(hasText("Главная"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Проверяем, что мы на главном экране
        composeTestRule
            .onNodeWithText("Добро пожаловать в Compose!")
            .assertExists()
    }
    
    @Test
    fun test_settingsStatePersistence() {
        Thread.sleep(1000)
        
        // Переходим к настройкам
        composeTestRule
            .onAllNodes(hasText("Настройки"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Находим и кликаем на переключатель темной темы
        composeTestRule
            .onAllNodes(hasClickAction())
            .filter(hasAnyAncestor(hasText("Темная тема")))
            .onFirst()
            .performClick()
        
        // Проверяем изменение состояния
        composeTestRule
            .onNodeWithText("• Темная тема: включена")
            .assertExists()
        
        // Переходим на другой экран
        composeTestRule
            .onAllNodes(hasText("Счетчик"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Возвращаемся к настройкам
        composeTestRule
            .onAllNodes(hasText("Настройки"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Проверяем, что состояние сохранилось
        composeTestRule
            .onNodeWithText("• Темная тема: включена")
            .assertExists()
    }
    
    @Test
    fun test_multipleFormSubmissions() {
        Thread.sleep(1000)
        
        // Переходим к форме
        composeTestRule
            .onAllNodes(hasText("Форма"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Первая отправка с ошибками
        composeTestRule
            .onNodeWithText("Отправить")
            .performClick()
        
        // Проверяем ошибки
        composeTestRule
            .onNodeWithText("Имя не может быть пустым")
            .assertExists()
        
        // Заполняем только имя
        composeTestRule
            .onNode(hasText("Имя") and hasClickAction())
            .performClick()
            .performTextInput("Тест")
        
        composeTestRule
            .onNodeWithText("Отправить")
            .performClick()
        
        // Проверяем, что ошибка имени исчезла, но остальные есть
        composeTestRule
            .onNodeWithText("Имя не может быть пустым")
            .assertDoesNotExist()
        
        composeTestRule
            .onNodeWithText("Email не может быть пустым")
            .assertExists()
        
        // Заполняем остальные поля
        composeTestRule
            .onNode(hasText("Email") and hasClickAction())
            .performClick()
            .performTextInput("valid@email.com")
        
        composeTestRule
            .onNode(hasText("Пароль") and hasClickAction())
            .performClick()
            .performTextInput("password123")
        
        // Финальная отправка
        composeTestRule
            .onNodeWithText("Отправить")
            .performClick()
        
        // Проверяем успех
        composeTestRule
            .onNodeWithText("Форма отправлена успешно!")
            .assertExists()
    }
    
    @Test
    fun test_counterMilestoneInteraction() {
        Thread.sleep(1000)
        
        // Переходим к счетчику
        composeTestRule
            .onAllNodes(hasText("Счетчик"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Увеличиваем счетчик до 10
        repeat(10) {
            composeTestRule
                .onNodeWithText("+1")
                .performClick()
            
            // Небольшая задержка между кликами
            Thread.sleep(50)
        }
        
        // Проверяем появление milestone карточки
        composeTestRule
            .onNodeWithText("Поздравляем!", substring = true)
            .assertExists()
        
        // Сбрасываем счетчик
        composeTestRule
            .onNodeWithText("Сброс")
            .performClick()
        
        // Проверяем, что счетчик сброшен
        composeTestRule
            .onNodeWithText("Счетчик: 0", substring = true)
            .assertExists()
        
        // Проверяем, что milestone карточка исчезла
        composeTestRule
            .onNodeWithText("Поздравляем!", substring = true)
            .assertDoesNotExist()
    }
    
    @Test
    fun test_rapidUserInteractions() {
        Thread.sleep(1000)
        
        // Быстрое переключение между экранами
        val screens = listOf("Счетчик", "Форма", "Настройки", "Главная")
        
        repeat(3) {
            screens.forEach { screen ->
                composeTestRule
                    .onAllNodes(hasText(screen))
                    .onFirst()
                    .performClick()
                
                Thread.sleep(200)
            }
        }
        
        // Проверяем, что приложение все еще отзывчиво
        composeTestRule
            .onNodeWithText("Добро пожаловать в Compose!")
            .assertExists()
    }
    
    @Test
    fun test_accessibilityFeatures() {
        Thread.sleep(1000)
        
        // Проверяем доступность навигации
        val navigationItems = listOf("Главная", "Счетчик", "Форма", "Настройки")
        
        navigationItems.forEach { item ->
            composeTestRule
                .onAllNodes(hasText(item))
                .onFirst()
                .assertHasClickAction()
                .assertIsEnabled()
        }
        
        // Переходим к форме и проверяем доступность элементов
        composeTestRule
            .onAllNodes(hasText("Форма"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Проверяем, что поля ввода доступны
        composeTestRule
            .onNode(hasText("Имя") and hasClickAction())
            .assertIsEnabled()
        
        composeTestRule
            .onNode(hasText("Email") and hasClickAction())
            .assertIsEnabled()
        
        composeTestRule
            .onNodeWithText("Отправить")
            .assertHasClickAction()
            .assertIsEnabled()
    }
    
    @Test
    fun test_scrollableContent() {
        Thread.sleep(1000)
        
        // Переходим к настройкам
        composeTestRule
            .onAllNodes(hasText("Настройки"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Проверяем прокрутку (если контент прокручиваемый)
        composeTestRule
            .onNode(hasScrollAction())
            .performScrollToIndex(0)
        
        // Взаимодействуем с элементами после прокрутки
        composeTestRule
            .onNode(hasText("Темная тема"))
            .assertIsDisplayed()
    }
}