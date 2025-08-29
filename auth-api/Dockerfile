FROM amazoncorretto:21-alpine-jdk
WORKDIR /app
COPY target/*.jar auth-api-1.0.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "auth-api-1.0.jar"]