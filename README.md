# TP11 - Authentification JDBC / JPA

Projet Spring Boot qui montre une authentification Spring Security avec utilisateurs et roles stockes en base MySQL via Spring Data JPA.

## Technologies

- Java 17
- Spring Boot 3.2.0
- Spring Web
- Spring Security
- Spring Data JPA
- MySQL
- Thymeleaf
- Lombok
- Maven

## Configuration MySQL

Creer une base MySQL:

```sql
CREATE DATABASE security_db;
```

Verifier `src/main/resources/application.properties` selon votre environnement local:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/security_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
```

## Lancer le projet

```bash
mvn clean spring-boot:run
```

L'application demarre sur:

```text
http://localhost:8080
```

Au premier demarrage, l'application initialise les roles et comptes de test.

## Authentification

| Username | Password | Role |
| --- | --- | --- |
| admin | 1234 | ADMIN, USER |
| user | 1111 | USER |

## Endpoints

| Methode | URL | Acces |
| --- | --- | --- |
| GET | `/login` | Public |
| GET | `/home` | Authentifie |
| GET | `/user/dashboard` | USER ou ADMIN |
| GET | `/admin/dashboard` | ADMIN |
| POST | `/logout` | Authentifie |

## Verification

```bash
mvn clean test
```
