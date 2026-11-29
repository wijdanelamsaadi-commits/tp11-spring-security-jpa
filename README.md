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

Sur une base vide, définissez `DEMO_ADMIN_PASSWORD` et `DEMO_USER_PASSWORD`
avant le démarrage pour créer les comptes locaux `admin` et `user`. Choisissez
deux mots de passe distincts d'au moins 12 caractères et d'au plus 72 octets.
Les comptes existants conservent leurs identifiants. Changez les anciens mots
de passe de démonstration depuis l'environnement qui les utilise.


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
