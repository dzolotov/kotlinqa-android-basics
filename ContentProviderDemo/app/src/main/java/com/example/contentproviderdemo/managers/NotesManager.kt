package com.example.contentproviderdemo.managers

import android.content.ContentValues
import android.content.Context
import com.example.contentproviderdemo.database.NotesDatabaseHelper
import com.example.contentproviderdemo.models.DataItem
import com.example.contentproviderdemo.models.DataType
import com.example.contentproviderdemo.providers.NotesProvider

class NotesManager(private val context: Context) {
    
    fun getAllNotes(): List<DataItem> {
        val notes = mutableListOf<DataItem>()
        
        try {
            val projection = arrayOf(
                NotesDatabaseHelper.COLUMN_ID,
                NotesDatabaseHelper.COLUMN_TITLE,
                NotesDatabaseHelper.COLUMN_CONTENT,
                NotesDatabaseHelper.COLUMN_CREATED_AT
            )
            
            val cursor = context.contentResolver.query(
                NotesProvider.NOTES_URI,
                projection,
                null,
                null,
                "${NotesDatabaseHelper.COLUMN_CREATED_AT} DESC"
            )
            
            cursor?.use {
                val idIndex = it.getColumnIndexOrThrow(NotesDatabaseHelper.COLUMN_ID)
                val titleIndex = it.getColumnIndexOrThrow(NotesDatabaseHelper.COLUMN_TITLE)
                val contentIndex = it.getColumnIndexOrThrow(NotesDatabaseHelper.COLUMN_CONTENT)
                val createdIndex = it.getColumnIndexOrThrow(NotesDatabaseHelper.COLUMN_CREATED_AT)
                
                while (it.moveToNext()) {
                    val id = it.getLong(idIndex)
                    val title = it.getString(titleIndex) ?: "Без заголовка"
                    val content = it.getString(contentIndex) ?: ""
                    val createdAt = it.getLong(createdIndex)
                    
                    // Форматируем время создания
                    val dateStr = java.text.SimpleDateFormat("dd.MM.yyyy HH:mm", java.util.Locale.getDefault())
                        .format(java.util.Date(createdAt * 1000))
                    
                    val description = if (content.isNotEmpty()) {
                        "$content\nСоздано: $dateStr"
                    } else {
                        "Создано: $dateStr"
                    }
                    
                    notes.add(
                        DataItem(
                            id = id,
                            title = title,
                            description = description,
                            type = DataType.NOTE
                        )
                    )
                }
            }
        } catch (e: Exception) {
            // Обработка ошибок
        }
        
        return notes
    }
    
    fun addNote(title: String, content: String): Long? {
        return try {
            val values = ContentValues().apply {
                put(NotesDatabaseHelper.COLUMN_TITLE, title)
                put(NotesDatabaseHelper.COLUMN_CONTENT, content)
            }
            
            val uri = context.contentResolver.insert(NotesProvider.NOTES_URI, values)
            uri?.lastPathSegment?.toLong()
        } catch (e: Exception) {
            null
        }
    }
}