package com.example.contentproviderdemo.managers

import android.content.Context
import android.provider.ContactsContract
import com.example.contentproviderdemo.models.DataItem
import com.example.contentproviderdemo.models.DataType

class ContactsManager(private val context: Context) {
    
    fun getAllContacts(): List<DataItem> {
        val contacts = mutableListOf<DataItem>()
        
        try {
            val projection = arrayOf(
                ContactsContract.CommonDataKinds.Phone.CONTACT_ID,
                ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
                ContactsContract.CommonDataKinds.Phone.NUMBER
            )
            
            val cursor = context.contentResolver.query(
                ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                projection,
                null,
                null,
                ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME + " ASC"
            )
            
            cursor?.use {
                val idIndex = it.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.CONTACT_ID)
                val nameIndex = it.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
                val phoneIndex = it.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.NUMBER)
                
                while (it.moveToNext()) {
                    val id = it.getLong(idIndex)
                    val name = it.getString(nameIndex) ?: "Без имени"
                    val phone = it.getString(phoneIndex) ?: "Без номера"
                    
                    contacts.add(
                        DataItem(
                            id = id,
                            title = name,
                            description = phone,
                            type = DataType.CONTACT
                        )
                    )
                }
            }
        } catch (e: SecurityException) {
            // Нет разрешения на чтение контактов
        } catch (e: Exception) {
            // Другие ошибки
        }
        
        return contacts
    }
}