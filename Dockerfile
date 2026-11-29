# Этап 1: Сборка приложения
FROM eclipse-temurin:21-jdk AS builder

WORKDIR /app

# Устанавливаем make (в базовом образе его может не быть)
RUN apt-get update && apt-get install -y make && rm -rf /var/lib/apt/lists/*

# Копируем файлы проекта и выдаём права на gradlew
COPY . .
RUN chmod +x gradlew

# Собираем дистрибутив с помощью Makefile
RUN make setup

# Этап 2: Финальный лёгкий образ для запуска
FROM eclipse-temurin:21-jre

WORKDIR /app

# Устанавливаем make для запуска через make start
RUN apt-get update && apt-get install -y make && rm -rf /var/lib/apt/lists/*

# Копируем только Makefile и собранный дистрибутив из первого этапа
COPY Makefile ./
COPY --from=builder /app/build/install/app ./build/install/app

# Render сам пробрасывает переменную PORT, по умолчанию Spring слушает 8080
EXPOSE 8080

CMD ["make", "start"]
