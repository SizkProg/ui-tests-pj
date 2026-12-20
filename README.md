# Итоговый проект по тестированию сервисов и приложений

Для веб-тестов я выбрал [Books to Scrape](https://books.toscrape.com/). На этом сайте можно проверить каталог и карточки книг без регистрации. В мобильной части проверяю поиск и открытие статей в Wikipedia на Android.

## Что проверяю

| Сценарий | Ожидаемый результат |
| --- | --- |
| Открыть каталог | Вижу заголовок All products и 20 книг |
| Выбрать категорию | Заголовок и первая книга соответствуют разделу Travel, Mystery или Poetry |
| Открыть первую книгу | Название и цена совпадают с данными в каталоге |
| Перейти на вторую страницу и вернуться | Меняются номер страницы и первая книга, после возврата вижу исходную книгу |
| Из карточки перейти по ссылке Travel | Открывается раздел Travel с 11 книгами |
| Найти город в Wikipedia | Первая статья называется Paris или London в зависимости от запроса |
| Очистить поиск | Запрос Berlin исчезает из поля, список результатов скрывается |
| Открыть статью London | В самой статье отображается заголовок London |

Для категорий и городов использую `@DataProvider`. Поэтому из 8 сценариев получается 11 проверок.

## Подготовка

Нужны JDK 17, Maven 3.9 и интернет. Версии Selenium, Appium Java Client и TestNG указаны в [pom.xml](pom.xml). Maven скачает библиотеки при первом запуске.

```bash
git clone https://github.com/SizkProg/ui-tests-pj.git
cd ui-tests-pj
java -version
mvn -version
```

## Веб-тесты

Установите Google Chrome. ChromeDriver подберёт Selenium Manager. По умолчанию запускаются только веб-тесты.

```bash
mvn test
```

Чтобы запустить Chrome без окна, выполните `mvn test -Dheadless=true`.

## Мобильные тесты

1. Установите Node.js 24 и Android Studio. Через SDK Manager установите Android SDK Platform-Tools, Build-Tools и Android Emulator. Укажите пути к JDK и Android SDK в `JAVA_HOME` и `ANDROID_HOME`, добавьте папку `platform-tools` в `PATH`.
2. В Device Manager создайте Pixel 4 с Android 11 (API 30, x86_64). Запустите эмулятор с английским интерфейсом и проверьте, что `adb devices` показывает статус `device`.
3. Скачайте [Wikipedia 2.7.50549 из архива Wikimedia](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50549-r-2025-09-17.apk). Из папки с APK выполните `adb install wikipedia-2.7.50549-r-2025-09-17.apk`. Тесты работают с уже установленным приложением. Язык поиска должен быть English.
4. Установите Appium и драйвер UiAutomator2. Первые две команды нужны один раз, последняя запускает сервер.

```bash
npm install -g appium@3.9.1
appium driver install uiautomator2@6.9.3
appium --address 127.0.0.1
```

5. Оставьте сервер запущенным. Во втором терминале из корня проекта выполните команду

```bash
mvn test -Dgroups=mobile
```

Если подключено несколько устройств, передайте идентификатор из `adb devices`, например `mvn test -Dgroups=mobile -Dudid=emulator-5554`. Используйте тестовое устройство. Приложение перезапускается перед каждой проверкой, история поиска сохраняется.

## Где что лежит

- [pages](src/test/java/pages) — локаторы, действия и ожидания WebDriverWait.
- [tests](src/test/java/tests) — сценарии, проверки TestNG и запуск драйверов.
- [config.properties](src/test/resources/config.properties) — URL сайта и Appium, параметры приложения и время ожидания в секундах. Значения можно переопределить из командной строки, например `-Dtimeout=30`.

## Результаты

После запуска откройте `target/surefire-reports/index.html`. В [GitHub Actions](https://github.com/SizkProg/ui-tests-pj/actions/workflows/tests.yml) обе группы запускаются отдельно при отправке изменений в main. Чтобы посмотреть отчёты, откройте запуск и скачайте `web-report` и `mobile-report` в разделе Artifacts.

Локально проверил веб-тесты на Windows 11 в Chrome 159 в режиме headless. В [этом запуске GitHub Actions](https://github.com/SizkProg/ui-tests-pj/actions/runs/50642930508) веб-тесты выполнялись на Ubuntu в Chrome, мобильные — на эмуляторе Pixel 4 с Android 11 и Wikipedia 2.7.50549.

В отчёте Maven первая строка относится к веб-тестам, вторая — к мобильным.

```text
Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
```
