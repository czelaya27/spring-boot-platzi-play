# Etapa 1: Build con Maven + JDK 21
FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copiamos primero el pom para aprovechar caché
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .

# Descarga de dependencias
RUN chmod +x mvnw && ./mvnw dependency:go-offline

# Copiamos el código fuente
COPY src src

# Empaquetamos el jar
RUN ./mvnw clean package -DskipTests

# Etapa 2: Runtime con JDK 21
FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY --from=build /app/target/*.jar platzi_play.jar

EXPOSE 8080

ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-jar", "platzi_play.jar"]