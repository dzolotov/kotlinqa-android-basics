package com.example.contentproviderdemo.providers

import android.content.ContentProvider
import android.content.ContentUris
import android.content.ContentValues
import android.content.UriMatcher
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.net.Uri
import com.example.contentproviderdemo.database.NotesDatabaseHelper

class NotesProvider : ContentProvider() {
    
    private lateinit var dbHelper: NotesDatabaseHelper
    
    companion object {
        const val AUTHORITY = "com.example.contentproviderdemo.notes"
        val BASE_URI: Uri = Uri.parse("content://$AUTHORITY")
        
        const val NOTES_TABLE = "notes"
        val NOTES_URI: Uri = Uri.withAppendedPath(BASE_URI, NOTES_TABLE)
        
        const val NOTES = 1
        const val NOTE_ID = 2
        
        private val uriMatcher = UriMatcher(UriMatcher.NO_MATCH).apply {
            addURI(AUTHORITY, NOTES_TABLE, NOTES)
            addURI(AUTHORITY, "$NOTES_TABLE/#", NOTE_ID)
        }
    }
    
    override fun onCreate(): Boolean {
        dbHelper = NotesDatabaseHelper(context!!)
        return true
    }
    
    override fun query(
        uri: Uri,
        projection: Array<out String>?,
        selection: String?,
        selectionArgs: Array<out String>?,
        sortOrder: String?
    ): Cursor? {
        val db = dbHelper.readableDatabase
        
        return when (uriMatcher.match(uri)) {
            NOTES -> {
                db.query(
                    NOTES_TABLE,
                    projection,
                    selection,
                    selectionArgs,
                    null,
                    null,
                    sortOrder ?: "${NotesDatabaseHelper.COLUMN_CREATED_AT} DESC"
                )
            }
            NOTE_ID -> {
                val id = ContentUris.parseId(uri)
                db.query(
                    NOTES_TABLE,
                    projection,
                    "${NotesDatabaseHelper.COLUMN_ID} = ?",
                    arrayOf(id.toString()),
                    null,
                    null,
                    sortOrder
                )
            }
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }
    }
    
    override fun insert(uri: Uri, values: ContentValues?): Uri? {
        val db = dbHelper.writableDatabase
        
        return when (uriMatcher.match(uri)) {
            NOTES -> {
                val id = db.insert(NOTES_TABLE, null, values)
                if (id > 0) {
                    val newUri = ContentUris.withAppendedId(NOTES_URI, id)
                    context?.contentResolver?.notifyChange(uri, null)
                    newUri
                } else {
                    null
                }
            }
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }
    }
    
    override fun update(
        uri: Uri,
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<out String>?
    ): Int {
        val db = dbHelper.writableDatabase
        
        val count = when (uriMatcher.match(uri)) {
            NOTES -> {
                db.update(NOTES_TABLE, values, selection, selectionArgs)
            }
            NOTE_ID -> {
                val id = ContentUris.parseId(uri)
                db.update(
                    NOTES_TABLE,
                    values,
                    "${NotesDatabaseHelper.COLUMN_ID} = ?",
                    arrayOf(id.toString())
                )
            }
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }
        
        if (count > 0) {
            context?.contentResolver?.notifyChange(uri, null)
        }
        
        return count
    }
    
    override fun delete(
        uri: Uri,
        selection: String?,
        selectionArgs: Array<out String>?
    ): Int {
        val db = dbHelper.writableDatabase
        
        val count = when (uriMatcher.match(uri)) {
            NOTES -> {
                db.delete(NOTES_TABLE, selection, selectionArgs)
            }
            NOTE_ID -> {
                val id = ContentUris.parseId(uri)
                db.delete(
                    NOTES_TABLE,
                    "${NotesDatabaseHelper.COLUMN_ID} = ?",
                    arrayOf(id.toString())
                )
            }
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }
        
        if (count > 0) {
            context?.contentResolver?.notifyChange(uri, null)
        }
        
        return count
    }
    
    override fun getType(uri: Uri): String? {
        return when (uriMatcher.match(uri)) {
            NOTES -> "vnd.android.cursor.dir/vnd.$AUTHORITY.$NOTES_TABLE"
            NOTE_ID -> "vnd.android.cursor.item/vnd.$AUTHORITY.$NOTES_TABLE"
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }
    }
}