package com.example.broadcastreceiverdemo.receivers

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast

class BatteryReceiver : BroadcastReceiver() {
    
    override fun onReceive(context: Context?, intent: Intent?) {
        when (intent?.action) {
            Intent.ACTION_BATTERY_LOW -> {
                Log.d("BatteryReceiver", "Battery low")
                
                context?.let {
                    Toast.makeText(
                        it,
                        "⚠️ Батарея разряжена!",
                        Toast.LENGTH_LONG
                    ).show()
                    
                    // В реальном приложении можно:
                    // - Остановить энергоемкие операции
                    // - Уведомить пользователя
                    // - Сохранить важные данные
                }
            }
            Intent.ACTION_BATTERY_OKAY -> {
                Log.d("BatteryReceiver", "Battery okay")
                
                context?.let {
                    Toast.makeText(
                        it,
                        "✅ Уровень батареи в норме",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}