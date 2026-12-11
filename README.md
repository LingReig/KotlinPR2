# Практические задания модуля 2

Проект содержит задания 1–10 по Kotlin и Jetpack Compose. Откройте папку `Проект_Модуль_2` в Android Studio, дождитесь синхронизации Gradle и запустите конфигурацию `app` на эмуляторе. На главном экране есть выбор задания. Экран задания 9 открывает трекер воды, для которого написаны UI-тесты.

## Где находится код

- `app/src/main/java/com/example/module2tasks/MainActivity.kt` — все экраны и логика заданий.
- `app/src/main/res/values/strings.xml` — строковый ресурс задания 3.
- `app/src/main/res/drawable/circle.xml` и `star.xml` — векторные ресурсы заданий 6–7.
- `app/src/androidTest/java/com/example/module2tasks/WaterTrackerTest.kt` — три теста задания 9.
- `screenshots` — кадры, снятые с эмулятора через adb без курсора мыши.

## Проверка

Сборка приложения: `gradlew.bat :app:assembleDebug`

Запуск тестов на подключённом эмуляторе: `gradlew.bat :app:connectedDebugAndroidTest`

Для проекта требуется Android SDK 37 и Gradle 9.3.1. Gradle Wrapper скачает нужную версию при первом запуске. Из-за кириллицы в пути рабочего каталога в `gradle.properties` задано `android.overridePathCheck=true`.

Можно сразу открыть нужный экран через параметр запуска `task`: 1, 11 (вариант `null`), 2–10, 71 (один контакт), 72 (список контактов), 73 (контакт и звезда). На обычном запуске открывается меню.
