FROM amazoncorretto:21-alpine-jdk
WORKDIR /app
COPY target/*.jar data-api-1.0.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "data-api-1.0.jar"]