# Playlist Maker — промежуточное ревью

Kotlin, Compose, MVVM, Koin. Поиск по локальному Storage (8 треков), задержка 3 секунды.

## Интеграция
Это комплект исходников, не автономный Gradle-проект. Используйте существующий проект Android Studio с namespace com.example.playlistmaker (или адаптируйте пакеты и R). Удалите старые одноимённые Kotlin-файлы из корневого пакета после переноса в новые пакеты data/domain/ui. Сохраните собственные ресурсы и настройки Gradle. Добавьте недостающие зависимости из gradle-dependency.txt. Сохраните MainActivity и MyApplication в манифесте (см. manifest-activities.xml). Укажите собственную почту в pm_support_email.

Рекомендуемая среда: Android Studio с поддержкой Kotlin 2.x, JDK 17 для AGP 8.x. Фактические версии Android Studio, AGP, Kotlin, minSdk и compileSdk необходимо указать по вашему исходному проекту; они не предоставлены.

## Сборка
Gradle Sync, затем `./gradlew assembleDebug` (Windows: `gradlew.bat assembleDebug`). Запустите на эмуляторе или устройстве. Проверьте Beatles (8), Girl (1), неизвестный запрос (0), очистку при загрузке, детали и внешние Intent.

## Ограничения
Сеть эмулируется. Тёмная тема и экраны избранного/плейлистов не входят в текущие обязательные задачи. Сборка Android не проверена. См. REVIEW.md.
