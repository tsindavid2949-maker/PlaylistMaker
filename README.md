# Playlist Maker — практическое задание

Комплект исходников для существующего проекта Android Studio с Kotlin и Jetpack Compose (Material 3). Это не отдельный Gradle-проект: файлы сборки, тема и остальные настройки вашего проекта сохраняются.

## Подготовка

В терминале Android Studio убедитесь, что нет незакоммиченных изменений (`git status`), затем:

```bash
git checkout main
git pull origin main
git checkout -b feature/sprint-03
```

03 — пример номера спринта; при необходимости замените на фактический.

## Как подключить

1. Проверьте `namespace` в `app/build.gradle.kts` и пакет в существующем `MainActivity.kt`. В примере оба равны `com.example.playlistmaker`. Если отличаются, используйте свой пакет и соответствующий каталог; при отличии namespace от пакета импортируйте `R` из namespace и укажите полные имена Activity в манифесте.
2. Скопируйте файлы из `app/src/main/java/com/example/playlistmaker/` в каталог исходников своего пакета. Замените существующий MainActivity, не создавая второй одноимённый класс.
3. Скопируйте пять файлов `app/src/main/res/drawable/` и файл `app/src/main/res/values/pm_strings.xml` в одноимённые каталоги проекта.
4. Обновите существующий `app/src/main/AndroidManifest.xml` по `manifest-activities.xml`: добавьте SearchActivity и SettingsActivity внутрь application, оставьте ровно одну регистрацию MainActivity с MAIN/LAUNCHER. Не заменяйте атрибуты application и прочие существующие записи.
5. Проект должен содержать зависимости Activity Compose (версия не ниже 1.8.0), Compose Foundation, Compose UI и Material 3. В стандартном шаблоне Empty Activity (Compose) они обычно уже подключены. Используйте версии и BOM из своего проекта; не добавляйте отдельные версии поверх них.
6. Выполните Gradle Sync и запустите приложение через Run.

## Задача 1 — промежуточный вариант

Чтобы проверить первый этап, временно используйте `task-1/MainActivity.kt` вместо одноимённого файла из `app/`. На этом этапе достаточно зарегистрировать MainActivity. Все четыре кнопки выводят Toast. После проверки можно создать промежуточный коммит.

## Задача 2 — итоговый вариант

Верните MainActivity из `app/`, добавьте остальные Activity и PlaceholderScreen, если ещё не добавили, и зарегистрируйте их в манифесте. Поиск и Настройки открывают отдельные экраны. Плейлисты и Избранное пока выводят Toast, поскольку задание не требует создания их экранов. Системная кнопка Назад возвращает на главный экран.

## Самопроверка

- [ ] Сборка `./gradlew assembleDebug` успешна (PowerShell: `./gradlew.bat assembleDebug`).
- [ ] Приложение запускается с MainActivity.
- [ ] Синяя шапка, белая панель, четыре строки меню с иконками и стрелками.
- [ ] В первом варианте каждая строка вызывает корректный Toast.
- [ ] В итоговом варианте Поиск открывает SearchActivity без Toast.
- [ ] Настройки открывают SettingsActivity без Toast.
- [ ] Плейлисты и Избранное выводят Toast.
- [ ] Системная кнопка Назад возвращает на главный экран.
- [ ] В Git diff отсутствуют лишние файлы.

## Git после проверки

```bash
git status
git add app/src/main
git diff --cached --stat
git commit -m "Implement main screen and navigation"
git push -u origin feature/sprint-03
```

На GitHub откройте PR из feature/sprint-03 в main, просмотрите Files changed и выполните Merge pull request. Затем локально:

```bash
git checkout main
git pull origin main
```

## Ограничения проверки

Исходный проект пользователя и его Gradle-конфигурация не предоставлены. В среде подготовки нет Android SDK и Gradle, поэтому сборка APK и запуск на эмуляторе не выполнялись. Размеры и цвета подобраны по предоставленному изображению, а не по недоступным точным параметрам Figma. XML и соответствие ссылок на ресурсы проверены статически.
