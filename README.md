# Candidate Management Service

[![Build Status](https://img.shields.io/github/actions/workflow/status/cpaztecdev/candidate-management-service/maven.yml?branch=main)](https://github.com/cpaztecdev/candidate-management-service/actions)
[![License](https://img.shields.io/github/license/cpaztecdev/candidate-management-service)](LICENSE)

## Descripción

Candidate Management Service es un microservicio RESTful desarrollado con Spring Boot que permite gestionar información de candidatos. Utiliza MySQL como base de datos y Flyway para migraciones de esquema. 

Este proyecto expone endpoints para crear, listar candidatos y obtener métricas estadísticas sobre los datos almacenados.

---

## Tecnologías

- Java 17
- Spring Boot 3
- Spring Data JPA (Hibernate)
- Flyway (Migraciones de BD)
- MySQL 8
- Docker & Docker Compose

---

## Funcionalidades

- CRUD completo de candidatos (Create, Read, Update, Delete)
- Métricas agregadas (edad promedio, desviación estándar, conteo)
- Validación y manejo de errores
- Migración automática de base de datos con Flyway
- Contenerización con Docker para despliegue sencillo

---

## Problema que resuelve

- Centraliza y gestiona la información de candidatos en un repositorio confiable.
- Provee métricas valiosas para análisis rápido (edad promedio, desviación estándar, cantidad de candidatos).
- Facilita la integración con otros servicios y aplicaciones de gestión de talento.
- Ofrece migración automática de base de datos mediante Flyway para mantener versiones consistentes.
- Simplifica el despliegue y escalabilidad con Docker y Docker Compose.

---

## Casos de uso

- **Gestión de candidatos**: Crear, listar y consultar candidatos para sistemas de reclutamiento.
- **Análisis rápido**: Obtener métricas estadísticas para evaluaciones o reportes.
- **Integración microservicios**: Consumir datos desde otros sistemas mediante REST API.
- **Escalabilidad**: Fácil despliegue en entornos dockerizados y orquestadores.

---

## Requisitos

- Docker y Docker Compose
- Java 17+ (solo para desarrollo local sin Docker)
- Maven 3.9+

---

## Cómo ejecutar

### Usando Docker Compose (recomendado)

Asegúrate de tener Docker y Docker Compose instalados.

1. Construye y levanta los contenedores de la base de datos y la aplicación:
```bash
docker-compose up --build
```

2. Espera a que los contenedores estén en estado healthy y que la aplicación esté escuchando en el puerto 8080

3. Accede a la aplicación en tu navegador o con herramientas como Postman en:
```bash
http://localhost:8080/api/v1/candidates
```

4. Para detener los contenedores, usa:
```bash
docker-compose down
```

### Sin usas Docker (localmente)

#### Paso 1: Configurar la base de datos MySQL

1. Abre MySQL y crea la base de datos:
```sql
CREATE DATABASE candidates_db;
```

2. Aplica el script de migración para crear la tabla y datos iniciales (puedes ejecutar el script V1__init.sql manualmente):
```sql
USE candidates_db;

CREATE TABLE IF NOT EXISTS candidates (
  id BIGINT NOT NULL AUTO_INCREMENT,
  first_name VARCHAR(100) NOT NULL,
  last_name VARCHAR(100) NOT NULL,
  age INT,
  birth_date DATE,
  PRIMARY KEY (id)
);

INSERT INTO candidates (first_name, last_name, age, birth_date) VALUES
('Juan', 'Perez', 30, '1995-01-01'),
('Maria', 'Gomez', 40, '1985-05-20');
```

#### Paso 2: Configurar las variables de entorno

Crea un archivo .env en la raíz del proyecto o exporta las variables necesarias:
```bash
export SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/candidates_db?useSSL=false&serverTimezone=UTC
export SPRING_DATASOURCE_USERNAME=root
export SPRING_DATASOURCE_PASSWORD=tu_password_mysql
export SPRING_JPA_HIBERNATE_DDL_AUTO=none
export SPRING_JPA_PROPERTIES_HIBERNATE_DIALECT=org.hibernate.dialect.MySQL8Dialect
```

#### Paso 3: Ejecutar la aplicación con Maven

Desde la raíz del proyecto, corre:
```bash
mvn clean spring-boot:run
```
La aplicación arrancará en http://localhost:8080.

---

## Endpoints API

| Método | Endpoint                      | Descripción                           |
|--------|-------------------------------|---------------------------------------|
| GET    | `/api/v1/candidates`          | Listar todos los candidatos           |
| POST   | `/api/v1/candidates`          | Crear nuevo candidato                 |
| GET    | `/api/v1/candidates/metrics`  | Obtener métricas estadísticas         |

---

## Ejemplo de uso con Postman

- Listar todos los candidatos:

```json
GET /api/v1/candidates
Content-Type: application/json

[
  {
  "id": 1,
  "firstName": "Juan",
  "lastName": "Perez",
  "age": 30,
  "birthDate": "1995-01-01",
  "estimatedLifeEventDate": null
  },
  {
  "id": 2,
  "firstName": "Maria",
  "lastName": "Gomez",
  "age": 40,
  "birthDate": "1985-05-20",
  "estimatedLifeEventDate": null
  }
]
```

- Obtener metricas:

```json
GET /api/v1/candidates/metrics
Content-Type: application/json

{
"averageAge": 35,
"stddevAge": 5,
"count": 2
}
```

---

## Pruebas

Se recomienda ejecutar pruebas unitarias e integración con:
```bash
mvn test
```

---

## Monitoreo y métricas

La aplicación expone endpoints Actuator para monitoreo:
- http://localhost:8080/actuator/health
- http://localhost:8080/actuator/metrics

Además, el endpoint /api/v1/candidates/metrics entrega métricas específicas de candidatos.
