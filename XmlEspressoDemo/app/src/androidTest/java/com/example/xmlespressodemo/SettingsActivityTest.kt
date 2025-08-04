package com.example.xmlespressodemo

import android.util.Log
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SettingsActivityTest {

    @Before
    fun setup() {
        ActivityScenario.launch(SettingsActivity::class.java)
    }

    @Test
    fun testInitialSettingsState() {
        onView(hasSibling(withText(R.string.dark_theme))).perform(click())
        Thread.sleep(10000)

        // Проверяем начальное состояние настроек

//        onView(withId(R.id.dark_theme_switch))
//            .check(matches(isNotChecked()))

//        onView(withId(R.id.notifications_switch))
//            .check(matches(isChecked()))

//        onView(withId(R.id.settings_status))
//            .check(matches(withText("Настройки готовы к изменению")))
    }
//
//    @Test
//    fun testDarkThemeSwitchUpdatesStatus() {
//        // Включаем темную тему
//        onView(withId(R.id.dark_theme_switch))
//            .perform(click())
//
//        // Проверяем, что статус обновился
//        onView(withId(R.id.settings_status))
//            .check(matches(withText("Темная тема: включена")))
//
//        // Выключаем темную тему
//        onView(withId(R.id.dark_theme_switch))
//            .perform(click())
//
//        // Проверяем обновление статуса
//        onView(withId(R.id.settings_status))
//            .check(matches(withText("Темная тема: выключена")))
//    }
//
//    @Test
//    fun testNotificationsSwitchUpdatesStatus() {
//        // Выключаем уведомления (изначально включены)
//        onView(withId(R.id.notifications_switch))
//            .perform(click())
//
//        // Проверяем обновление статуса
//        onView(withId(R.id.settings_status))
//            .check(matches(withText("Уведомления: выключены")))
//
//        // Включаем уведомления обратно
//        onView(withId(R.id.notifications_switch))
//            .perform(click())
//
//        // Проверяем обновление статуса
//        onView(withId(R.id.settings_status))
//            .check(matches(withText("Уведомления: включены")))
//    }
//
//    @Test
//    fun testSwitchStatesArePersistent() {
//        // Включаем темную тему
//        onView(withId(R.id.dark_theme_switch))
//            .perform(click())
//
//        // Проверяем состояние
//        onView(withId(R.id.dark_theme_switch))
//            .check(matches(isChecked()))
//
//        // Выключаем уведомления
//        onView(withId(R.id.notifications_switch))
//            .perform(click())
//
//        // Проверяем состояние
//        onView(withId(R.id.notifications_switch))
//            .check(matches(isNotChecked()))
//    }
}