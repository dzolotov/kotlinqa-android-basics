package com.example.contentproviderdemo.managers

import android.content.Context
import android.provider.MediaStore
import com.example.contentproviderdemo.models.DataItem
import com.example.contentproviderdemo.models.DataType

class MediaManager(private val context: Context) {
    
    fun getAllImages(): List<DataItem> {
        val images = mutableListOf<DataItem>()
        
        try {
            val projection = arrayOf(
                MediaStore.Images.Media._ID,
                MediaStore.Images.Media.DISPLAY_NAME,
                MediaStore.Images.Media.DATA,
                MediaStore.Images.Media.SIZE
            )
            
            val cursor = context.contentResolver.query(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                projection,
                null,
                null,
                MediaStore.Images.Media.DATE_ADDED + " DESC"
            )
            
            cursor?.use {
                val idIndex = it.getColumnIndexOrThrow(MediaStore.Images.Media._ID)
                val nameIndex = it.getColumnIndexOrThrow(MediaStore.Images.Media.DISPLAY_NAME)
                val pathIndex = it.getColumnIndexOrThrow(MediaStore.Images.Media.DATA)
                val sizeIndex = it.getColumnIndexOrThrow(MediaStore.Images.Media.SIZE)
                
                while (it.moveToNext()) {
                    val id = it.getLong(idIndex)
                    val name = it.getString(nameIndex) ?: "Неизвестное изображение"
                    val path = it.getString(pathIndex) ?: ""
                    val size = it.getLong(sizeIndex)
                    
                    val sizeInKb = size / 1024
                    val description = "$path (${sizeInKb} KB)"
                    
                    images.add(
                        DataItem(
                            id = id,
                            title = name,
                            description = description,
                            type = DataType.IMAGE
                        )
                    )
                }
            }
        } catch (e: SecurityException) {
            // Нет разрешения на чтение медиа
        } catch (e: Exception) {
            // Другие ошибки
        }
        
        return images
    }
}