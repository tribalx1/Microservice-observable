# Dockerfile pour le service de tarification
FROM openjdk:17-jdk-slim
COPY target/pricing-service.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
