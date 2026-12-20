[![Telegram](https://img.shields.io/badge/Telegram-%40qa_w_a_y-blue)](https://t.me/qa_w_a_y)
[![YouTube](https://img.shields.io/badge/YouTube-%40qaway_auto-blue)](https://youtube.com/c/QAWayAuto)
[![Web](https://img.shields.io/badge/Web-qaway.ru-blue)](https://qaway.ru/)

# Автоматизация тестирования c Java и TestNG

Код к курсу [«Автоматизация тестирования c Java и TestNG»](https://stepik.org/course/120178) на Stepik.

Версии: JDK 21, TestNG 7.12.0, Maven, maven-surefire-plugin 3.5.6
(почему не 3.6+ - в уроке 1.4: с версии 3.6.0 surefire не поддерживает suiteXmlFiles для TestNG).

## Как запустить

1. Откройте папку проекта в IntelliJ IDEA (File → Open), проект подхватится как Maven-проект.
2. Запустите любой тестовый класс или testng.xml: правой кнопкой → Run.
3. Или из терминала:

```bash
mvn test
```

Команда запускает корневой `testng.xml` - все тесты курса, которые должны проходить.

Отдельный набор из урока:

```bash
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/lesson3_3/3-two-tests.xml
```

## Как устроен проект

- `src/main/java/ru/qaway/testng/Triangle.java` - тестируемое приложение.
- `src/main/java/ru/qaway/testng/User.java`, `UserRepository.java` - справочник пользователей для урока 6.3 (assertNull и assertNotNull).
- `src/test/java/ru/qaway/testng/lessonX_Y` - код урока X.Y. Если класс в уроке меняется по шагам,
  каждый шаг лежит в отдельном классе: `Step1...`, `Step2...`, а итоговый вариант называется так же, как в уроке.
- `.../lessonX_Y/faildemo` - примеры, которые падают специально, чтобы показать сообщение об ошибке.
- `.../lessonX_Y/traps` - ловушки из уроков. Запускайте их по одному классу.
- `src/test/resources/lessonX_Y` - файлы testng.xml к уроку.

Пакеты `faildemo` и `traps` не входят в корневой `testng.xml`, поэтому `mvn test` остаётся зелёным.

## Уроки

| Урок | Тема | Код | testng.xml |
|---|---|---|---|
| 1.2 | Что такое TestNG | [lesson1_2](src/test/java/ru/qaway/testng/lesson1_2) | |
| 1.3 | @Test. Основные атрибуты | [lesson1_3](src/test/java/ru/qaway/testng/lesson1_3) | |
| 1.4 | Практика. Первый автотест | [lesson1_4](src/test/java/ru/qaway/testng/lesson1_4) | |
| 2.2 | Группы и зависимости | [lesson2_2](src/test/java/ru/qaway/testng/lesson2_2) | |
| 2.3 | Практика. Автотесты с зависимостями | [lesson2_3](src/test/java/ru/qaway/testng/lesson2_3) | |
| 3.2 | Структура testng.xml | | [lesson3_2](src/test/resources/lesson3_2) |
| 3.3 | Практика. Базовый вариант testng.xml | [lesson3_3](src/test/java/ru/qaway/testng/lesson3_3) | [lesson3_3](src/test/resources/lesson3_3) |
| 3.4 | Параллельный запуск тестов | [lesson3_4](src/test/java/ru/qaway/testng/lesson3_4) | [lesson3_4](src/test/resources/lesson3_4) |
| 4.2 | Параметризация с @Parameters | [lesson4_2](src/test/java/ru/qaway/testng/lesson4_2) | [lesson4_2](src/test/resources/lesson4_2) |
| 4.3 | Практика. Автотесты с параметрами | [lesson4_3](src/test/java/ru/qaway/testng/lesson4_3) | [lesson4_3](src/test/resources/lesson4_3) |
| 4.4 | Провайдеры данных | [lesson4_4](src/test/java/ru/qaway/testng/lesson4_4) | [lesson4_4](src/test/resources/lesson4_4) |
| 4.5 | Практика. Провайдеры данных | [lesson4_5](src/test/java/ru/qaway/testng/lesson4_5) | |
| 5.2 | Аннотации жизненного цикла | [lesson5_2](src/test/java/ru/qaway/testng/lesson5_2) | [lesson5_2](src/test/resources/lesson5_2) |
| 5.3 | Практика. Аннотации жизненного цикла | [lesson5_3](src/test/java/ru/qaway/testng/lesson5_3) | [lesson5_3](src/test/resources/lesson5_3) |
| 5.4 | Практика. Наследование аннотаций | [lesson5_4](src/test/java/ru/qaway/testng/lesson5_4) | [lesson5_4](src/test/resources/lesson5_4) |
| 5.5 | @BeforeGroups и @AfterGroups | [lesson5_5](src/test/java/ru/qaway/testng/lesson5_5) | [lesson5_5](src/test/resources/lesson5_5) |
| 6.1 | assertEquals() и assertNotEquals() | [lesson6_1](src/test/java/ru/qaway/testng/lesson6_1) | |
| 6.2 | assertTrue() и assertFalse() | [lesson6_2](src/test/java/ru/qaway/testng/lesson6_2) | |
| 6.3 | assertNull() и assertNotNull() | [lesson6_3](src/test/java/ru/qaway/testng/lesson6_3) | |
| 6.4 | assertSame() и assertNotSame() | [lesson6_4](src/test/java/ru/qaway/testng/lesson6_4) | |
| 6.5 | Коллекции, дробные числа и Assert.fail() | [lesson6_5](src/test/java/ru/qaway/testng/lesson6_5) | |
| 6.6 | Мягкие проверки: SoftAssert | [lesson6_6](src/test/java/ru/qaway/testng/lesson6_6) | |
| 7.2 | Обработка исключений | [lesson7_2](src/test/java/ru/qaway/testng/lesson7_2) | |
| 7.3 | Практика. Автотесты с обработкой исключений | [lesson7_3](src/test/java/ru/qaway/testng/lesson7_3) | |
| 7.4 | Ограничение времени: timeOut | [lesson7_4](src/test/java/ru/qaway/testng/lesson7_4) | [lesson7_4](src/test/resources/lesson7_4) |
