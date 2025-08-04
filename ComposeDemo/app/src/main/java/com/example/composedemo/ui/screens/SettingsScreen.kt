package com.example.composedemo.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.composedemo.R

@Composable
fun SettingsScreen() {
    var isDarkTheme by remember { mutableStateOf(false) }
    var notificationsEnabled by remember { mutableStateOf(true) }
    var autoBackupEnabled by remember { mutableStateOf(true) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("settings_screen")
    ) {
        Text(
            text = stringResource(R.string.settings_title),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier
                .testTag("settings_title")
                .padding(bottom = 24.dp)
        )
        
        // Темная тема
        SettingItem(
            title = stringResource(R.string.dark_theme),
            checked = isDarkTheme,
            onCheckedChange = { isDarkTheme = it },
            testTag = "dark_theme_switch"
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Уведомления
        SettingItem(
            title = stringResource(R.string.notifications_enabled),
            checked = notificationsEnabled,
            onCheckedChange = { notificationsEnabled = it },
            testTag = "notifications_switch"
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Автосохранение
        SettingItem(
            title = stringResource(R.string.auto_backup),
            checked = autoBackupEnabled,
            onCheckedChange = { autoBackupEnabled = it },
            testTag = "auto_backup_switch"
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Информация о состоянии настроек
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("settings_info_card")
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Текущие настройки:",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                
                Text(
                    text = "• Темная тема: ${if (isDarkTheme) "включена" else "выключена"}",
                    modifier = Modifier.testTag("dark_theme_status")
                )
                Text(
                    text = "• Уведомления: ${if (notificationsEnabled) "включены" else "выключены"}",
                    modifier = Modifier.testTag("notifications_status")
                )
                Text(
                    text = "• Автосохранение: ${if (autoBackupEnabled) "включено" else "выключено"}",
                    modifier = Modifier.testTag("auto_backup_status")
                )
            }
        }
    }
}

@Composable
private fun SettingItem(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    testTag: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )
        
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTag)
        )
    }
}