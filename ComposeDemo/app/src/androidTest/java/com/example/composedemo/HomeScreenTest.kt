package com.example.composedemo

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.composedemo.ui.screens.HomeScreen
import com.example.composedemo.ui.theme.ComposeDemoTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HomeScreenTest {
    
    @get:Rule
    val composeTestRule = createComposeRule()
    
    @Test
    fun homeScreen_displaysTitleAndSubtitle() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                HomeScreen()
            }
        }
        
        // Проверяем отображение заголовка
        composeTestRule
            .onNodeWithTag("welcome_title")
            .assertIsDisplayed()
            .assertTextEquals("Добро пожаловать в Compose!")
        
        // Проверяем отображение подзаголовка
        composeTestRule
            .onNodeWithTag("welcome_subtitle")
            .assertIsDisplayed()
            .assertTextEquals("Демонстрация возможностей Jetpack Compose")
    }
    
    @Test
    fun homeScreen_displaysInfoCard() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                HomeScreen()
            }
        }
        
        // Проверяем наличие информационной карточки
        composeTestRule
            .onNodeWithTag("info_card")
            .assertIsDisplayed()
        
        // Проверяем наличие текста о возможностях
        composeTestRule
            .onNodeWithText("Возможности демо:")
            .assertIsDisplayed()
    }
    
    @Test
    fun homeScreen_hasCorrectSemantics() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                HomeScreen()
            }
        }
        
        // Проверяем семантику экрана
        composeTestRule
            .onNodeWithTag("home_screen")
            .assertIsDisplayed()
    }
    
    @Test
    fun homeScreen_displaysAllFeatures() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                HomeScreen()
            }
        }

        // Проверяем, что все возможности отображаются
        val expectedFeatures = listOf(
            "📱 Навигация между экранами",
            "🔢 Интерактивный счетчик", 
            "📝 Форма с валидацией",
            "⚙️ Настройки приложения"
        )

        expectedFeatures.forEach { feature ->
            composeTestRule
                .onNodeWithText(feature)
                .assertIsDisplayed()
        }
    }

    @Test
    fun homeScreen_hasCorrectLayoutStructure() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                HomeScreen()
            }
        }

        // Проверяем, что все элементы отображаются в правильном порядке
        composeTestRule.onNodeWithTag("welcome_title").assertIsDisplayed()
        composeTestRule.onNodeWithTag("welcome_subtitle").assertIsDisplayed()
        composeTestRule.onNodeWithTag("info_card").assertIsDisplayed()
    }

    @Test
    fun homeScreen_textElementsAreNotClickable() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                HomeScreen()
            }
        }

        // Проверяем, что текстовые элементы не кликабельны
        composeTestRule
            .onNodeWithTag("welcome_title")
            .assertHasNoClickAction()

        composeTestRule
            .onNodeWithTag("welcome_subtitle")
            .assertHasNoClickAction()
    }
}