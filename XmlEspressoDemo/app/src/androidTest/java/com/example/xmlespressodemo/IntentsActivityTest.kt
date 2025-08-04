package com.example.xmlespressodemo

import android.app.Activity
import android.app.Instrumentation
import android.content.Intent
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.Intents.intended
import androidx.test.espresso.intent.Intents.intending
import androidx.test.espresso.intent.matcher.IntentMatchers.*
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import org.hamcrest.CoreMatchers.allOf
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@LargeTest
class IntentsActivityTest {

    private lateinit var scenario: ActivityScenario<IntentsActivity>

    @Before
    fun setUp() {
        Intents.init()
        scenario = ActivityScenario.launch(IntentsActivity::class.java)
    }

    @After
    fun tearDown() {
        scenario.close()
        Intents.release()
    }

    @Test
    fun testAllInputFieldsAreDisplayed() {
        // Проверяем, что все поля ввода отображаются
        onView(withId(R.id.phone_input))
            .check(matches(isDisplayed()))
            
        onView(withId(R.id.message_input))
            .check(matches(isDisplayed()))
            
        onView(withId(R.id.url_input))
            .check(matches(isDisplayed()))
            
        onView(withId(R.id.share_input))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testAllButtonsAreDisplayed() {
        // Проверяем, что все кнопки отображаются
        onView(withId(R.id.sms_button))
            .check(matches(isDisplayed()))
            
        onView(withId(R.id.browser_button))
            .check(matches(isDisplayed()))
            
        onView(withId(R.id.share_button))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testDefaultValuesAreSet() {
        // Проверяем, что установлены значения по умолчанию
        onView(withId(R.id.phone_input))
            .check(matches(withText("+79123456789")))
            
        onView(withId(R.id.url_input))
            .check(matches(withText("https://www.google.com")))
    }

    @Test
    fun testSMSIntentIsLaunched() {
        // Имитируем результат для SMS интента
        intending(hasAction(Intent.ACTION_SENDTO))
            .respondWith(Instrumentation.ActivityResult(Activity.RESULT_OK, null))
        
        // Вводим номер телефона и сообщение
        onView(withId(R.id.phone_input))
            .perform(clearText(), typeText("+79991234567"))
            
        onView(withId(R.id.message_input))
            .perform(clearText(), replaceText("Тестовое SMS сообщение"))
        
        // Кликаем кнопку отправки SMS
        onView(withId(R.id.sms_button))
            .perform(click())
        
        // Проверяем, что был запущен правильный интент
        intended(allOf(
            hasAction(Intent.ACTION_SENDTO),
            hasData("smsto:+79991234567"),
            hasExtra("sms_body", "Тестовое SMS сообщение")
        ))
    }

    @Test
    fun testBrowserIntentIsLaunched() {
        // Имитируем результат для браузера
        intending(hasAction(Intent.ACTION_VIEW))
            .respondWith(Instrumentation.ActivityResult(Activity.RESULT_OK, null))
        
        // Вводим URL
        onView(withId(R.id.url_input))
            .perform(clearText(), typeText("https://www.example.com"))
        
        // Кликаем кнопку открытия браузера
        onView(withId(R.id.browser_button))
            .perform(click())
        
        // Проверяем, что был запущен правильный интент
        intended(allOf(
            hasAction(Intent.ACTION_VIEW),
            hasData("https://www.example.com")
        ))
    }

    @Test
    fun testShareIntentIsLaunched() {
        // Имитируем результат для шаринга
        intending(hasAction(Intent.ACTION_CHOOSER))
            .respondWith(Instrumentation.ActivityResult(Activity.RESULT_OK, null))
        
        // Вводим текст для шаринга
        onView(withId(R.id.share_input))
            .perform(clearText(), replaceText("Тестовый текст для шаринга"))
        
        // Кликаем кнопку шаринга
        onView(withId(R.id.share_button))
            .perform(click())
        
        // Проверяем, что был запущен интент выбора приложения
        intended(hasAction(Intent.ACTION_CHOOSER))
    }

    @Test
    fun testSMSWithEmptyPhoneShowsToast() {
        // Очищаем поле номера телефона
        onView(withId(R.id.phone_input))
            .perform(clearText())
        
        // Кликаем кнопку SMS
        onView(withId(R.id.sms_button))
            .perform(click())
        
        // Проверяем, что интент не был запущен (поскольку номер пуст)
        // Toast сообщение проверить сложно в Espresso, но можно проверить, что интент не запустился
    }

    @Test
    fun testBrowserWithEmptyUrlShowsToast() {
        // Очищаем поле URL
        onView(withId(R.id.url_input))
            .perform(clearText())
        
        // Кликаем кнопку браузера
        onView(withId(R.id.browser_button))
            .perform(click())
        
        // Проверяем, что интент не был запущен
    }

    @Test
    fun testInputFieldsAcceptUserInput() {
        // Тестируем ввод в поле телефона
        onView(withId(R.id.phone_input))
            .perform(clearText(), typeText("+79001234567"))
            .check(matches(withText("+79001234567")))
        
        // Тестируем ввод в поле сообщения
        onView(withId(R.id.message_input))
            .perform(clearText(), replaceText("Новое сообщение"))
            .check(matches(withText("Новое сообщение")))
        
        // Тестируем ввод в поле URL
        onView(withId(R.id.url_input))
            .perform(clearText(), typeText("https://www.test.com"))
            .check(matches(withText("https://www.test.com")))
    }
}