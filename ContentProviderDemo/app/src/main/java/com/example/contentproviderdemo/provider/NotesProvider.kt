package com.example.contentproviderdemo.provider

import android.content.ContentProvider
import android.content.ContentUris
import android.content.ContentValues
import android.content.UriMatcher
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.net.Uri
import android.provider.BaseColumns
import com.example.contentproviderdemo.database.NotesDbHelper

class NotesProvider : ContentProvider() {
    
    private lateinit var dbHelper: NotesDbHelper
    
    companion object {
        private const val NOTES = 100
        private const val NOTE_ID = 101
        
        private val uriMatcher = UriMatcher(UriMatcher.NO_MATCH).apply {
            addURI(NotesContract.AUTHORITY, NotesContract.PATH_NOTES, NOTES)
            addURI(NotesContract.AUTHORITY, "${NotesContract.PATH_NOTES}/#", NOTE_ID)
        }
    }
    
    override fun onCreate(): Boolean {
        dbHelper = NotesDbHelper(context!!)
        return true
    }
    
    override fun query(
        uri: Uri,
        projection: Array<String>?,
        selection: String?,
        selectionArgs: Array<String>?,
        sortOrder: String?
    ): Cursor? {
        val db = dbHelper.readableDatabase
        val cursor: Cursor
        
        when (uriMatcher.match(uri)) {
            NOTES -> {
                cursor = db.query(
                    NotesContract.NotesEntry.TABLE_NAME,
                    projection,
                    selection,
                    selectionArgs,
                    null,
                    null,
                    sortOrder
                )
            }
            NOTE_ID -> {
                val id = ContentUris.parseId(uri)
                cursor = db.query(
                    NotesContract.NotesEntry.TABLE_NAME,
                    projection,
                    "${BaseColumns._ID} = ?",
                    arrayOf(id.toString()),
                    null,
                    null,
                    sortOrder
                )
            }
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }
        
        cursor.setNotificationUri(context?.contentResolver, uri)
        return cursor
    }
    
    override fun getType(uri: Uri): String? {
        return when (uriMatcher.match(uri)) {
            NOTES -> NotesContract.NotesEntry.CONTENT_TYPE
            NOTE_ID -> NotesContract.NotesEntry.CONTENT_ITEM_TYPE
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }
    }
    
    override fun insert(uri: Uri, values: ContentValues?): Uri? {
        val match = uriMatcher.match(uri)
        return when (match) {
            NOTES -> insertNote(uri, values)
            else -> throw IllegalArgumentException("Insertion is not supported for $uri")
        }
    }
    
    private fun insertNote(uri: Uri, values: ContentValues?): Uri? {
        values ?: throw IllegalArgumentException("ContentValues cannot be null")
        
        val db = dbHelper.writableDatabase
        val id = db.insert(NotesContract.NotesEntry.TABLE_NAME, null, values)
        
        if (id == -1L) {
            return null
        }
        
        context?.contentResolver?.notifyChange(uri, null)
        return ContentUris.withAppendedId(uri, id)
    }
    
    override fun update(
        uri: Uri,
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<String>?
    ): Int {
        values ?: return 0
        
        val db = dbHelper.writableDatabase
        val rowsUpdated: Int
        
        when (uriMatcher.match(uri)) {
            NOTES -> {
                rowsUpdated = db.update(
                    NotesContract.NotesEntry.TABLE_NAME,
                    values,
                    selection,
                    selectionArgs
                )
            }
            NOTE_ID -> {
                val id = ContentUris.parseId(uri)
                rowsUpdated = db.update(
                    NotesContract.NotesEntry.TABLE_NAME,
                    values,
                    "${BaseColumns._ID} = ?",
                    arrayOf(id.toString())
                )
            }
            else -> throw IllegalArgumentException("Update is not supported for $uri")
        }
        
        if (rowsUpdated != 0) {
            context?.contentResolver?.notifyChange(uri, null)
        }
        
        return rowsUpdated
    }
    
    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<String>?): Int {
        val db = dbHelper.writableDatabase
        val rowsDeleted: Int
        
        when (uriMatcher.match(uri)) {
            NOTES -> {
                rowsDeleted = db.delete(
                    NotesContract.NotesEntry.TABLE_NAME,
                    selection,
                    selectionArgs
                )
            }
            NOTE_ID -> {
                val id = ContentUris.parseId(uri)
                rowsDeleted = db.delete(
                    NotesContract.NotesEntry.TABLE_NAME,
                    "${BaseColumns._ID} = ?",
                    arrayOf(id.toString())
                )
            }
            else -> throw IllegalArgumentException("Deletion is not supported for $uri")
        }
        
        if (rowsDeleted != 0) {
            context?.contentResolver?.notifyChange(uri, null)
        }
        
        return rowsDeleted
    }
}