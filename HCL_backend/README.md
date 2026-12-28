# HCL Backend

A Spring Boot REST API for product CRUD operations.

## Technology

- Java 21
- Spring Boot 4.2.1
- Spring Web MVC
- Spring Data JPA
- Bean Validation
- MySQL
- Maven (optional when using the included wrapper)

## Prerequisites

- Java 21
- Maven
- A running local MySQL server

Create the database:

```sql
CREATE DATABASE hcl_backend;
```

Set the database password before starting the application:

```powershell
$env:DB_PASSWORD="your-local-mysql-password"
```

The default database URL is `jdbc:mysql://localhost:3306/hcl_backend` and the default username is `root`. Override them with `DB_URL` and `DB_USERNAME` if needed.

## Run

From the `HCL_backend` project folder, run:

```powershell
.\mvnw.cmd spring-boot:run
```

The API starts on port `8080` by default.

## API

| Method | Endpoint | Description |
|---|---|---|
| POST | `/products` | Create a product |
| GET | `/products` | List all products |
| GET | `/products/{id}` | Get a product |
| PUT | `/products/{id}` | Update a product |
| PATCH | `/products/{id}` | Partially update a product |
| DELETE | `/products/{id}` | Delete a product |

Example create request:

```json
{
  "name": "Keyboard",
  "qty": 10,
  "price": 999.50
}
```

## Test

```powershell
.\mvnw.cmd test
```
