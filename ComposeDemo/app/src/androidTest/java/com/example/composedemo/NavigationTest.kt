package com.example.composedemo

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.composedemo.ui.navigation.ComposeDemoApp
import com.example.composedemo.ui.theme.ComposeDemoTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NavigationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun navigation_initialStateShowsHomeScreen() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                ComposeDemoApp()
            }
        }

        // Проверяем, что начальный экран - это главная страница
        composeTestRule
            .onNodeWithTag("home_screen")
            .assertIsDisplayed()

        // Проверяем, что кнопка "Главная" выбрана
        composeTestRule
            .onNodeWithText("Главная")
            .assertIsSelected()
    }

    @Test
    fun navigation_canNavigateToAllScreens() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                ComposeDemoApp()
            }
        }

        // Навигация к экрану счетчика
        composeTestRule
            .onNodeWithText("Счетчик")
            .performClick()

        composeTestRule
            .onNodeWithTag("counter_screen")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithText("Счетчик")
            .assertIsSelected()

        // Навигация к экрану формы
        composeTestRule
            .onNodeWithText("Форма")
            .performClick()

        composeTestRule
            .onNodeWithTag("form_screen")
            .assertIsDisplayed()
            
        composeTestRule
            .onNodeWithText("Форма")
            .assertIsSelected()

        // Навигация к настройкам
        composeTestRule
            .onNodeWithText("Настройки")
            .performClick()

        composeTestRule
            .onNodeWithTag("settings_screen")
            .assertIsDisplayed()
            
        composeTestRule
            .onNodeWithText("Настройки")
            .assertIsSelected()

        // Возврат на главную
        composeTestRule
            .onNodeWithText("Главная")
            .performClick()

        composeTestRule
            .onNodeWithTag("home_screen")
            .assertIsDisplayed()
    }

    @Test
    fun navigation_stateIsPreservedOnNavigation() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                ComposeDemoApp()
            }
        }

        // Переходим к счетчику и увеличиваем его
        composeTestRule.onNodeWithText("Счетчик").performClick()
        
        repeat(5) {
            composeTestRule.onNodeWithTag("increment_button").performClick()
        }
        
        composeTestRule
            .onNodeWithTag("counter_display")
            .assertTextContains("Счетчик: 5")

        // Переходим к форме и заполняем поле
        composeTestRule.onNodeWithText("Форма").performClick()
        composeTestRule
            .onNodeWithTag("name_input")
            .performTextInput("Тест Пользователь")

        // Возвращаемся к счетчику
        composeTestRule.onNodeWithText("Счетчик").performClick()
        
        // Проверяем, что состояние счетчика сохранилось
        composeTestRule
            .onNodeWithTag("counter_display")
            .assertTextContains("Счетчик: 5")

        // Возвращаемся к форме
        composeTestRule.onNodeWithText("Форма").performClick()
        
        // Проверяем, что состояние формы сохранилось
        composeTestRule
            .onNodeWithTag("name_input")
            .assertTextContains("Тест Пользователь")
    }

    @Test
    fun navigation_topBarIsAlwaysVisible() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                ComposeDemoApp()
            }
        }

        val screens = listOf("Главная", "Счетчик", "Форма", "Настройки")
        
        screens.forEach { screenName ->
            composeTestRule.onNodeWithText(screenName).performClick()
            
            // Проверяем, что TopBar всегда виден
            composeTestRule
                .onNodeWithText("Compose Demo")
                .assertIsDisplayed()
        }
    }

    @Test
    fun navigation_bottomBarIsAlwaysVisible() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                ComposeDemoApp()
            }
        }

        val screens = listOf("Главная", "Счетчик", "Форма", "Настройки")
        
        screens.forEach { screenName ->
            composeTestRule.onNodeWithText(screenName).performClick()
            
            // Проверяем, что все кнопки навигации видны
            screens.forEach { buttonName ->
                composeTestRule
                    .onNodeWithText(buttonName)
                    .assertIsDisplayed()
            }
        }
    }

    @Test
    fun navigation_rapidSwitchingBetweenScreens() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                ComposeDemoApp()
            }
        }

        // Быстрое переключение между экранами
        repeat(3) {
            composeTestRule.onNodeWithText("Счетчик").performClick()
            composeTestRule.onNodeWithTag("counter_screen").assertIsDisplayed()
            
            composeTestRule.onNodeWithText("Форма").performClick()
            composeTestRule.onNodeWithTag("form_screen").assertIsDisplayed()
            
            composeTestRule.onNodeWithText("Настройки").performClick()
            composeTestRule.onNodeWithTag("settings_screen").assertIsDisplayed()
            
            composeTestRule.onNodeWithText("Главная").performClick()
            composeTestRule.onNodeWithTag("home_screen").assertIsDisplayed()
        }
    }

    @Test
    fun navigation_complexUserJourney() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                ComposeDemoApp()
            }
        }

        // Имитируем сложный пользовательский сценарий
        
        // 1. Читаем информацию на главной странице
        composeTestRule.onNodeWithTag("welcome_title").assertIsDisplayed()
        
        // 2. Переходим к счетчику и проводим вычисления
        composeTestRule.onNodeWithText("Счетчик").performClick()
        repeat(7) {
            composeTestRule.onNodeWithTag("increment_button").performClick()
        }
        composeTestRule.onNodeWithTag("decrement_button").performClick()
        composeTestRule.onNodeWithTag("counter_display").assertTextContains("Счетчик: 6")
        
        // 3. Переходим к форме и заполняем её
        composeTestRule.onNodeWithText("Форма").performClick()
        composeTestRule.onNodeWithTag("name_input").performTextInput("Иван Петров")
        composeTestRule.onNodeWithTag("email_input").performTextInput("ivan@example.com")
        composeTestRule.onNodeWithTag("password_input").performTextInput("password123")
        composeTestRule.onNodeWithTag("submit_button").performClick()
        composeTestRule.onNodeWithTag("success_message").assertIsDisplayed()
        
        // 4. Переходим к настройкам
        composeTestRule.onNodeWithText("Настройки").performClick()
        composeTestRule.onNodeWithTag("settings_screen").assertIsDisplayed()
        
        // 5. Возвращаемся к счетчику и проверяем, что состояние сохранилось
        composeTestRule.onNodeWithText("Счетчик").performClick()
        composeTestRule.onNodeWithTag("counter_display").assertTextContains("Счетчик: 6")
        
        // 6. Сбрасываем счетчик
        composeTestRule.onNodeWithTag("reset_button").performClick()
        composeTestRule.onNodeWithTag("counter_display").assertTextContains("Счетчик: 0")
    }

    @Test
    fun navigation_accessibilitySupport() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                ComposeDemoApp()
            }
        }

        // Проверяем, что навигационные элементы имеют правильную семантику
        val screens = listOf("Главная", "Счетчик", "Форма", "Настройки")
        
        screens.forEach { screenName ->
            composeTestRule
                .onNodeWithText(screenName)
                .assertHasClickAction()
                .assertIsEnabled()
        }
        
        // Проверяем, что экраны имеют правильные теги для тестирования
        composeTestRule.onNodeWithText("Главная").performClick()
        composeTestRule.onNodeWithTag("home_screen").assertIsDisplayed()
        
        composeTestRule.onNodeWithText("Счетчик").performClick()
        composeTestRule.onNodeWithTag("counter_screen").assertIsDisplayed()
        
        composeTestRule.onNodeWithText("Форма").performClick()
        composeTestRule.onNodeWithTag("form_screen").assertIsDisplayed()
    }
}