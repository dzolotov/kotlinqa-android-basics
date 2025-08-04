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
fun CounterScreen() {
    var count by remember { mutableIntStateOf(0) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("counter_screen"),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.counter_title, count),
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier
                .testTag("counter_display")
                .padding(bottom = 32.dp)
        )
        
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Button(
                onClick = { count-- },
                modifier = Modifier.testTag("decrement_button"),
                enabled = count > 0
            ) {
                Text(stringResource(R.string.decrement))
            }
            
            Button(
                onClick = { count++ },
                modifier = Modifier.testTag("increment_button")
            ) {
                Text(stringResource(R.string.increment))
            }
        }
        
        Button(
            onClick = { count = 0 },
            modifier = Modifier.testTag("reset_button"),
            enabled = count != 0,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary
            )
        ) {
            Text(stringResource(R.string.reset))
        }
        
        // Демонстрация условного отображения
        if (count >= 10) {
            Card(
                modifier = Modifier
                    .padding(top = 24.dp)
                    .testTag("milestone_card"),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Text(
                    text = "🎉 Вы достигли ${count}!",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}