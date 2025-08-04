package com.example.contentproviderdemo.database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.provider.BaseColumns
import com.example.contentproviderdemo.provider.NotesContract

class NotesDbHelper(context: Context) : SQLiteOpenHelper(
    context, DATABASE_NAME, null, DATABASE_VERSION
) {
    
    companion object {
        const val DATABASE_NAME = "notes.db"
        const val DATABASE_VERSION = 1
        
        private val SQL_CREATE_NOTES_TABLE = """
            CREATE TABLE ${NotesContract.NotesEntry.TABLE_NAME} (
                ${BaseColumns._ID} INTEGER PRIMARY KEY AUTOINCREMENT,
                ${NotesContract.NotesEntry.COLUMN_TITLE} TEXT NOT NULL,
                ${NotesContract.NotesEntry.COLUMN_CONTENT} TEXT,
                ${NotesContract.NotesEntry.COLUMN_CREATED_AT} INTEGER NOT NULL,
                ${NotesContract.NotesEntry.COLUMN_UPDATED_AT} INTEGER NOT NULL
            )
        """
        
        private const val SQL_DELETE_NOTES_TABLE = 
            "DROP TABLE IF EXISTS ${NotesContract.NotesEntry.TABLE_NAME}"
    }
    
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(SQL_CREATE_NOTES_TABLE)
    }
    
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL(SQL_DELETE_NOTES_TABLE)
        onCreate(db)
    }
}