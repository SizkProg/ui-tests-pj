# Итоговый проект по тестированию сервисов и приложений

Проверяю каталог [Books to Scrape](https://books.toscrape.com/) в Chrome и поиск статей в Wikipedia на Android. В проекте использую Java 17, Maven, Selenium, Appium и TestNG.

## Веб-тесты

Нужны JDK 17, Maven 3.9 и Google Chrome. Драйвер подбирает Selenium Manager. В корне проекта выполните `mvn test`. Для запуска без окна браузера используйте `mvn test -Dheadless=true`.

Проверяю количество книг на первой странице, выбор разделов Travel, Mystery и Poetry, совпадение названия и цены в карточке, переход на вторую страницу и обратно, возврат из карточки в раздел.

## Мобильные тесты

Проверяю выдачу по запросам Paris и London, очистку запроса Berlin и заголовок открытой статьи London. Для поиска нужен интернет.

1. Установите Node.js 24 и Android Studio с Android SDK, Platform Tools и эмулятором. Задайте JAVA_HOME и ANDROID_HOME, добавьте platform-tools в PATH.
2. Запустите эмулятор Pixel 4 с Android 11 (API 30) и английским интерфейсом. Проверьте подключение командой `adb devices`.
3. Скачайте [Wikipedia 2.7.50549](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50549-r-2025-09-17.apk) и выполните `adb install wikipedia-2.7.50549-r-2025-09-17.apk` из папки с APK.
4. Выполните `npm install -g appium@3.9.1`, затем `appium driver install uiautomator2@6.9.3`.
5. Запустите `appium --address 127.0.0.1`. В другом терминале из корня проекта выполните `mvn test -Dgroups=mobile`.

## Структура

В `src/test/java/pages` лежат классы страниц и экранов, в `src/test/java/tests` — тесты. Данные для категорий и городов передаёт DataProvider. Адреса и время ожидания находятся в `src/test/resources/config.properties`. Параметры можно менять при запуске, например `mvn test -Dgroups=mobile -Dudid=emulator-5554`.

После запуска откройте `target/surefire-reports/index.html`. В GitHub Actions отчёты доступны в разделе Artifacts. На Windows 11 с Chrome 159 в режиме headless прошли 7 веб-проверок.
