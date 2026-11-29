# Этап 1: Сборка приложения (фронтенд + бэкенд)
FROM eclipse-temurin:21-jdk AS builder

WORKDIR /app

# Устанавливаем make, nodejs и npm
RUN apt-get update && apt-get install -y make nodejs npm && rm -rf /var/lib/apt/lists/*

COPY . .
RUN chmod +x gradlew

# Собираем фронтенд и бэкенд одной командой
RUN make setup

# Этап 2: Финальный лёгкий образ для запуска
FROM eclipse-temurin:21-jre

WORKDIR /app

RUN apt-get update && apt-get install -y make && rm -rf /var/lib/apt/lists/*

COPY Makefile ./
COPY --from=builder /app/build/install/app ./build/install/app

EXPOSE 8080

CMD ["make", "start"]
