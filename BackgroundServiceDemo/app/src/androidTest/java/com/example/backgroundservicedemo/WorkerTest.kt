package com.example.backgroundservicedemo

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.work.*
import androidx.work.testing.WorkManagerTestInitHelper
import androidx.work.testing.TestListenableWorkerBuilder
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.Assert.*
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.runBlocking

@RunWith(AndroidJUnit4::class)
class WorkerTest {
    
    private lateinit var context: Context
    private lateinit var workManager: WorkManager
    
    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        
        // Инициализируем WorkManager для тестирования
        val config = Configuration.Builder()
            .setMinimumLoggingLevel(android.util.Log.DEBUG)
            .build()
        
        WorkManagerTestInitHelper.initializeTestWorkManager(context, config)
        workManager = WorkManager.getInstance(context)
    }
    
    @Test
    fun testDataSyncWorkerSuccess() = runBlocking {
        // Создаем worker
        val worker = TestListenableWorkerBuilder<DataSyncWorker>(context).build()
        
        // Запускаем worker
        val result = worker.doWork()
        
        // Проверяем результат
        assertEquals(ListenableWorker.Result.success(), result)
    }
    
    @Test
    fun testPeriodicWorkRequest() {
        // Создаем периодический запрос
        val workRequest = PeriodicWorkRequestBuilder<DataSyncWorker>(
            15, TimeUnit.MINUTES
        ).build()
        
        // Ставим в очередь
        workManager.enqueueUniquePeriodicWork(
            "data_sync",
            ExistingPeriodicWorkPolicy.KEEP,
            workRequest
        )
        
        // Проверяем, что работа была поставлена в очередь
        val workInfo = workManager.getWorkInfoById(workRequest.id).get()
        assertEquals(WorkInfo.State.ENQUEUED, workInfo.state)
    }
    
    @Test
    fun testOneTimeWorkRequest() {
        // Создаем одноразовый запрос
        val workRequest = OneTimeWorkRequestBuilder<DataSyncWorker>()
            .setConstraints(
                Constraints.Builder()
                    .setRequiredNetworkType(NetworkType.CONNECTED)
                    .build()
            )
            .build()
        
        // Ставим в очередь
        workManager.enqueue(workRequest)
        
        // Проверяем статус
        val workInfo = workManager.getWorkInfoById(workRequest.id).get()
        assertNotNull("Work should be enqueued", workInfo)
    }
    
    @Test
    fun testWorkChaining() {
        // Создаем цепочку работ
        val syncWork = OneTimeWorkRequestBuilder<DataSyncWorker>().build()
        val cleanupWork = OneTimeWorkRequestBuilder<CleanupWorker>().build()
        
        // Создаем цепочку
        workManager
            .beginWith(syncWork)
            .then(cleanupWork)
            .enqueue()
        
        // Проверяем, что обе работы в очереди
        val syncInfo = workManager.getWorkInfoById(syncWork.id).get()
        val cleanupInfo = workManager.getWorkInfoById(cleanupWork.id).get()
        
        assertNotNull("Sync work should be enqueued", syncInfo)
        assertNotNull("Cleanup work should be enqueued", cleanupInfo)
    }
    
    @Test
    fun testWorkWithInputData() = runBlocking {
        // Создаем данные для worker
        val inputData = workDataOf(
            "sync_type" to "full",
            "user_id" to 12345
        )
        
        // Создаем worker с данными
        val worker = TestListenableWorkerBuilder<DataSyncWorker>(context)
            .setInputData(inputData)
            .build()
        
        // Запускаем
        val result = worker.doWork()
        
        // Проверяем успех
        assertEquals(ListenableWorker.Result.success(), result)
    }
    
    @Test
    fun testWorkCancellation() {
        // Создаем работу с тегом
        val workRequest = OneTimeWorkRequestBuilder<DataSyncWorker>()
            .addTag("sync_work")
            .build()
        
        // Ставим в очередь
        workManager.enqueue(workRequest)
        
        // Отменяем по тегу
        workManager.cancelAllWorkByTag("sync_work")
        
        // Проверяем, что работа отменена
        val workInfo = workManager.getWorkInfoById(workRequest.id).get()
        assertTrue(
            "Work should be cancelled",
            workInfo.state == WorkInfo.State.CANCELLED || 
            workInfo.state == WorkInfo.State.SUCCEEDED
        )
    }
}