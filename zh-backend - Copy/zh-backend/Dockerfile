# 1. lépés (builder): fordítás Maven + JDK 21 segítségével
FROM maven:3.9-eclipse-temurin-21-alpine AS builder
WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# 2. lépés (runtime): csak a könnyűsúlyú JRE 21 és az elkészült JAR
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]

# docker build -t zh-backend .