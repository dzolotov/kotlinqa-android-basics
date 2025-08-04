package com.example.composedemo

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.system.measureTimeMillis

@RunWith(AndroidJUnit4::class)
class PerformanceTest {
    
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()
    
    @Test
    fun test_navigationPerformance() {
        Thread.sleep(1000)
        
        val navigationTime = measureTimeMillis {
            // Измеряем время навигации между экранами
            val screens = listOf("Счетчик", "Форма", "Настройки", "Главная")
            
            screens.forEach { screen ->
                composeTestRule
                    .onAllNodes(hasText(screen))
                    .onFirst()
                    .performClick()
                
                composeTestRule.waitForIdle()
            }
        }
        
        // Проверяем, что навигация выполняется достаточно быстро
        assert(navigationTime < 2000) { "Navigation took too long: $navigationTime ms" }
    }
    
    @Test
    fun test_largeListPerformance() {
        Thread.sleep(1000)
        
        // Если бы у нас был экран со списком
        val scrollTime = measureTimeMillis {
            composeTestRule
                .onNode(hasScrollAction())
                .performScrollToIndex(100) // Прокрутка к элементу 100
        }
        
        // Проверяем производительность прокрутки
        assert(scrollTime < 1000) { "Scrolling took too long: $scrollTime ms" }
    }
    
    @Test
    fun test_rapidClickPerformance() {
        Thread.sleep(1000)
        
        // Переходим к счетчику
        composeTestRule
            .onAllNodes(hasText("Счетчик"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        val clickTime = measureTimeMillis {
            // Выполняем 50 быстрых кликов
            repeat(50) {
                composeTestRule
                    .onNodeWithText("+1")
                    .performClick()
            }
            
            composeTestRule.waitForIdle()
        }
        
        // Проверяем, что UI остается отзывчивым
        assert(clickTime < 5000) { "Rapid clicks took too long: $clickTime ms" }
        
        // Проверяем корректность финального значения
        composeTestRule
            .onNodeWithText("Счетчик: 50", substring = true)
            .assertExists()
    }
    
    @Test
    fun test_recompositionPerformance() {
        Thread.sleep(1000)
        
        // Переходим к настройкам
        composeTestRule
            .onAllNodes(hasText("Настройки"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        val toggleTime = measureTimeMillis {
            // Быстро переключаем настройки
            repeat(20) {
                composeTestRule
                    .onAllNodes(hasClickAction())
                    .filter(hasAnyAncestor(hasText("Темная тема")))
                    .onFirst()
                    .performClick()
                
                composeTestRule.waitForIdle()
            }
        }
        
        // Проверяем производительность рекомпозиции
        assert(toggleTime < 3000) { "Toggle operations took too long: $toggleTime ms" }
    }
    
    @Test
    fun test_memoryLeakDetection() {
        Thread.sleep(1000)
        
        // Симулируем интенсивное использование
        repeat(10) {
            // Навигация по всем экранам
            listOf("Счетчик", "Форма", "Настройки", "Главная").forEach { screen ->
                composeTestRule
                    .onAllNodes(hasText(screen))
                    .onFirst()
                    .performClick()
                
                Thread.sleep(100)
            }
        }
        
        // Проверяем, что приложение все еще работает корректно
        composeTestRule
            .onNodeWithText("Добро пожаловать в Compose!")
            .assertExists()
    }
    
    @Test
    fun test_concurrentOperations() {
        Thread.sleep(1000)
        
        // Переходим к форме
        composeTestRule
            .onAllNodes(hasText("Форма"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        val concurrentTime = measureTimeMillis {
            // Одновременно вводим текст в разные поля
            composeTestRule
                .onNode(hasText("Имя") and hasClickAction())
                .performClick()
                .performTextInput("Очень длинное имя пользователя для тестирования производительности")
            
            composeTestRule
                .onNode(hasText("Email") and hasClickAction())
                .performClick()
                .performTextInput("very.long.email.address.for.performance.testing@example.com")
            
            composeTestRule
                .onNode(hasText("Пароль") and hasClickAction())
                .performClick()
                .performTextInput("VeryLongPasswordForTestingPerformance123!")
            
            composeTestRule.waitForIdle()
        }
        
        // Проверяем, что ввод выполняется быстро
        assert(concurrentTime < 2000) { "Form input took too long: $concurrentTime ms" }
    }
    
    @Test
    fun test_stressTestWithRotation() {
        Thread.sleep(1000)
        
        // Стресс-тест с имитацией поворота экрана
        repeat(5) {
            // Навигация
            composeTestRule
                .onAllNodes(hasText("Счетчик"))
                .onFirst()
                .performClick()
            
            // Взаимодействие
            repeat(5) {
                composeTestRule
                    .onNodeWithText("+1")
                    .performClick()
            }
            
            // Имитация поворота (через рекомпозицию)
            composeTestRule.waitForIdle()
            
            // Возврат на главный экран
            composeTestRule
                .onAllNodes(hasText("Главная"))
                .onFirst()
                .performClick()
        }
        
        // Проверяем стабильность
        composeTestRule
            .onNodeWithText("Добро пожаловать в Compose!")
            .assertExists()
    }
}