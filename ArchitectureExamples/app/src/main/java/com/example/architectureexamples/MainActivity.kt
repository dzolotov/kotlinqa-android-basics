package com.example.architectureexamples

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.architectureexamples.mvi.MVILoginActivity
import com.example.architectureexamples.mvp.LoginActivity
import com.example.architectureexamples.mvvm.MVVMLoginActivity

class MainActivity : AppCompatActivity() {
    
    private lateinit var mvpButton: Button
    private lateinit var mvvmButton: Button
    private lateinit var mviButton: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        initViews()
        setupClickListeners()
    }
    
    private fun initViews() {
        mvpButton = findViewById(R.id.mvp_button)
        mvvmButton = findViewById(R.id.mvvm_button)
        mviButton = findViewById(R.id.mvi_button)
    }
    
    private fun setupClickListeners() {
        mvpButton.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
        
        mvvmButton.setOnClickListener {
            startActivity(Intent(this, MVVMLoginActivity::class.java))
        }
        
        mviButton.setOnClickListener {
            startActivity(Intent(this, MVILoginActivity::class.java))
        }
    }
}