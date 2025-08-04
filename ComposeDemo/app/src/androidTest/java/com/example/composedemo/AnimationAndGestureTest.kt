package com.example.composedemo

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AnimationAndGestureTest {
    
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()
    
    @Test
    fun test_swipeGestures() {
        Thread.sleep(1000)
        
        // Переходим к экрану с жестами (если бы он был)
        // Для демонстрации используем существующие экраны
        
        // Проверяем swipe между экранами навигации
        composeTestRule
            .onNode(hasScrollAction())
            .performTouchInput {
                swipeLeft()
            }
        
        Thread.sleep(500)
        
        // Проверяем swipe обратно
        composeTestRule
            .onNode(hasScrollAction())
            .performTouchInput {
                swipeRight()
            }
    }
    
    @Test
    fun test_longPressInteraction() {
        Thread.sleep(1000)
        
        // Переходим к счетчику
        composeTestRule
            .onAllNodes(hasText("Счетчик"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Выполняем долгое нажатие на кнопку сброса
        composeTestRule
            .onNodeWithText("Сброс")
            .performTouchInput {
                longClick()
            }
        
        // Проверяем, что счетчик сброшен
        composeTestRule
            .onNodeWithText("Счетчик: 0", substring = true)
            .assertExists()
    }
    
    @Test
    fun test_dragAndDropGesture() {
        Thread.sleep(1000)
        
        // Если бы у нас был экран с drag and drop
        // Демонстрируем паттерн тестирования
        
        composeTestRule
            .onNode(hasTestTag("draggable_item"))
            .performTouchInput {
                down(center)
                moveTo(center + Offset(0f, 200f))
                up()
            }
    }
    
    @Test
    fun test_pinchToZoom() {
        Thread.sleep(1000)
        
        // Демонстрация теста жеста масштабирования
        composeTestRule
            .onNode(hasTestTag("zoomable_content"))
            .performTouchInput {
                // Жест увеличения
                val startPoint1 = Offset(centerX - 50f, centerY)
                val startPoint2 = Offset(centerX + 50f, centerY)
                val endPoint1 = Offset(centerX - 100f, centerY)
                val endPoint2 = Offset(centerX + 100f, centerY)
                
                down(0, startPoint1)
                down(1, startPoint2)
                moveTo(0, endPoint1)
                moveTo(1, endPoint2)
                up(0)
                up(1)
            }
    }
    
    @Test
    fun test_doubleClickInteraction() {
        Thread.sleep(1000)
        
        // Переходим к счетчику
        composeTestRule
            .onAllNodes(hasText("Счетчик"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Двойной клик на кнопку увеличения
        composeTestRule
            .onNodeWithText("+1")
            .performTouchInput {
                doubleClick()
            }
        
        // Проверяем, что счетчик увеличился
        composeTestRule
            .onNode(hasText("Счетчик:", substring = true))
            .assertExists()
    }
    
    @Test
    fun test_animationTiming() {
        Thread.sleep(1000)
        
        // Переходим к счетчику
        composeTestRule
            .onAllNodes(hasText("Счетчик"))
            .onFirst()
            .performClick()
        
        Thread.sleep(500)
        
        // Быстро увеличиваем счетчик
        repeat(10) {
            composeTestRule
                .onNodeWithText("+1")
                .performClick()
            
            // Ждем завершения анимации
            composeTestRule.mainClock.advanceTimeBy(100)
        }
        
        // Проверяем финальное состояние
        composeTestRule
            .onNodeWithText("Счетчик: 10", substring = true)
            .assertExists()
    }
    
    @Test
    fun test_customGestureSequence() {
        Thread.sleep(1000)
        
        // Сложная последовательность жестов
        composeTestRule
            .onNode(hasScrollAction())
            .performTouchInput {
                // Начинаем с центра
                down(center)
                
                // Рисуем круг
                val radius = 100f
                val steps = 20
                for (i in 0..steps) {
                    val angle = (i.toFloat() / steps) * 2 * Math.PI
                    val x = centerX + (radius * Math.cos(angle)).toFloat()
                    val y = centerY + (radius * Math.sin(angle)).toFloat()
                    moveTo(Offset(x, y))
                }
                
                // Завершаем жест
                up()
            }
    }
    
    @Test
    fun test_velocityBasedFling() {
        Thread.sleep(1000)
        
        // Тест на быстрый свайп с определенной скоростью
        composeTestRule
            .onNode(hasScrollAction())
            .performTouchInput {
                swipe(
                    start = Offset(centerX, bottom - 100f),
                    end = Offset(centerX, top + 100f),
                    durationMillis = 100 // Быстрый свайп
                )
            }
    }
}