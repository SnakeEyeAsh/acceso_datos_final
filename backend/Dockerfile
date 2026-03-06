# ── Etapa 1: compilar el JAR con Maven ───────────────────────────
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

# Copiar descriptor de dependencias primero (mejora cache de capas)
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .
RUN chmod +x mvnw && ./mvnw dependency:go-offline -q

# Copiar el código fuente y compilar
COPY src src
RUN ./mvnw package -DskipTests -q

# ── Etapa 2: imagen final solo con el JAR ────────────────────────
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
