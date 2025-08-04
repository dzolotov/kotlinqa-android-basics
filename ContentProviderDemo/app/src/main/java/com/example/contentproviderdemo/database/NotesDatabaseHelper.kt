package com.example.contentproviderdemo.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class NotesDatabaseHelper(context: Context) : SQLiteOpenHelper(
    context, DATABASE_NAME, null, DATABASE_VERSION
) {
    
    companion object {
        private const val DATABASE_NAME = "notes.db"
        private const val DATABASE_VERSION = 1
        
        const val TABLE_NOTES = "notes"
        const val COLUMN_ID = "_id"
        const val COLUMN_TITLE = "title"
        const val COLUMN_CONTENT = "content"
        const val COLUMN_CREATED_AT = "created_at"
        
        private const val CREATE_TABLE_NOTES = """
            CREATE TABLE $TABLE_NOTES (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_TITLE TEXT NOT NULL,
                $COLUMN_CONTENT TEXT,
                $COLUMN_CREATED_AT INTEGER DEFAULT (strftime('%s','now'))
            )
        """
        
        // Добавляем несколько демо-записей
        private const val INSERT_DEMO_DATA = """
            INSERT INTO $TABLE_NOTES ($COLUMN_TITLE, $COLUMN_CONTENT) VALUES 
            ('Первая заметка', 'Это демонстрационная заметка для тестирования Content Provider'),
            ('Вторая заметка', 'Еще одна заметка с более длинным содержимым для проверки отображения'),
            ('Заметка о тестировании', 'Заметки могут использоваться для тестирования CRUD операций через Content Provider')
        """
    }
    
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(CREATE_TABLE_NOTES)
        db.execSQL(INSERT_DEMO_DATA)
    }
    
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NOTES")
        onCreate(db)
    }
}