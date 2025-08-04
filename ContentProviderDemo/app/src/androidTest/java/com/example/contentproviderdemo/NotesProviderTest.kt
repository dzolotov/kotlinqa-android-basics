package com.example.contentproviderdemo

import android.content.ContentResolver
import android.content.ContentUris
import android.content.ContentValues
import android.database.Cursor
import android.net.Uri
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.example.contentproviderdemo.provider.NotesContract
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NotesProviderTest {
    
    private lateinit var contentResolver: ContentResolver
    
    @Before
    fun setup() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        contentResolver = context.contentResolver
        
        // Очищаем базу данных перед каждым тестом
        contentResolver.delete(NotesContract.NotesEntry.CONTENT_URI, null, null)
    }
    
    @Test
    fun testInsertNote() {
        // Создаем заметку
        val values = ContentValues().apply {
            put(NotesContract.NotesEntry.COLUMN_TITLE, "Test Note")
            put(NotesContract.NotesEntry.COLUMN_CONTENT, "This is a test note")
            put(NotesContract.NotesEntry.COLUMN_CREATED_AT, System.currentTimeMillis())
            put(NotesContract.NotesEntry.COLUMN_UPDATED_AT, System.currentTimeMillis())
        }
        
        // Вставляем заметку
        val uri = contentResolver.insert(NotesContract.NotesEntry.CONTENT_URI, values)
        
        // Проверяем, что URI не null
        assertNotNull("Insert should return a valid URI", uri)
        
        // Проверяем, что ID больше 0
        val id = ContentUris.parseId(uri!!)
        assertTrue("Note ID should be greater than 0", id > 0)
    }
    
    @Test
    fun testQueryAllNotes() {
        // Вставляем несколько заметок
        insertTestNote("Note 1", "Content 1")
        insertTestNote("Note 2", "Content 2")
        insertTestNote("Note 3", "Content 3")
        
        // Запрашиваем все заметки
        val cursor = contentResolver.query(
            NotesContract.NotesEntry.CONTENT_URI,
            null,
            null,
            null,
            null
        )
        
        // Проверяем результаты
        assertNotNull("Query should return a cursor", cursor)
        cursor?.use {
            assertEquals("Should have 3 notes", 3, it.count)
        }
    }
    
    @Test
    fun testQuerySingleNote() {
        // Вставляем заметку
        val uri = insertTestNote("Single Note", "Single Content")
        
        // Запрашиваем эту заметку по ID
        val cursor = contentResolver.query(
            uri,
            null,
            null,
            null,
            null
        )
        
        // Проверяем результат
        assertNotNull("Query should return a cursor", cursor)
        cursor?.use {
            assertEquals("Should have 1 note", 1, it.count)
            assertTrue("Should move to first", it.moveToFirst())
            
            val titleIndex = it.getColumnIndex(NotesContract.NotesEntry.COLUMN_TITLE)
            val title = it.getString(titleIndex)
            assertEquals("Title should match", "Single Note", title)
        }
    }
    
    @Test
    fun testUpdateNote() {
        // Вставляем заметку
        val uri = insertTestNote("Original Title", "Original Content")
        
        // Обновляем заметку
        val updateValues = ContentValues().apply {
            put(NotesContract.NotesEntry.COLUMN_TITLE, "Updated Title")
            put(NotesContract.NotesEntry.COLUMN_CONTENT, "Updated Content")
            put(NotesContract.NotesEntry.COLUMN_UPDATED_AT, System.currentTimeMillis())
        }
        
        val rowsUpdated = contentResolver.update(uri, updateValues, null, null)
        
        // Проверяем, что обновление прошло успешно
        assertEquals("Should update 1 row", 1, rowsUpdated)
        
        // Проверяем обновленные данные
        val cursor = contentResolver.query(uri, null, null, null, null)
        cursor?.use {
            assertTrue("Should have data", it.moveToFirst())
            
            val titleIndex = it.getColumnIndex(NotesContract.NotesEntry.COLUMN_TITLE)
            val contentIndex = it.getColumnIndex(NotesContract.NotesEntry.COLUMN_CONTENT)
            
            assertEquals("Updated Title", it.getString(titleIndex))
            assertEquals("Updated Content", it.getString(contentIndex))
        }
    }
    
    @Test
    fun testDeleteNote() {
        // Вставляем заметку
        val uri = insertTestNote("To Delete", "Will be deleted")
        
        // Удаляем заметку
        val rowsDeleted = contentResolver.delete(uri, null, null)
        
        // Проверяем удаление
        assertEquals("Should delete 1 row", 1, rowsDeleted)
        
        // Проверяем, что заметка удалена
        val cursor = contentResolver.query(uri, null, null, null, null)
        cursor?.use {
            assertEquals("Should have no notes", 0, it.count)
        }
    }
    
    @Test
    fun testBulkInsert() {
        // Создаем массив значений
        val bulkValues = Array(5) { index ->
            ContentValues().apply {
                put(NotesContract.NotesEntry.COLUMN_TITLE, "Bulk Note $index")
                put(NotesContract.NotesEntry.COLUMN_CONTENT, "Bulk Content $index")
                put(NotesContract.NotesEntry.COLUMN_CREATED_AT, System.currentTimeMillis())
                put(NotesContract.NotesEntry.COLUMN_UPDATED_AT, System.currentTimeMillis())
            }
        }
        
        // Вставляем по одной (так как bulkInsert не реализован в базовом провайдере)
        bulkValues.forEach { values ->
            contentResolver.insert(NotesContract.NotesEntry.CONTENT_URI, values)
        }
        
        // Проверяем количество
        val cursor = contentResolver.query(
            NotesContract.NotesEntry.CONTENT_URI,
            null,
            null,
            null,
            null
        )
        
        cursor?.use {
            assertEquals("Should have 5 notes", 5, it.count)
        }
    }
    
    @Test
    fun testQueryWithSelection() {
        // Вставляем заметки с разными заголовками
        insertTestNote("Important Note", "Important content")
        insertTestNote("Regular Note", "Regular content")
        insertTestNote("Important Task", "Task content")
        
        // Запрашиваем только важные заметки
        val cursor = contentResolver.query(
            NotesContract.NotesEntry.CONTENT_URI,
            null,
            "${NotesContract.NotesEntry.COLUMN_TITLE} LIKE ?",
            arrayOf("%Important%"),
            null
        )
        
        cursor?.use {
            assertEquals("Should have 2 important items", 2, it.count)
        }
    }
    
    @Test
    fun testQueryWithSort() {
        // Вставляем заметки с задержкой для разных timestamp
        insertTestNote("First", "Content", System.currentTimeMillis())
        Thread.sleep(10)
        insertTestNote("Second", "Content", System.currentTimeMillis())
        Thread.sleep(10)
        insertTestNote("Third", "Content", System.currentTimeMillis())
        
        // Запрашиваем с сортировкой по дате создания (по убыванию)
        val cursor = contentResolver.query(
            NotesContract.NotesEntry.CONTENT_URI,
            null,
            null,
            null,
            "${NotesContract.NotesEntry.COLUMN_CREATED_AT} DESC"
        )
        
        cursor?.use {
            assertTrue("Should move to first", it.moveToFirst())
            
            val titleIndex = it.getColumnIndex(NotesContract.NotesEntry.COLUMN_TITLE)
            assertEquals("Third", it.getString(titleIndex))
            
            assertTrue("Should move to next", it.moveToNext())
            assertEquals("Second", it.getString(titleIndex))
            
            assertTrue("Should move to next", it.moveToNext())
            assertEquals("First", it.getString(titleIndex))
        }
    }
    
    @Test
    fun testContentObserver() {
        var notificationReceived = false
        
        // Регистрируем observer
        val observer = object : android.database.ContentObserver(null) {
            override fun onChange(selfChange: Boolean) {
                notificationReceived = true
            }
        }
        
        contentResolver.registerContentObserver(
            NotesContract.NotesEntry.CONTENT_URI,
            true,
            observer
        )
        
        // Вставляем заметку
        insertTestNote("Observer Test", "Testing notifications")
        
        // Даем время для уведомления
        Thread.sleep(100)
        
        // Проверяем, что уведомление получено
        assertTrue("Should receive notification", notificationReceived)
        
        // Отменяем регистрацию
        contentResolver.unregisterContentObserver(observer)
    }
    
    private fun insertTestNote(
        title: String, 
        content: String, 
        createdAt: Long = System.currentTimeMillis()
    ): Uri {
        val values = ContentValues().apply {
            put(NotesContract.NotesEntry.COLUMN_TITLE, title)
            put(NotesContract.NotesEntry.COLUMN_CONTENT, content)
            put(NotesContract.NotesEntry.COLUMN_CREATED_AT, createdAt)
            put(NotesContract.NotesEntry.COLUMN_UPDATED_AT, createdAt)
        }
        
        return contentResolver.insert(NotesContract.NotesEntry.CONTENT_URI, values)
            ?: throw AssertionError("Insert failed")
    }
}