# Менеджер задач (Java, фреймворк Spring)

[![hexlet-check](https://github.com/spiri4/java-project-99/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/spiri4/java-project-99/actions)
[![CI](https://github.com/spiri4/java-project-99/actions/workflows/main.yml/badge.svg)](https://github.com/spiri4/java-project-99/actions/workflows/main.yml)


## О проекте

Task Manager – система управления задачами, подобная http://www.redmine.org/. Она позволяет ставить задачи, назначать исполнителей и менять их статусы.
Для работы с системой требуется регистрация и аутентификация. Используйте: логин - hexlet@example.com и пароль - qwerty для авторизации.

## Требования

* Java 21+
* Gradle 9+ (в проект включён Gradle Wrapper, отдельная установка не требуется)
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
## Деплой

Рабочее приложение доступно по адресу: [https://<ВАШЕ-ПРИЛОЖЕНИЕ>://](https://<ВАШЕ-ПРИЛОЖЕНИЕ>://)

### Запуск в Docker локально

1. Соберите Docker-образ:
   ```bash
   docker build -t task-manager .
   ```

2. Запустите контейнер:
   ```bash
   docker run -p 8080:8080 task-manager
   ```

### Деплой на Render.com

1. Зарегистрируйтесь или войдите на [Render.com](https://render.com) и нажмите **New +** → **Web Service**.
2. Подключите ваш GitHub-репозиторий с проектом.
3. В настройках сервиса выберите:
   * **Runtime:** `Docker`
   * **Branch:** `main`
   * **Instance Type:** `Free`
4. Нажмите **Deploy Web Service**. Render автоматически соберёт образ по `Dockerfile` из корня репозитория и запустит приложение.

## Использование

<!-- Добавьте примеры запуска и запись asciinema — именно это смотрит работодатель -->

---

<details>
<summary>Автоматические тесты Хекслета</summary>

Тесты запускаются на каждый коммит. За запуск отвечает файл `.github/workflows/hexlet-check.yml` — не удаляйте и не переименовывайте ни его, ни репозиторий.

</details>

