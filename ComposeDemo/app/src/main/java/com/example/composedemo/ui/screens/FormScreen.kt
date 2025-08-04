package com.example.composedemo.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.composedemo.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormScreen() {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var nameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var showSuccess by remember { mutableStateOf(false) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("form_screen"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.form_title),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier
                .testTag("form_title")
                .padding(bottom = 24.dp)
        )
        
        OutlinedTextField(
            value = name,
            onValueChange = { 
                name = it
                nameError = null
            },
            label = { Text(stringResource(R.string.name_label)) },
            isError = nameError != null,
            supportingText = nameError?.let { { Text(it) } },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("name_input")
                .padding(bottom = 8.dp)
        )
        
        OutlinedTextField(
            value = email,
            onValueChange = { 
                email = it 
                emailError = null
            },
            label = { Text(stringResource(R.string.email_label)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            isError = emailError != null,
            supportingText = emailError?.let { { Text(it) } },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("email_input")
                .padding(bottom = 8.dp)
        )
        
        OutlinedTextField(
            value = password,
            onValueChange = { 
                password = it 
                passwordError = null
            },
            label = { Text(stringResource(R.string.password_label)) },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            isError = passwordError != null,
            supportingText = passwordError?.let { { Text(it) } },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("password_input")
                .padding(bottom = 24.dp)
        )
        
        Button(
            onClick = {
                // Валидация формы
                var hasErrors = false
                
                if (name.isBlank()) {
                    nameError = "Имя не может быть пустым"
                    hasErrors = true
                }
                
                if (email.isBlank()) {
                    emailError = "Email не может быть пустым"
                    hasErrors = true
                } else if (!email.contains("@")) {
                    emailError = "Неверный формат email"
                    hasErrors = true
                }
                
                if (password.isBlank()) {
                    passwordError = "Пароль не может быть пустым"
                    hasErrors = true
                } else if (password.length < 6) {
                    passwordError = "Пароль должен содержать минимум 6 символов"
                    hasErrors = true
                }
                
                if (!hasErrors) {
                    showSuccess = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("submit_button")
        ) {
            Text(stringResource(R.string.submit))
        }
        
        if (showSuccess) {
            Card(
                modifier = Modifier
                    .padding(top = 16.dp)
                    .testTag("success_message"),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Text(
                    text = stringResource(R.string.success_message),
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}