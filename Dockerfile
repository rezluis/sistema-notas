# syntax=docker/dockerfile:1

FROM eclipse-temurin:21
WORKDIR /app
COPY target/*.jar /app/sistema-notas.jar
ENTRYPOINT ["java", "-jar", "/app/sistema-notas.jar"]
EXPOSE 8080