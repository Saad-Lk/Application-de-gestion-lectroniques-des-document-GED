FROM eclipse-temurin:latest
LABEL authors="SAAD LAKNIN"

WORKDIR /app

COPY target/Archive-application.jar /app/springboot-restful-webservices.jar

ENTRYPOINT ["java", "-jar", "springboot-restful-webservices.jar"]