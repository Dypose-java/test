# Стадия сборки
FROM eclipse-temurin:21-jdk AS builder
WORKDIR /app

COPY gradlew .
COPY gradle/wrapper/gradle-wrapper.jar gradle/wrapper/gradle-wrapper.properties gradle/wrapper/
COPY build.gradle .
COPY settings.gradle .
COPY src ./src

RUN chmod +x gradlew
RUN ./gradlew clean build -x test --no-daemon

# Финальная стадия
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=builder /app/build/libs/test-1.0-SNAPSHOT.jar app.jar

RUN groupadd -r appuser && useradd -r -g appuser appuser
USER appuser

EXPOSE 8080
CMD ["java", "-jar", "app.jar"]doc