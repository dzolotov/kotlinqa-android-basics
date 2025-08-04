package com.example.composedemo

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.composedemo.ui.screens.SettingsScreen
import com.example.composedemo.ui.theme.ComposeDemoTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SettingsScreenTest {
    
    @get:Rule
    val composeTestRule = createComposeRule()
    
    @Test
    fun settingsScreen_initialState() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                SettingsScreen()
            }
        }
        
        // Проверяем заголовок
        composeTestRule
            .onNodeWithTag("settings_title")
            .assertTextEquals("Настройки")
        
        // Проверяем начальное состояние переключателей
        composeTestRule
            .onNodeWithTag("dark_theme_switch")
            .assertIsOff()
        
        composeTestRule
            .onNodeWithTag("notifications_switch")
            .assertIsOn()
        
        composeTestRule
            .onNodeWithTag("auto_backup_switch")
            .assertIsOn()
    }
    
    @Test
    fun settingsScreen_darkThemeSwitchWorks() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                SettingsScreen()
            }
        }
        
        // Проверяем начальное состояние
        composeTestRule
            .onNodeWithTag("dark_theme_status")
            .assertTextEquals("• Темная тема: выключена")
        
        // Включаем темную тему
        composeTestRule
            .onNodeWithTag("dark_theme_switch")
            .performClick()
        
        // Проверяем обновление статуса
        composeTestRule
            .onNodeWithTag("dark_theme_status")
            .assertTextEquals("• Темная тема: включена")
        
        // Проверяем состояние переключателя
        composeTestRule
            .onNodeWithTag("dark_theme_switch")
            .assertIsOn()
    }
    
    @Test
    fun settingsScreen_notificationsSwitchWorks() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                SettingsScreen()
            }
        }
        
        // Проверяем начальное состояние
        composeTestRule
            .onNodeWithTag("notifications_status")
            .assertTextEquals("• Уведомления: включены")
        
        // Выключаем уведомления
        composeTestRule
            .onNodeWithTag("notifications_switch")
            .performClick()
        
        // Проверяем обновление статуса
        composeTestRule
            .onNodeWithTag("notifications_status")
            .assertTextEquals("• Уведомления: выключены")
        
        // Проверяем состояние переключателя
        composeTestRule
            .onNodeWithTag("notifications_switch")
            .assertIsOff()
    }
    
    @Test
    fun settingsScreen_autoBackupSwitchWorks() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                SettingsScreen()
            }
        }
        
        // Проверяем начальное состояние
        composeTestRule
            .onNodeWithTag("auto_backup_status")
            .assertTextEquals("• Автосохранение: включено")
        
        // Выключаем автосохранение
        composeTestRule
            .onNodeWithTag("auto_backup_switch")
            .performClick()
        
        // Проверяем обновление статуса
        composeTestRule
            .onNodeWithTag("auto_backup_status")
            .assertTextEquals("• Автосохранение: выключено")
        
        // Проверяем состояние переключателя
        composeTestRule
            .onNodeWithTag("auto_backup_switch")
            .assertIsOff()
    }
    
    @Test
    fun settingsScreen_infoCardDisplaysCurrentSettings() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                SettingsScreen()
            }
        }
        
        // Проверяем наличие информационной карточки
        composeTestRule
            .onNodeWithTag("settings_info_card")
            .assertIsDisplayed()
        
        // Проверяем заголовок карточки
        composeTestRule
            .onNodeWithText("Текущие настройки:")
            .assertIsDisplayed()
        
        // Проверяем отображение всех статусов
        composeTestRule
            .onNodeWithTag("dark_theme_status")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithTag("notifications_status")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithTag("auto_backup_status")
            .assertIsDisplayed()
    }
    
    @Test
    fun settingsScreen_multipleSwitchesWork() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                SettingsScreen()
            }
        }
        
        // Включаем темную тему и выключаем уведомления
        composeTestRule
            .onNodeWithTag("dark_theme_switch")
            .performClick()
        
        composeTestRule
            .onNodeWithTag("notifications_switch")
            .performClick()
        
        // Проверяем оба статуса одновременно
        composeTestRule
            .onNodeWithTag("dark_theme_status")
            .assertTextEquals("• Темная тема: включена")
        
        composeTestRule
            .onNodeWithTag("notifications_status")
            .assertTextEquals("• Уведомления: выключены")
        
        // Проверяем, что автосохранение не изменилось
        composeTestRule
            .onNodeWithTag("auto_backup_status")
            .assertTextEquals("• Автосохранение: включено")
    }
    
    @Test
    fun settingsScreen_rapidSwitchToggling() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                SettingsScreen()
            }
        }
        
        // Быстрое переключение темной темы
        repeat(5) {
            composeTestRule.onNodeWithTag("dark_theme_switch").performClick()
            composeTestRule.onNodeWithTag("dark_theme_switch").performClick()
        }
        
        // В итоге должна быть выключена (начальное состояние)
        composeTestRule
            .onNodeWithTag("dark_theme_status")
            .assertTextEquals("• Темная тема: выключена")
    }
    
    @Test
    fun settingsScreen_multipleSwitchInteractions() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                SettingsScreen()
            }
        }
        
        // Включаем темную тему
        composeTestRule.onNodeWithTag("dark_theme_switch").performClick()
        composeTestRule.onNodeWithTag("dark_theme_status")
            .assertTextEquals("• Темная тема: включена")
        
        // Выключаем уведомления
        composeTestRule.onNodeWithTag("notifications_switch").performClick()
        composeTestRule.onNodeWithTag("notifications_status")
            .assertTextEquals("• Уведомления: выключены")
        
        // Выключаем автосохранение
        composeTestRule.onNodeWithTag("auto_backup_switch").performClick()
        composeTestRule.onNodeWithTag("auto_backup_status")
            .assertTextEquals("• Автосохранение: выключено")
        
        // Проверяем, что состояние темной темы не изменилось
        composeTestRule.onNodeWithTag("dark_theme_status")
            .assertTextEquals("• Темная тема: включена")
    }
    
    @Test
    fun settingsScreen_switchAccessibility() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                SettingsScreen()
            }
        }
        
        // Проверяем, что все переключатели имеют правильную семантику
        val switches = listOf("dark_theme_switch", "notifications_switch", "auto_backup_switch")
        
        switches.forEach { switchTag ->
            composeTestRule
                .onNodeWithTag(switchTag)
                .assertHasClickAction()
                .assertIsEnabled()
                .assertIsToggleable()
        }
    }
    
    @Test
    fun settingsScreen_stateConsistency() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                SettingsScreen()
            }
        }
        
        // Проверяем согласованность между переключателями и статусами
        
        // Начальное состояние
        composeTestRule.onNodeWithTag("dark_theme_switch").assertIsOff()
        composeTestRule.onNodeWithTag("dark_theme_status").assertTextContains("выключена")
        
        composeTestRule.onNodeWithTag("notifications_switch").assertIsOn()
        composeTestRule.onNodeWithTag("notifications_status").assertTextContains("включены")
        
        composeTestRule.onNodeWithTag("auto_backup_switch").assertIsOn()
        composeTestRule.onNodeWithTag("auto_backup_status").assertTextContains("включено")
        
        // Изменяем состояния и проверяем согласованность
        composeTestRule.onNodeWithTag("dark_theme_switch").performClick()
        composeTestRule.onNodeWithTag("dark_theme_switch").assertIsOn()
        composeTestRule.onNodeWithTag("dark_theme_status").assertTextContains("включена")
        
        composeTestRule.onNodeWithTag("notifications_switch").performClick()
        composeTestRule.onNodeWithTag("notifications_switch").assertIsOff()
        composeTestRule.onNodeWithTag("notifications_status").assertTextContains("выключены")
    }
    
    @Test
    fun settingsScreen_layoutStructure() {
        composeTestRule.setContent {
            ComposeDemoTheme {
                SettingsScreen()
            }
        }
        
        // Проверяем структуру экрана
        composeTestRule.onNodeWithTag("settings_screen").assertIsDisplayed()
        composeTestRule.onNodeWithTag("settings_title").assertIsDisplayed()
        composeTestRule.onNodeWithTag("settings_info_card").assertIsDisplayed()
        
        // Проверяем, что все элементы управления доступны
        composeTestRule.onNodeWithTag("dark_theme_switch").assertIsDisplayed()
        composeTestRule.onNodeWithTag("notifications_switch").assertIsDisplayed()
        composeTestRule.onNodeWithTag("auto_backup_switch").assertIsDisplayed()
    }
}