FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src
COPY README.md .

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/target/*.jar inventory.jar

EXPOSE 8080
EXPOSE 50051

ENTRYPOINT ["java","-jar","inventory.jar"]