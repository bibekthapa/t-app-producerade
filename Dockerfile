FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY target/trade*.jar producer.jar
EXPOSE 8080
ENTRYPOINT ["java" , "-jar" , "producer.jar"]