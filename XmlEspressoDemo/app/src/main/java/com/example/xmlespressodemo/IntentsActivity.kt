package com.example.xmlespressodemo

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class IntentsActivity : AppCompatActivity() {
    
    private lateinit var phoneInput: EditText
    private lateinit var messageInput: EditText
    private lateinit var urlInput: EditText
    private lateinit var shareInput: EditText
    
    private lateinit var smsButton: Button
    private lateinit var browserButton: Button
    private lateinit var shareButton: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_intents)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.intents_title)
        
        initViews()
        setupClickListeners()
    }
    
    private fun initViews() {
        phoneInput = findViewById(R.id.phone_input)
        messageInput = findViewById(R.id.message_input)
        urlInput = findViewById(R.id.url_input)
        shareInput = findViewById(R.id.share_input)
        
        smsButton = findViewById(R.id.sms_button)
        browserButton = findViewById(R.id.browser_button)
        shareButton = findViewById(R.id.share_button)
        
        // Устанавливаем значения по умолчанию
        phoneInput.setText("+79123456789")
        messageInput.setText("Тестовое сообщение из приложения")
        urlInput.setText("https://www.google.com")
        shareInput.setText("Проверка функции Share из приложения Espresso Demo")
    }
    
    private fun setupClickListeners() {
        smsButton.setOnClickListener {
            sendSMS()
        }
        
        browserButton.setOnClickListener {
            openBrowser()
        }
        
        shareButton.setOnClickListener {
            shareText()
        }
    }
    
    private fun sendSMS() {
        val phone = phoneInput.text.toString().trim()
        val message = messageInput.text.toString().trim()
        
        if (phone.isEmpty()) {
            Toast.makeText(this, "Введите номер телефона", Toast.LENGTH_SHORT).show()
            return
        }
        
        try {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("smsto:$phone")
                putExtra("sms_body", message)
            }
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "SMS приложение не найдено", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun openBrowser() {
        val url = urlInput.text.toString().trim()
        
        if (url.isEmpty()) {
            Toast.makeText(this, "Введите URL", Toast.LENGTH_SHORT).show()
            return
        }
        
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Браузер не найден", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun shareText() {
        val text = shareInput.text.toString().trim()
        
        if (text.isEmpty()) {
            Toast.makeText(this, "Введите текст для отправки", Toast.LENGTH_SHORT).show()
            return
        }
        
        try {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, text)
                putExtra(Intent.EXTRA_SUBJECT, "Поделиться из Espresso Demo")
            }
            startActivity(Intent.createChooser(intent, "Поделиться через"))
        } catch (e: Exception) {
            Toast.makeText(this, "Не удалось поделиться", Toast.LENGTH_SHORT).show()
        }
    }
    
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}