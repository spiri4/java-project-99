plugins {
    application
    checkstyle
    id("org.springframework.boot") version "4.1.0"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "hexlet.code"
version = "0.0.1-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // Для локальной разработки
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    // Веб-слой
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.springframework.boot:spring-boot-starter-web")
    // Работа с базами данных через JPA и Hibernate
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    // Драйверы баз данных (нужны только во время выполнения приложения)
    runtimeOnly("com.h2database:h2")
    runtimeOnly("org.postgresql:postgresql")
    //консоль H2 бд
    implementation("org.springframework.boot:spring-boot-h2console")
    //валидация полей
    implementation("org.springframework.boot:spring-boot-starter-validation")
    //lombok
    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")
    //
    implementation("org.springframework.boot:spring-boot-starter-security")
    implementation("org.openapitools:jackson-databind-nullable:0.2.6")
    implementation("org.mapstruct:mapstruct:1.6.3")

    annotationProcessor("org.mapstruct:mapstruct-processor:1.6.3")
    annotationProcessor("org.projectlombok:lombok-mapstruct-binding:0.2.0")
    //JWT-аутентификация и авторизация
    implementation("org.springframework.boot:spring-boot-starter-oauth2-resource-server")
    //Swagger
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.5")
    //Sentry
    implementation("io.sentry:sentry-spring-boot-4:8.66.0")
    // Тесты
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testImplementation("org.springframework.security:spring-security-test")


}

tasks.withType<Test> {
    useJUnitPlatform()
}
