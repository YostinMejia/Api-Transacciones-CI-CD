FROM maven:3.9.11-eclipse-temurin-21 AS base

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src ./src

FROM base AS development

CMD ["mvn","spring-boot:run"]

EXPOSE 8080

FROM base AS build

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre AS production

COPY --from=build /app/target/api-banco-0.0.1-SNAPSHOT.jar app.jar

CMD ["java","-jar","app.jar"]

EXPOSE 8080