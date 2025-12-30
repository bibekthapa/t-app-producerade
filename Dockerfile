FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY target/trade*.jar myapp.jar
EXPOSE 8080
ENTRYPOINT ["java" , "-jar" , "myapp.jar"]