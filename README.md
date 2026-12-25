# Playlist Maker — sprint 09
Интеграционный комплект на основе sprint08. Room 2.6.1, DataStore 1.1.1, Koin, Retrofit, Coil.

1. Создать ветку feature/sprint-09 от актуальной main.
2. Удалить старые DatabaseMock.kt, Storage.kt, data/dto/TrackDto.kt. Перенести app/src/main, объединить strings.xml и manifest-activities.xml с существующими файлами. Сохранить свою почту.
3. Добавить зависимости из gradle-dependency.txt, подключить org.jetbrains.kotlin.kapt той же версии, что Kotlin. Если проект уже использует KSP для Room, использовать ksp вместо kapt, не оба.
4. Gradle Sync, gradlew clean assembleDebug. Проверить на устройстве.
5. Проверить создание плейлистов, добавление одного трека в два плейлиста, отсутствие дублей, заполненное сердце после повторного открытия, историю из 1 и 11 запросов, запрос с запятой, очистку истории, перезапуск процесса.
6. Commit, push, PR в main, merge после проверки.

База создаётся пустой, старые временные моки не мигрируют. Тёмная тема не реализована (необязательная задача). Полный Gradle-проект и Android SDK отсутствуют, сборка и тестирование Room на Android не выполнены.
