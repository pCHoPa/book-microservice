# Stage 1: Сборка приложения (Builder)
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
# Эта строка позволяет кэшировать зависимости Maven
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Создание финального образа
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
# Копируем JAR из стадии сборщика
COPY --from=builder /app/target/*.jar app.jar
# Открываем порт, на котором работает приложение
EXPOSE 8080
# Команда для запуска приложения
ENTRYPOINT ["java", "-jar", "app.jar"]
