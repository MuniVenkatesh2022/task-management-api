# use Java runtime as the base engine
FROM eclipse-temurin:27-jre

# Set wokring directory inside container
WORKDIR /app

# copy generated spring boot JAR
COPY build/libs/*.jar app.jar

# application port
EXPOSE 8080

# Start spring boot application
ENTRYPOINT ["java", "-jar", "app.jar"]