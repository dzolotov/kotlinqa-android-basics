package com.example.xmlespressodemo

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@LargeTest
class MainActivityTest {
    
    private lateinit var scenario: ActivityScenario<MainActivity>
    
    @Before
    fun setup() {
        // Запускаем MainActivity перед каждым тестом
        scenario = ActivityScenario.launch(MainActivity::class.java)
    }
    
    @After
    fun tearDown() {
        scenario.close()
    }
    
    @Test
    fun testWelcomeMessageIsDisplayed() {
        // Проверяем, что приветственное сообщение отображается
        onView(withId(R.id.welcome_text))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.welcome_message)))
    }
    
    @Test
    fun testEmptyEmailShowsError() {
        // Очищаем поле email и оставляем пароль пустым
        onView(withId(R.id.email_input))
            .perform(clearText())
        
        onView(withId(R.id.password_input))
            .perform(typeText("password123"), closeSoftKeyboard())
        
        // Нажимаем кнопку входа
        onView(withId(R.id.login_button))
            .perform(click())
        
        // Проверяем, что отображается ошибка
        onView(withId(R.id.error_message))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.email_error)))
    }
    
    @Test
    fun testShortPasswordShowsError() {
        // Вводим валидный email и короткий пароль
        onView(withId(R.id.email_input))
            .perform(typeText("test@example.com"))
        
        onView(withId(R.id.password_input))
            .perform(typeText("123"), closeSoftKeyboard())
        
        // Нажимаем кнопку входа
        onView(withId(R.id.login_button))
            .perform(click())
        
        // Проверяем, что отображается ошибка пароля
        onView(withId(R.id.error_message))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.password_error)))
    }
    
    @Test
    fun testSuccessfulLogin() {
        // Вводим валидные данные
        onView(withId(R.id.email_input))
            .perform(typeText("test@example.com"))
        
        onView(withId(R.id.password_input))
            .perform(typeText("password123"), closeSoftKeyboard())
        
        // Нажимаем кнопку входа
        onView(withId(R.id.login_button))
            .perform(click())
        
        // Проверяем успешное сообщение
        onView(withId(R.id.success_message))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.login_success)))
        
        // Проверяем, что ошибка скрыта
        onView(withId(R.id.error_message))
            .check(matches(withEffectiveVisibility(Visibility.GONE)))
    }
    
    @Test
    fun testNavigationToProfile() {
        // Нажимаем кнопку профиля
        onView(withId(R.id.profile_button))
            .perform(click())
        
        // Проверяем, что открылся экран профиля
        onView(withId(R.id.profile_title))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.profile_title)))
    }
    
    @Test
    fun testNavigationToSettings() {
        // Нажимаем кнопку настроек
        onView(withId(R.id.settings_button))
            .perform(click())
        
        // Проверяем, что открылся экран настроек
        onView(withId(R.id.settings_title))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.settings_title)))
    }
    
    @Test
    fun testNavigationToList() {
        // Нажимаем кнопку списка
        onView(withId(R.id.list_button))
            .perform(click())
        
        // Проверяем, что открылся экран списка
        onView(withId(R.id.recycler_view))
            .check(matches(isDisplayed()))
    }
    
    @Test
    fun testNavigationToIntents() {
        // Нажимаем кнопку интентов
        onView(withId(R.id.intents_button))
            .perform(click())
        
        // Проверяем, что открылся экран интентов
        onView(withId(R.id.sms_button))
            .check(matches(isDisplayed()))
    }
    
    @Test
    fun testAllNavigationButtonsAreDisplayed() {
        // Проверяем, что все кнопки навигации отображаются
        onView(withId(R.id.profile_button))
            .check(matches(isDisplayed()))
            
        onView(withId(R.id.settings_button))
            .check(matches(isDisplayed()))
            
        onView(withId(R.id.list_button))
            .check(matches(isDisplayed()))
            
        onView(withId(R.id.intents_button))
            .check(matches(isDisplayed()))
    }
}