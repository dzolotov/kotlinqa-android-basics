package com.example.contentproviderdemo

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.contentproviderdemo.adapters.DataAdapter
import com.example.contentproviderdemo.managers.ContactsManager
import com.example.contentproviderdemo.managers.MediaManager
import com.example.contentproviderdemo.managers.NotesManager
import com.example.contentproviderdemo.models.DataItem

class MainActivity : AppCompatActivity() {
    
    private lateinit var statusText: TextView
    private lateinit var dataRecyclerView: RecyclerView
    private lateinit var loadContactsButton: Button
    private lateinit var loadImagesButton: Button
    private lateinit var loadNotesButton: Button
    private lateinit var addNoteButton: Button
    
    private lateinit var dataAdapter: DataAdapter
    private lateinit var contactsManager: ContactsManager
    private lateinit var mediaManager: MediaManager
    private lateinit var notesManager: NotesManager
    
    private val PERMISSIONS_REQUEST = 100
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        initManagers()
        initViews()
        setupRecyclerView()
        setupClickListeners()
        requestPermissions()
    }
    
    private fun initManagers() {
        contactsManager = ContactsManager(this)
        mediaManager = MediaManager(this)
        notesManager = NotesManager(this)
    }
    
    private fun initViews() {
        statusText = findViewById(R.id.status_text)
        dataRecyclerView = findViewById(R.id.data_recycler_view)
        loadContactsButton = findViewById(R.id.load_contacts_button)
        loadImagesButton = findViewById(R.id.load_images_button)
        loadNotesButton = findViewById(R.id.load_notes_button)
        addNoteButton = findViewById(R.id.add_note_button)
        
        updateStatus("Готов к работе с Content Providers")
    }
    
    private fun setupRecyclerView() {
        dataAdapter = DataAdapter()
        dataRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = dataAdapter
        }
    }
    
    private fun setupClickListeners() {
        loadContactsButton.setOnClickListener {
            loadContacts()
        }
        
        loadImagesButton.setOnClickListener {
            loadImages()
        }
        
        loadNotesButton.setOnClickListener {
            loadNotes()
        }
        
        addNoteButton.setOnClickListener {
            addSampleNote()
        }
    }
    
    private fun requestPermissions() {
        val permissions = arrayOf(
            Manifest.permission.READ_CONTACTS,
            Manifest.permission.READ_EXTERNAL_STORAGE
        )
        
        val permissionsToRequest = permissions.filter {
            ContextCompat.checkSelfPermission(this, it) != PackageManager.PERMISSION_GRANTED
        }
        
        if (permissionsToRequest.isNotEmpty()) {
            ActivityCompat.requestPermissions(
                this,
                permissionsToRequest.toTypedArray(),
                PERMISSIONS_REQUEST
            )
        }
    }
    
    private fun loadContacts() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            updateStatus("Нет разрешения на чтение контактов")
            return
        }
        
        try {
            val contacts = contactsManager.getAllContacts()
            dataAdapter.updateData(contacts)
            updateStatus("Загружено ${contacts.size} контактов")
        } catch (e: Exception) {
            updateStatus("Ошибка загрузки контактов: ${e.message}")
        }
    }
    
    private fun loadImages() {
        try {
            val images = mediaManager.getAllImages()
            dataAdapter.updateData(images)
            updateStatus("Загружено ${images.size} изображений")
        } catch (e: Exception) {
            updateStatus("Ошибка загрузки изображений: ${e.message}")
        }
    }
    
    private fun loadNotes() {
        try {
            val notes = notesManager.getAllNotes()
            dataAdapter.updateData(notes)
            updateStatus("Загружено ${notes.size} заметок")
        } catch (e: Exception) {
            updateStatus("Ошибка загрузки заметок: ${e.message}")
        }
    }
    
    private fun addSampleNote() {
        try {
            val noteId = notesManager.addNote(
                "Демо заметка",
                "Это пример заметки, созданной через Content Provider"
            )
            updateStatus("Добавлена заметка с ID: $noteId")
            loadNotes() // Обновляем список
        } catch (e: Exception) {
            updateStatus("Ошибка добавления заметки: ${e.message}")
        }
    }
    
    private fun updateStatus(message: String) {
        statusText.text = message
    }
    
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        
        when (requestCode) {
            PERMISSIONS_REQUEST -> {
                val granted = grantResults.all { it == PackageManager.PERMISSION_GRANTED }
                if (granted) {
                    updateStatus("Все разрешения получены")
                } else {
                    updateStatus("Некоторые разрешения не предоставлены")
                }
            }
        }
    }
}