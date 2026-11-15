# Stage 1: Build the application
FROM maven:3.9.16-eclipse-temurin-25 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# Stage 2: Run the application
FROM eclipse-temurin:25.0.4.1_1-jre

WORKDIR /app

# Creates a dedicated non-root user
RUN groupadd --system appgroup && \
    useradd --system --gid appgroup --home-dir /app appuser

COPY --from=build --chown=appuser:appgroup /app/target/banking-api-0.0.1-SNAPSHOT.jar app.jar

#Run the application as non-root user
USER appuser

EXPOSE 8080

ENTRYPOINT [ "java", "-jar", "app.jar" ]
