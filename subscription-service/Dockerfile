FROM eclipse-temurin:8-jre

WORKDIR /app

COPY target/subscription-service-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]