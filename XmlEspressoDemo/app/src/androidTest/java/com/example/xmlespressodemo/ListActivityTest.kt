package com.example.xmlespressodemo

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.recyclerview.widget.RecyclerView
import org.hamcrest.CoreMatchers.containsString
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@LargeTest
class ListActivityTest {

    private lateinit var scenario: ActivityScenario<ListActivity>

    @Before
    fun setUp() {
        scenario = ActivityScenario.launch(ListActivity::class.java)
    }

    @After
    fun tearDown() {
        scenario.close()
    }

    @Test
    fun testRecyclerViewIsDisplayed() {
        // Проверяем, что RecyclerView отображается
        onView(withId(R.id.recycler_view))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testFirstItemIsVisible() {
        // Проверяем, что первый элемент содержит правильный текст
        onView(withText("Элемент 1"))
            .check(matches(isDisplayed()))
        
        onView(withText("Описание для элемента номер 1"))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testScrollToLastItem() {
        // Прокручиваем к последнему элементу
        onView(withId(R.id.recycler_view))
            .perform(RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(49))
        
        // Проверяем, что последний элемент виден
        onView(withText("Элемент 50"))
            .check(matches(isDisplayed()))
        
        onView(withText("Описание для элемента номер 50"))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testScrollToMiddleItem() {
        // Прокручиваем к элементу в середине списка
        onView(withId(R.id.recycler_view))
            .perform(RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(25))
        
        // Проверяем, что элемент в середине виден
        onView(withText("Элемент 26"))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testScrollUpAndDown() {
        // Прокручиваем вниз
        onView(withId(R.id.recycler_view))
            .perform(RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(30))
        
        // Проверяем, что элемент виден
        onView(withText("Элемент 31"))
            .check(matches(isDisplayed()))
        
        // Прокручиваем обратно вверх
        onView(withId(R.id.recycler_view))
            .perform(RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(5))
        
        // Проверяем, что элемент вверху снова виден
        onView(withText("Элемент 6"))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testClickOnItem() {
        // Кликаем на первый элемент (просто проверяем, что клик не вызывает краш)
        onView(withId(R.id.recycler_view))
            .perform(RecyclerViewActions.actionOnItemAtPosition<RecyclerView.ViewHolder>(0, click()))
        
        // RecyclerView все еще должен быть виден
        onView(withId(R.id.recycler_view))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testScrollToSpecificItemByText() {
        // Прокручиваем к элементу с конкретным текстом
        onView(withId(R.id.recycler_view))
            .perform(RecyclerViewActions.scrollTo<RecyclerView.ViewHolder>(
                hasDescendant(withText(containsString("Элемент 15")))
            ))
        
        // Проверяем, что элемент виден
        onView(withText("Элемент 15"))
            .check(matches(isDisplayed()))
    }
}