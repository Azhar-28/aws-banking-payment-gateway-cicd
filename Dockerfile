# Stage 1: Build the application
FROM eclipse-temurin:25-jre

WORKDIR /app

# Creates a dedicated non-root user
RUN groupadd --system appgroup && \
    useradd --system --gid appgroup --home-dir /app appuser

COPY --chown=appuser:appgroup target/banking-api-0.0.1-SNAPSHOT.jar app.jar

#Run the application as non-root user
USER appuser

EXPOSE 8080

ENTRYPOINT [ "java", "-jar", "app.jar" ]
