FROM maven:3.9.6-eclipse-temurin-21 AS build

COPY src /app/src
COPY pom.xml /app

WORKDIR /app

RUN mvn -e clean install -DskipTests

FROM eclipse-temurin:21-jre-alpine

COPY --from=build /app/target/CFinance-0.0.1-SNAPSHOT.jar /app/app.jar

WORKDIR /app

EXPOSE 1234

CMD ["java","-jar","app.jar"]