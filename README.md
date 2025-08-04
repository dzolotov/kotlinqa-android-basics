# Android Basics - Демо-проекты для вводного занятия

Набор демонстрационных проектов для изучения основ Android разработки и тестирования согласно презентации курса "Kotlin QA Engineer".

## 📁 Структура проектов

### 1. XmlEspressoDemo
**Описание:** Демонстрация классического Android приложения с XML интерфейсом и Espresso тестами.

**Возможности:**
- Форма авторизации с валидацией
- Навигация между Activity
- Сохранение состояния при повороте экрана
- Комплексные Espresso тесты

**Ключевые файлы:**
- `MainActivity.kt` - основная логика авторизации
- `ProfileActivity.kt` - экран профиля пользователя  
- `SettingsActivity.kt` - экран настроек
- `src/androidTest/` - UI тесты с Espresso

**Изучаемые концепции:**
- Activity Lifecycle
- Intent и навигация
- XML layouts
- Espresso тестирование
- ViewMatchers, ViewActions, ViewAssertions

### 2. ComposeDemo
**Описание:** Современное Android приложение на Jetpack Compose с соответствующими UI тестами.

**Возможности:**
- Многоэкранное приложение с навигацией
- Интерактивный счетчик с состоянием
- Форма с валидацией и обратной связью
- Настройки с переключателями

**Ключевые файлы:**
- `ui/navigation/ComposeDemoApp.kt` - навигация приложения
- `ui/screens/` - экраны приложения
- `src/androidTest/` - Compose UI тесты

**Изучаемые концепции:**
- Jetpack Compose
- Declarative UI
- State management
- Compose Navigation
- Compose Testing API (testTag, semantics)

### 3. BackgroundServiceDemo
**Описание:** Демонстрация работы с фоновыми сервисами и уведомлениями.

**Возможности:**
- Foreground Service для загрузки файлов
- Музыкальный сервис с управлением через уведомления
- Обработка разрешений на уведомления
- Демонстрация жизненного цикла сервисов

**Ключевые файлы:**
- `services/DownloadService.kt` - сервис загрузки с прогрессом
- `services/MusicService.kt` - медиа сервис с уведомлениями
- `MainActivity.kt` - управление сервисами

**Изучаемые концепции:**
- Foreground Services
- Notification channels
- Service lifecycle
- Background limitations (Android 8+)
- Runtime permissions

### 4. ContentProviderDemo
**Описание:** Работа с различными источниками данных через Content Providers.

**Возможности:**
- Чтение системных контактов
- Доступ к медиафайлам устройства
- Собственный Content Provider for заметок
- CRUD операции с базой данных

**Ключевые файлы:**
- `providers/NotesProvider.kt` - собственный Content Provider
- `managers/ContactsManager.kt` - работа с контактами
- `database/NotesDatabaseHelper.kt` - SQLite база данных

**Изучаемые концепции:**
- Content Providers
- URI matching
- SQLite database
- ContentResolver
- Dangerous permissions

### 5. BroadcastReceiverDemo
**Описание:** Демонстрация системы широковещательных сообщений Android.

**Возможности:**
- Статические receivers для системных событий
- Динамическая регистрация receivers
- LocalBroadcastManager для внутренних событий
- Обработка событий сети и батареи

**Ключевые файлы:**
- `receivers/BootReceiver.kt` - обработка загрузки системы
- `receivers/NetworkReceiver.kt` - отслеживание сети
- `receivers/BatteryReceiver.kt` - события батареи
- `MainActivity.kt` - динамическая регистрация

**Изучаемые концепции:**
- Static vs Dynamic BroadcastReceivers
- IntentFilters
- System broadcasts
- LocalBroadcastManager
- Background execution limits

### 6. ArchitectureExamples
**Описание:** Примеры реализации одного экрана авторизации в трех архитектурных паттернах.

#### MVP (Model-View-Presenter)
- `mvp/LoginContract.kt` - интерфейсы архитектуры
- `mvp/LoginPresenter.kt` - бизнес-логика
- `mvp/LoginActivity.kt` - UI слой

#### MVVM (Model-View-ViewModel)  
- `mvvm/LoginViewModel.kt` - ViewModel с LiveData
- `mvvm/MVVMLoginActivity.kt` - Activity с наблюдателями

#### MVI (Model-View-Intent)
- `mvi/LoginMVI.kt` - State, Intent, Effect классы
- `mvi/LoginMVIViewModel.kt` - реактивный ViewModel
- `mvi/MVILoginActivity.kt` - Activity с Flow

**Изучаемые концепции:**
- Архитектурные паттерны
- Separation of concerns
- Testability
- State management
- Reactive programming

## 🧪 Тестирование

### Espresso тесты (XmlEspressoDemo)
```kotlin
// Пример базового теста
@Test
fun testSuccessfulLogin() {
    onView(withId(R.id.email_input))
        .perform(typeText("test@example.com"))
    onView(withId(R.id.password_input))
        .perform(typeText("password123"))
    onView(withId(R.id.login_button))
        .perform(click())
    onView(withId(R.id.success_message))
        .check(matches(isDisplayed()))
}
```

### Compose UI тесты (ComposeDemo)
```kotlin
// Пример Compose теста
@Test
fun testCounterIncrement() {
    composeTestRule
        .onNodeWithTag("increment_button")
        .performClick()
    composeTestRule
        .onNodeWithTag("counter_display")
        .assertTextContains("Счетчик: 1")
}
```

## 📋 Тестовые сценарии

### Обязательные для проверки:
1. **Lifecycle тестирование** - поворот экрана, переход в фон
2. **Валидация форм** - пустые поля, некорректные данные
3. **Навигация** - переходы между экранами
4. **Состояние UI** - загрузка, ошибки, успех
5. **Разрешения** - запрос и обработка отказов
6. **Сервисы** - запуск, остановка, уведомления
7. **Архитектуры** - тестирование логики в разных слоях

### Команды для запуска тестов:
```bash
# Запуск всех UI тестов
./gradlew connectedAndroidTest

# Запуск unit тестов
./gradlew test

# Запуск тестов конкретного модуля
./gradlew :XmlEspressoDemo:connectedAndroidTest
```

## 🛠 Настройка окружения

### Требования:
- Android Studio Arctic Fox+
- Android SDK API 21+
- Эмулятор или физическое устройство
- ADB в PATH

### Важные настройки для тестов:
```bash
# Отключение анимаций
adb shell settings put global window_animation_scale 0
adb shell settings put global transition_animation_scale 0
adb shell settings put global animator_duration_scale 0

# Предоставление разрешений для тестов
adb shell pm grant com.example.app android.permission.READ_CONTACTS
adb shell pm grant com.example.app android.permission.POST_NOTIFICATIONS
```

## 📚 Ключевые выводы для тестировщика

1. **Activity Lifecycle** - основной источник багов в Android
2. **Permissions** - критичны для функциональности, нужно тестировать отказы
3. **Services** - могут быть убиты системой, учитывать в тестах
4. **Architecture** - чем лучше архитектура, тем проще тестировать
5. **UI frameworks** - разные подходы к поиску элементов (ID vs TestTag)
6. **Background limitations** - Android 8+ ограничивает фоновую работу

## 🔄 Практические рекомендации

### Для UI тестов:
- Используйте ID/TestTag вместо текста
- Отключайте анимации перед тестами
- Проверяйте состояния загрузки
- Тестируйте поворот экрана

### Для архитектурных тестов:
- MVP: тестируйте Presenter отдельно
- MVVM: мокайте ViewModel в UI тестах
- MVI: тестируйте state transformations

### Для интеграционных тестов:
- Мокайте внешние зависимости
- Используйте тестовые данные
- Проверяйте граничные случаи

Эти проекты покрывают все основные концепции Android разработки, необходимые для понимания специфики мобильного тестирования.