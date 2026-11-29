# Менеджер задач (Java, фреймворк Spring)

[![hexlet-check](https://github.com/spiri4/java-project-99/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/spiri4/java-project-99/actions)
[![CI](https://github.com/spiri4/java-project-99/actions/workflows/main.yml/badge.svg)](https://github.com/spiri4/java-project-99/actions/workflows/main.yml)


Учебный проект Хекслета: https://ru.hexlet.io/programs/java
Как это должно работать: https://files.hexlet.app/a/xg6yxv

## Стек

- Java

## Требования

* Java 21 
* Gradle (в проект включён Gradle Wrapper, отдельная установка не требуется)
* Make

## Локальный запуск

1. Клонируйте репозиторий и перейдите в директорию проекта:
   ```bash
   git clone https://github.com/spiri4/java-project-99.git
   cd java-project-99
   ```

2. Соберите приложение (установка зависимостей и подготовка дистрибутива):
   ```bash
   make setup
   ```

3. Запустите приложение:
   ```bash
   make start
   ```
   *(Для запуска в режиме разработки без предварительной сборки можно использовать `make boot`)*

4. После запуска приложение будет доступно по адресу `http://localhost:8080`. Для проверки работы откройте в браузере или выполните запрос:
   ```bash
   curl http://localhost:8080/welcome
   ```

## Проверка кода и тесты

* Запуск линтера (Checkstyle):
  ```bash
  make lint
  ```
* Запуск тестов:
  ```bash
  make test
  ```

## Использование

<!-- Добавьте примеры запуска и запись asciinema — именно это смотрит работодатель -->

---

<details>
<summary>Автоматические тесты Хекслета</summary>

Тесты запускаются на каждый коммит. За запуск отвечает файл `.github/workflows/hexlet-check.yml` — не удаляйте и не переименовывайте ни его, ни репозиторий.

</details>

