FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Use your exact jar file name from the target folder:
COPY target/pawmatch-backend-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
