# Dockerfile pour le service de gestion des livres
FROM openjdk:17-jdk-slim
COPY target/book-service.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
