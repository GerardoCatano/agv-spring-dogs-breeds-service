# 🐕 AGV Dog Breeds Service

A RESTful CRUD API built with **Spring Boot 3** for managing dog breed information. The service provides full create, read, update, and delete operations along with filtering and keyword search capabilities.

---

## 📋 Table of Contents

- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [API Endpoints](#-api-endpoints)
- [Request & Response Examples](#-request--response-examples)
- [Error Handling](#-error-handling)
- [Useful URLs](#-useful-urls)
- [Running Tests](#-running-tests)

---

## 🛠 Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | 21 | Language |
| Spring Boot | 3.3.0 | Framework |
| Spring Data JPA | — | Data access layer |
| Spring Validation | — | Bean validation |
| H2 Database | — | In-memory database |
| Springdoc OpenAPI | 2.5.0 | Swagger UI / API docs |
| Lombok | — | Boilerplate reduction |
| JUnit 5 / MockMvc | — | Integration testing |
| Maven | 3.x | Build tool |

---

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/agv/dogsbreeds/
│   │   ├── DogsBreedServiceApplication.java   ← Entry point
│   │   ├── config/
│   │   │   └── OpenApiConfig.java             ← Swagger / OpenAPI config
│   │   ├── controller/
│   │   │   └── DogBreedController.java        ← REST controller
│   │   ├── dto/
│   │   │   └── DogBreedDto.java               ← Request / Response DTOs
│   │   ├── entity/
│   │   │   └── DogBreed.java                  ← JPA entity + SizeCategory enum
│   │   ├── exception/
│   │   │   ├── DogBreedAlreadyExistsException.java
│   │   │   ├── DogBreedNotFoundException.java
│   │   │   └── GlobalExceptionHandler.java    ← Structured error responses
│   │   ├── mapper/
│   │   │   └── DogBreedMapper.java            ← Entity ↔ DTO conversion
│   │   ├── repository/
│   │   │   └── DogBreedRepository.java        ← Spring Data JPA repository
│   │   └── service/
│   │       └── DogBreedService.java           ← Business logic
│   └── resources/
│       ├── application.yml                    ← Application configuration
│       └── data.sql                           ← Seed data (10 breeds)
└── test/
    └── java/com/agv/dogsbreeds/
        └── DogBreedControllerIntegrationTest.java
```

---

## 🚀 Getting Started

### Prerequisites

- Java 21+
- Maven 3.6+

### Run the application

```bash
mvn spring-boot:run
```

The service starts on **`http://localhost:8080`** and automatically seeds the database with 10 popular dog breeds.

### Build

```bash
mvn clean package
```

### Run the JAR

```bash
java -jar target/agv-spring-dogs-breeds-service-1.0.0.jar
```

---

## 📡 API Endpoints

Base path: `/api/v1/breeds`

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/v1/breeds` | Create a new dog breed |
| `GET` | `/api/v1/breeds` | List all dog breeds |
| `GET` | `/api/v1/breeds/{id}` | Get a breed by ID |
| `PUT` | `/api/v1/breeds/{id}` | Update a breed by ID |
| `DELETE` | `/api/v1/breeds/{id}` | Delete a breed by ID |
| `GET` | `/api/v1/breeds/size/{sizeCategory}` | Filter by size (`SMALL`, `MEDIUM`, `LARGE`, `GIANT`) |
| `GET` | `/api/v1/breeds/origin/{country}` | Filter by country of origin |
| `GET` | `/api/v1/breeds/hypoallergenic?value=true` | Filter hypoallergenic breeds |
| `GET` | `/api/v1/breeds/search?keyword={term}` | Search by keyword in name, description, or temperament |

---

## 📦 Request & Response Examples

### Create a breed — `POST /api/v1/breeds`

**Request body:**

```json
{
  "name": "Border Collie",
  "origin": "United Kingdom",
  "description": "Extremely energetic, acrobatic, and smart, Border Collies are widely considered the most intelligent dog breed.",
  "sizeCategory": "MEDIUM",
  "lifeExpectancyMin": 12,
  "lifeExpectancyMax": 15,
  "averageWeightKg": 17.5,
  "temperament": "Energetic, Intelligent, Alert",
  "hypoallergenic": false
}
```

**Response `201 Created`:**

```json
{
  "id": 11,
  "name": "Border Collie",
  "origin": "United Kingdom",
  "description": "Extremely energetic, acrobatic, and smart, Border Collies are widely considered the most intelligent dog breed.",
  "sizeCategory": "MEDIUM",
  "lifeExpectancyMin": 12,
  "lifeExpectancyMax": 15,
  "averageWeightKg": 17.5,
  "temperament": "Energetic, Intelligent, Alert",
  "hypoallergenic": false,
  "createdAt": "2026-05-13T06:30:00",
  "updatedAt": "2026-05-13T06:30:00"
}
```

### Get all breeds — `GET /api/v1/breeds`

**Response `200 OK`:** returns an array of breed objects.

### Get by ID — `GET /api/v1/breeds/1`

**Response `200 OK`:** returns a single breed object.

### Update a breed — `PUT /api/v1/breeds/1`

Same request body shape as `POST`. Returns `200 OK` with the updated object.

### Delete a breed — `DELETE /api/v1/breeds/1`

Returns `204 No Content` on success.

### Filter by size — `GET /api/v1/breeds/size/SMALL`

Returns all breeds where `sizeCategory` is `SMALL`.

### Search — `GET /api/v1/breeds/search?keyword=friendly`

Full-text search across `name`, `description`, and `temperament` fields.

---

## ⚠️ Error Handling

All errors return a structured JSON body:

```json
{
  "timestamp": "2026-05-13T06:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Dog breed not found with id: 99"
}
```

Validation errors include a `fieldErrors` map:

```json
{
  "timestamp": "2026-05-13T06:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "One or more fields are invalid",
  "fieldErrors": {
    "name": "Name is required",
    "origin": "Origin is required"
  }
}
```

| HTTP Status | Scenario |
|-------------|----------|
| `201` | Resource created |
| `204` | Resource deleted |
| `400` | Validation error |
| `404` | Breed not found |
| `409` | Breed name already exists |
| `500` | Unexpected server error |

---

## 🔗 Useful URLs

| URL | Description |
|-----|-------------|
| `http://localhost:8080/swagger-ui.html` | Interactive Swagger UI |
| `http://localhost:8080/api-docs` | OpenAPI JSON spec |
| `http://localhost:8080/h2-console` | H2 database console |

> **H2 Console settings:** JDBC URL `jdbc:h2:mem:dogsdb` · Username `sa` · Password _(empty)_

---

## 🧪 Running Tests

```bash
mvn test
```

The integration test suite (`DogBreedControllerIntegrationTest`) covers:

- ✅ Create a breed (`201`)
- ✅ Get all breeds (`200`)
- ✅ Get breed by ID (`200`)
- ✅ Breed not found (`404`)
- ✅ Update a breed (`200`)
- ✅ Delete a breed (`204`)
- ✅ Duplicate name conflict (`409`)
- ✅ Validation error on blank name (`400`)
- ✅ Filter by size category
- ✅ Keyword search

---

## 🌱 Seed Data

The database is pre-loaded with 10 breeds on startup:

| Breed | Origin | Size |
|-------|--------|------|
| Labrador Retriever | Canada | Large |
| German Shepherd | Germany | Large |
| Golden Retriever | United Kingdom | Large |
| French Bulldog | France | Small |
| Poodle | Germany | Medium |
| Bulldog | United Kingdom | Medium |
| Beagle | United Kingdom | Small |
| Shih Tzu | China | Small |
| Siberian Husky | Russia | Medium |
| Chihuahua | Mexico | Small |

---

## 📄 License

This project is licensed under the [MIT License](https://opensource.org/licenses/MIT).
