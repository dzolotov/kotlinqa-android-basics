package com.example.xmlespressodemo

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ProfileActivityTest {
    
    @Before
    fun setup() {
        ActivityScenario.launch(ProfileActivity::class.java)
    }
    
    @Test
    fun testProfileFieldsArePreloaded() {
        // Проверяем, что поля предзаполнены демо-данными
        onView(withId(R.id.name_input))
            .check(matches(withText("Демо Пользователь")))
        
        onView(withId(R.id.email_display))
            .check(matches(withText("demo@example.com")))
    }
    
    @Test
    fun testSaveProfileShowsConfirmation() {
        // Изменяем данные профиля
        onView(withId(R.id.name_input))
            .perform(clearText(), replaceText("Новое Имя"))
        
        onView(withId(R.id.email_display))
            .perform(clearText(), typeText("new@example.com"), closeSoftKeyboard())
        
        // Сохраняем профиль
        onView(withId(R.id.save_button))
            .perform(click())
        
        // Проверяем подтверждение сохранения
        onView(withId(R.id.save_confirmation))
            .check(matches(isDisplayed()))
            .check(matches(withText("Профиль сохранен!")))
    }
    
    @Test
    fun testEditProfileFields() {
        // Проверяем возможность редактирования полей
        val newName = "Тестовый Пользователь"
        val newEmail = "test@newdomain.com"
        
        onView(withId(R.id.name_input))
            .perform(clearText(), replaceText(newName))
        
        onView(withId(R.id.email_display))
            .perform(clearText(), typeText(newEmail))
        
        // Проверяем, что текст изменился
        onView(withId(R.id.name_input))
            .check(matches(withText(newName)))
        
        onView(withId(R.id.email_display))
            .check(matches(withText(newEmail)))
    }
}