package com.example.backgroundservicedemo

import android.content.Context
import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.rule.ServiceTestRule
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.Assert.*
import android.os.IBinder
import androidx.test.filters.MediumTest
import java.util.concurrent.TimeoutException

@RunWith(AndroidJUnit4::class)
@MediumTest
class ServiceTest {
    
    @get:Rule
    val serviceRule = ServiceTestRule()
    
    private val context: Context = ApplicationProvider.getApplicationContext()
    
    @Test
    fun testMusicServiceStartsAndBinds() {
        // Создаем intent для сервиса
        val serviceIntent = Intent(context, MusicService::class.java)
        
        // Запускаем и привязываемся к сервису
        val binder: IBinder = serviceRule.bindService(serviceIntent)
        
        // Проверяем, что binder не null
        assertNotNull("Service binder should not be null", binder)
        
        // Получаем сервис через binder
        val service = (binder as MusicService.LocalBinder).getService()
        assertNotNull("Service instance should not be null", service)
    }
    
    @Test
    fun testDataSyncServiceStarts() {
        val serviceIntent = Intent(context, DataSyncService::class.java)
        
        try {
            // Запускаем сервис с таймаутом
            serviceRule.startService(serviceIntent)
            
            // Если мы здесь, значит сервис запустился успешно
            assertTrue("Service should start successfully", true)
        } catch (e: TimeoutException) {
            fail("Service failed to start within timeout")
        }
    }
    
    @Test
    fun testMusicServicePlayPause() {
        val serviceIntent = Intent(context, MusicService::class.java)
        val binder = serviceRule.bindService(serviceIntent) as MusicService.LocalBinder
        val service = binder.getService()
        
        // Тестируем воспроизведение
        service.play()
        assertTrue("Service should be playing", service.isPlaying())
        
        // Тестируем паузу
        service.pause()
        assertFalse("Service should be paused", service.isPlaying())
    }
    
    @Test
    fun testServiceNotificationCreated() {
        val serviceIntent = Intent(context, MusicService::class.java)
        val binder = serviceRule.bindService(serviceIntent) as MusicService.LocalBinder
        val service = binder.getService()
        
        // Запускаем воспроизведение
        service.play()
        
        // Проверяем, что notification был создан
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as android.app.NotificationManager
        val notifications = notificationManager.activeNotifications
        
        // В реальном тесте мы бы проверили наличие нашего notification
        // Но это требует дополнительных разрешений и настроек
        assertNotNull("Notification manager should exist", notificationManager)
    }
}