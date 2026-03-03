# =========================
# ETAPA 1 — BUILD (MAVEN)
# =========================
FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /build

# Copiamos primero pom para cache de dependencias
COPY pom.xml .
RUN mvn -q -e -DskipTests dependency:go-offline

# Ahora copiamos el código
COPY src ./src

# Compila el proyecto
RUN mvn -q -DskipTests package


# =========================
# ETAPA 2 — RUNTIME
# =========================
FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

# Copiamos solo el jar generado
COPY --from=builder /build/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","/app/app.jar"]