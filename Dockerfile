FROM eclipse-temurin:25-jdk-jammy AS build
WORKDIR /app

RUN apt-get update \
    && apt-get install -y curl ca-certificates \
    && curl -fsSL https://deb.nodesource.com/setup_22.x | bash - \
    && apt-get install -y nodejs \
    && rm -rf /var/lib/apt/lists/*

COPY package.json package-lock.json ./
RUN npm ci

COPY . .
RUN npx build-frontend \
    && chmod +x gradlew \
    && ./gradlew installBootDist --no-daemon

FROM eclipse-temurin:25-jre-jammy
WORKDIR /app
COPY --from=build /app/build/install/app-boot ./app-boot

ENV SPRING_PROFILES_ACTIVE=production

CMD ["./app-boot/bin/app"]