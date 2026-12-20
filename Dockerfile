# 1단계: Gradle 빌드
FROM gradle:9-jdk25 AS builder
WORKDIR /app

COPY gradlew gradlew.bat settings.gradle build.gradle ./
COPY gradle ./gradle
RUN chmod +x gradlew && ./gradlew dependencies --no-daemon

COPY src ./src
RUN ./gradlew bootJar -x test --no-daemon

# 2단계: 실행용 경량 이미지
FROM eclipse-temurin:25-jre
WORKDIR /app

COPY --from=builder /app/build/libs/*.jar app.jar

EXPOSE 80
ENTRYPOINT ["java", "-Dfile.encoding=UTF-8", "-jar", "app.jar"]