# 1. Build stage: Maven + JDK para compilar el proyecto
FROM maven:3.9.6-eclipse-temurin-17 AS builder

WORKDIR /app

# Copiar sólo pom.xml para cachear dependencias y bajarlas offline
COPY pom.xml .

RUN mvn dependency:go-offline -B

# Copiar el código fuente completo
COPY src ./src

# Compilar el proyecto y generar el JAR sin tests para acelerar build
RUN mvn clean package -DskipTests

# 2. Runtime stage: imagen ligera solo JRE para correr el JAR generado
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copiar el JAR construido desde la etapa builder
COPY --from=builder /app/target/*.jar app.jar

# Exponer el puerto (ajústalo si usas otro)
EXPOSE 8080

# Ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]
