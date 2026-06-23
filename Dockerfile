FROM maven:3.9.6-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml /app

RUN mvn dependency:go-offline

COPY src /app/src

RUN mvn -e package -DskipTests

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=build /app/target/*.jar /app/app.jar

EXPOSE 1234

ENTRYPOINT ["java","-jar","app.jar"]
