# Stage 1: Build stage
FROM maven:3.9.6-eclipse-temurin-21-alpine AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Runtime stage
FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY --from=build /app/target/MiniInventario4BM2-0.0.1-SNAPSHOT.jar app_inventariomini.jar
EXPOSE 8085
ENTRYPOINT ["java", "-jar", "app_inventariomini.jar"]