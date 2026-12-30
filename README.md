# Book

Android-застосунок для ведення каталогу книг на Kotlin та Jetpack Compose.

## Можливості

- список книг і екран окремої книги;
- додавання, редагування та видалення (з підтвердженням);
- позначка «прочитано»;
- локальне зберігання: каталог не зникає після перезапуску.

## Технології

Kotlin, Jetpack Compose (Material 3), Navigation 3, kotlinx.serialization, SharedPreferences.

## Структура

| Пакет | Відповідальність |
|---|---|
| `model` | сутність `Book` та операції над каталогом |
| `data` | збереження каталогу |
| `screens`, `components` | інтерфейс |
| `navigation` | маршрути |

## Запуск

Відкрийте проєкт в Android Studio та запустіть на емуляторі (Android 7.0+), або виконайте:

```bash
./gradlew testDebugUnitTest assembleDebug
```

Готовий APK також збирається в GitHub Actions.

## Автор

Krivokorytov Oleksandr, група 6.1214-p2
