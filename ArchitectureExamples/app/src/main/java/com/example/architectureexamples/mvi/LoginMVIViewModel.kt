package com.example.architectureexamples.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

// ViewModel для MVI архитектуры
class LoginMVIViewModel : ViewModel() {
    
    private val reducer = LoginReducer()
    private val actionProcessor = LoginActionProcessor()
    
    // Канал для Intent-ов от UI
    private val intentChannel = Channel<LoginIntent>(Channel.UNLIMITED)
    
    // Канал для Effect-ов (одноразовые события)
    private val effectChannel = Channel<LoginEffect>(Channel.UNLIMITED)
    
    // Поток состояний
    val state: StateFlow<LoginState> = intentChannel
        .receiveAsFlow()
        .scan(LoginState()) { currentState, intent ->
            // Синхронные изменения состояния
            val newState = reducer.reduce(currentState, intent)
            
            // Запускаем асинхронную обработку если нужно
            if (intent is LoginIntent.LoginClicked && newState.canLogin) {
                processAsyncAction(newState, intent)
            }
            
            newState
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = LoginState()
        )
    
    // Поток эффектов для UI
    val effects: Flow<LoginEffect> = effectChannel.receiveAsFlow()
    
    // Метод для отправки Intent-ов от UI
    fun processIntent(intent: LoginIntent) {
        viewModelScope.launch {
            intentChannel.send(intent)
        }
    }
    
    // Приватный метод для обработки асинхронных операций
    private fun processAsyncAction(state: LoginState, intent: LoginIntent) {
        viewModelScope.launch {
            val (newState, effect) = actionProcessor.processAction(state, intent)
            
            // Отправляем новое состояние через синхронный intent
            intentChannel.send(LoginIntent.ClearErrors) // Dummy intent для обновления состояния
            
            // Имитируем обновление состояния через результат async операции
            val resultIntent = when {
                newState.isLoginSuccessful -> LoginIntent.ClearErrors // В реальности был бы LoginSuccess intent
                newState.loginError != null -> LoginIntent.ClearErrors // LoginFailure intent
                else -> LoginIntent.ClearErrors
            }
            
            // Отправляем эффект если есть
            effect?.let { effectChannel.send(it) }
        }
    }
    
    override fun onCleared() {
        super.onCleared()
        intentChannel.close()
        effectChannel.close()
    }
}