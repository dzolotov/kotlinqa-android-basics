package com.example.backgroundservicedemo

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
import java.io.File

class CleanupWorker(
    context: Context,
    params: WorkerParameters
) : Worker(context, params) {
    
    override fun doWork(): Result {
        return try {
            // Очистка временных файлов
            cleanupTempFiles()
            
            // Очистка старого кэша
            cleanupOldCache()
            
            Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure()
        }
    }
    
    private fun cleanupTempFiles() {
        val tempDir = File(applicationContext.cacheDir, "temp")
        if (tempDir.exists()) {
            tempDir.listFiles()?.forEach { file ->
                if (file.lastModified() < System.currentTimeMillis() - 24 * 60 * 60 * 1000) {
                    file.delete()
                }
            }
        }
    }
    
    private fun cleanupOldCache() {
        val cacheDir = applicationContext.cacheDir
        val maxCacheSize = 50 * 1024 * 1024 // 50 MB
        
        var currentSize = calculateDirSize(cacheDir)
        
        if (currentSize > maxCacheSize) {
            // Удаляем старые файлы пока не достигнем нужного размера
            val files = cacheDir.listFiles()?.sortedBy { it.lastModified() } ?: return
            
            for (file in files) {
                if (currentSize <= maxCacheSize) break
                
                val fileSize = file.length()
                if (file.delete()) {
                    currentSize -= fileSize
                }
            }
        }
    }
    
    private fun calculateDirSize(dir: File): Long {
        var size = 0L
        dir.listFiles()?.forEach { file ->
            size += if (file.isDirectory) {
                calculateDirSize(file)
            } else {
                file.length()
            }
        }
        return size
    }
}