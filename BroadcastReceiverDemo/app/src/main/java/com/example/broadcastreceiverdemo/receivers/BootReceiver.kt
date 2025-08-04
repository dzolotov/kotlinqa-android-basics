package com.example.broadcastreceiverdemo.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast

class BootReceiver : BroadcastReceiver() {
    
    override fun onReceive(context: Context?, intent: Intent?) {
        when (intent?.action) {
            Intent.ACTION_BOOT_COMPLETED -> {
                Log.d("BootReceiver", "Device boot completed")
                
                context?.let {
                    Toast.makeText(
                        it,
                        "BroadcastReceiver Demo: Система загружена!",
                        Toast.LENGTH_LONG
                    ).show()
                    
                    // В реальном приложении здесь можно:
                    // - Запустить фоновые сервисы
                    // - Восстановить состояние приложения
                    // - Запланировать периодические задачи
                }
            }
            "android.intent.action.QUICKBOOT_POWERON" -> {
                // Для некоторых устройств (например, HTC)
                Log.d("BootReceiver", "Quick boot completed")
            }
        }
    }
}