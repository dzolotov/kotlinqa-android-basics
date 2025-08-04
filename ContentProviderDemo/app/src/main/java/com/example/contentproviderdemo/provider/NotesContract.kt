package com.example.contentproviderdemo.provider

import android.net.Uri
import android.provider.BaseColumns

object NotesContract {
    const val AUTHORITY = "com.example.contentproviderdemo.provider"
    val BASE_CONTENT_URI: Uri = Uri.parse("content://$AUTHORITY")
    
    const val PATH_NOTES = "notes"
    
    object NotesEntry : BaseColumns {
        val CONTENT_URI: Uri = BASE_CONTENT_URI.buildUpon()
            .appendPath(PATH_NOTES)
            .build()
        
        const val TABLE_NAME = "notes"
        const val COLUMN_TITLE = "title"
        const val COLUMN_CONTENT = "content"
        const val COLUMN_CREATED_AT = "created_at"
        const val COLUMN_UPDATED_AT = "updated_at"
        
        const val CONTENT_TYPE = "vnd.android.cursor.dir/vnd.$AUTHORITY.$PATH_NOTES"
        const val CONTENT_ITEM_TYPE = "vnd.android.cursor.item/vnd.$AUTHORITY.$PATH_NOTES"
    }
}