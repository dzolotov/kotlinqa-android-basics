package com.example.backgroundservicedemo

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlinx.coroutines.delay

class DataSyncWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {
    
    override suspend fun doWork(): Result {
        return try {
            // Получаем входные данные
            val syncType = inputData.getString("sync_type") ?: "incremental"
            val userId = inputData.getInt("user_id", -1)
            
            // Выполняем синхронизацию
            performSync(syncType, userId)
            
            Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure()
        }
    }
    
    private suspend fun performSync(syncType: String, userId: Int) {
        // Имитация синхронизации данных
        when (syncType) {
            "full" -> {
                // Полная синхронизация
                delay(5000)
            }
            "incremental" -> {
                // Инкрементальная синхронизация
                delay(2000)
            }
            else -> {
                delay(1000)
            }
        }
        
        // Логирование для тестов
        println("Data sync completed for user $userId with type $syncType")
    }
}