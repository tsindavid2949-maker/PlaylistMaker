# Playlist Maker — следующий спринт

Комплект исходников на основе архива предыдущего спринта. Содержит главный экран без изменения его вёрстки, новый экран поиска, настройки и навигацию в одной Activity. Это обновление существующего проекта, а не самостоятельный Gradle-проект.

## 1. Git

Проверьте, что предыдущий спринт влит в main и рабочая копия чистая (`git status`). В терминале Android Studio:

```bash
git checkout main
git pull origin main
git checkout -b feature/sprint-04
```

04 — предполагаемый номер, следующий за 03 из предыдущего комплекта. При необходимости замените его на фактический номер спринта.

## 2. Подключение файлов

1. Проверьте `namespace` в `app/build.gradle.kts` и `package` существующего MainActivity. В комплекте используется `com.example.playlistmaker`. Если у вас другой пакет, поменяйте `package` во всех шести Kotlin-файлах, разместите их в соответствующем каталоге; при отличии namespace от package импортируйте `R` из namespace.
2. Скопируйте шесть Kotlin-файлов из `app/src/main/java/com/example/playlistmaker/` в исходники своего проекта, заменив старый `MainActivity.kt`. Удалите старые `SearchActivity.kt`, `SettingsActivity.kt` и `PlaceholderScreen.kt`: они заменены composable-экранами. Если MainScreen уже находится в отдельном файле, замените его вместо создания дубликата.
3. Скопируйте девять файлов из `app/src/main/res/drawable/` в каталог drawable.
4. **Не перезаписывайте** существующий `res/values/strings.xml` целиком. Перенесите в него все элементы `<string>` из `app/src/main/res/values/strings.xml` комплекта, сохранив существующие ресурсы, например `app_name`. Если одноимённая строка уже имеется, обновите её, не создавая вторую. Удалите старый `pm_strings.xml` после переноса его строк, чтобы не было дублирующихся ресурсов.
5. В `strings.xml` замените `student@example.com` в `pm_support_email` на собственный адрес. В `pm_share_text` сейчас находится ссылка на курс Android-разработчика Яндекс Практикума (публичной ссылки на само приложение не предоставлено); при появлении ссылки на приложение замените её.
6. В существующем `AndroidManifest.xml` удалите только регистрации SearchActivity и SettingsActivity. Оставьте одну MainActivity с MAIN/LAUNCHER и добавьте `android:windowSoftInputMode="adjustResize"` в её тег. Сохраните имеющиеся тему, иконку, label и остальные атрибуты приложения. Образец находится в `manifest-activities.xml`.
7. Добавьте зависимость Navigation Compose в `app/build.gradle.kts` внутри `dependencies`, если она ещё отсутствует. Пример для compileSdk 34 или выше:

```kotlin
implementation("androidx.navigation:navigation-compose:2.8.9")
```

Если проект уже использует Navigation Compose, оставьте совместимую версию. Если используете version catalog, добавьте соответствующую библиотеку в `gradle/libs.versions.toml` и `implementation(libs....)` вместо прямой записи. Используйте существующие версии Kotlin, Compose BOM, Material 3, Activity Compose (>= 1.8.0) и Core. Убедитесь, что compileSdk и AGP соответствуют требованиям всех зависимостей.

8. Нажмите Sync Now. Затем выполните сборку и запустите приложение:

```powershell
.\gradlew.bat assembleDebug
```

Для macOS/Linux: `./gradlew assembleDebug`.

## 3. Реализация

- MainActivity — единственная Activity, создаёт rememberNavController() и вызывает PlaylistHost.
- MainScreen — главный экран предыдущего спринта, сохранён без изменения вёрстки.
- PlaylistHost — enum PlaylistScreen, NavHost, маршруты main/search/settings, методы navigate/popBackStack. Используется NavHostController, наследник NavController, поскольку NavHost требует именно этот тип. Плейлисты и Избранное сохраняют Toast из предыдущего спринта.
- SearchScreen — BasicTextField, rememberSaveable, placeholder «Поиск», лупа без действия, крестик при непустом запросе. Очистка возвращает placeholder; результатов поиска нет.
- SettingsScreen — переключатель тёмной темы меняет только собственное визуальное состояние, общая тема приложения пока не переключается. ACTION_SEND + chooser открывает системный диалог шеринга; ACTION_SENDTO + mailto открывает почтовый клиент с адресом, темой и телом; ACTION_VIEW открывает оферту Яндекс Практикума. Отсутствие подходящего обработчика не приводит к падению: показывается Toast. Все пользовательские тексты и URL хранятся в strings.xml, нужные значения получаются через stringResource.
- ScreenComponents — общий заголовок со стрелкой назад и системными отступами для поиска и настроек.

## 4. Чек-лист на устройстве

- [ ] Сборка проходит, приложение запускается на главном экране.
- [ ] Главный экран сохранён; Плейлисты и Избранное по-прежнему выводят Toast.
- [ ] Поиск и Настройки открываются без Toast, только через PlaylistHost.
- [ ] Стрелка и системный Back возвращают на главный экран.
- [ ] В пустой строке виден placeholder «Поиск» и лупа.
- [ ] Ввод кириллицы и латиницы работает; крестик появляется после ввода и очищает поле.
- [ ] После очистки виден placeholder; крестик скрывается.
- [ ] Поворот экрана сохраняет введённый запрос.
- [ ] Нажатие на лупу не запускает поиск.
- [ ] В настройках отображаются тёмная тема и три обязательных пункта.
- [ ] «Поделиться приложением» открывает системное меню шеринга.
- [ ] «Написать разработчикам» открывает письмо с вашим реальным email, указанными темой и текстом.
- [ ] «Пользовательское соглашение» открывает оферту в браузере.
- [ ] Все строки в strings.xml, лишних Activity и дублирующихся ресурсов нет.

## 5. Завершение

После успешной сборки и ручной проверки:

```bash
git status
git add app/src/main app/build.gradle.kts
# Если менялся version catalog, добавьте gradle/libs.versions.toml отдельно.
git diff --cached --stat
git diff --cached
git commit -m "Implement search, settings and Compose navigation"
git push -u origin feature/sprint-04
```

На GitHub создайте PR в main, проверьте Files changed, выполните Merge pull request. Затем `git checkout main` и `git pull origin main`.

## Ограничения

Вёрстка новых экранов приближена к типичному макету Playlist Maker; точные параметры Figma недоступны. Архив предыдущего спринта был доступен, но исходный Gradle-проект и email студента не предоставлены. В среде подготовки отсутствуют Android SDK и Gradle, поэтому APK не собран и проверка на устройстве не выполнялась. Git-операции не выполнялись в вашем репозитории. Статические проверки исходников описаны в STATIC_CHECKS.txt.
