# Getting Started

## Reference Documentation

- [Apache Maven documentation](https://maven.apache.org/guides/index.html)
- [Spring Boot Maven Plugin](https://docs.spring.io/spring-boot/maven-plugin/)
- [Spring Web MVC reference](https://docs.spring.io/spring-framework/reference/web/webmvc.html)
- [Spring Data JPA reference](https://docs.spring.io/spring-data/jpa/reference/)

## Database Setup

Start a local MySQL server and create the database:

```sql
CREATE DATABASE hcl_backend;
```

Set `DB_PASSWORD` in the environment before launching the application. The app uses `DB_USERNAME=root` by default; `DB_URL` and `DB_USERNAME` can be overridden as needed.

## Build and Run

From this directory on Windows:

```powershell
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```
