# Argentina Programa (#YoProgramo) — Backend API

API REST desarrollada con **Java 17** y **Spring Boot 2.7** para el portfolio web full-stack de **Richard López** (proyecto final de **Argentina Programa · #YoProgramo**, 2023; refactorizado para despliegue contenerizado seguro).

* **Frontend en vivo (Firebase Hosting):** https://arprofront.web.app/
* **Repositorio Frontend:** `https://github.com/RichardDLB/arprofront` *(en restauración)*
* **API en producción (Render):** `https://bdback.onrender.com`

---

## Arquitectura

```mermaid
flowchart LR
    Client["Angular SPA (Firebase Hosting)"] -->|REST JSON + Bearer JWT| Filter["JwtTokenFilter / Spring Security"]
    Filter --> Ctrl["Controllers (Auth, Persona, Educación, Experiencia, Habilidad, Proyecto)"]
    Ctrl --> Svc["Services + DTO Validation"]
    Svc --> Repo["Spring Data JPA Repositories"]
    Repo --> DB[("MySQL 8")]
```

* **Lectura pública (`GET`)** para que cualquier visitante vea el portfolio sin iniciar sesión.
* **Escritura protegida (`POST`, `PUT`, `DELETE`)** restringida a **`ROLE_ADMIN`** mediante **JWT stateless** y contraseñas cifradas con **BCrypt**.
* **Configuración por variables de entorno** (sin credenciales hardcodeadas en el repositorio).
* **CORS explícito** para `https://arprofront.web.app` y `http://localhost:4200`.

---

## Stack tecnológico

* **Lenguaje / Runtime:** Java 17 (Eclipse Temurin)
* **Framework:** Spring Boot `2.7.11` (Web, Data JPA, Security, Validation)
* **Autenticación:** JWT (`io.jsonwebtoken:jjwt 0.9.1`) + BCrypt
* **Base de datos:** MySQL 8 (`mysql-connector-j`)
* **Build / Contenedor:** Maven + Docker (`eclipse-temurin:17-jre-alpine`)
* **Utilidades:** Lombok, Apache Commons Lang 3

---

## Endpoints REST

| Recurso | Método | Ruta | Acceso |
| :--- | :---: | :--- | :---: |
| **Salud** | `GET` | `/health` | Público |
| **Swagger UI** | `GET` | `/swagger-ui.html`, `/v3/api-docs` | Público |
| **Auth** | `POST` | `/auth/login` | Público |
| **Auth** | `POST` | `/auth/nuevo` | `ROLE_ADMIN` |
| **Persona** | `GET` | `/persona/lista`, `/persona/detail/{id}` | Público |
| **Persona** | `POST` / `PUT` / `DELETE` | `/persona/create`, `/persona/update/{id}`, `/persona/delete/{id}` | `ROLE_ADMIN` |
| **Educación** | `GET` | `/educacion/lista`, `/educacion/detail/{id}` | Público |
| **Educación** | `POST` / `PUT` / `DELETE` | `/educacion/create`, `/educacion/update/{id}`, `/educacion/delete/{id}` | `ROLE_ADMIN` |
| **Experiencia** | `GET` | `/experiencia/lista`, `/experiencia/detail/{id}` | Público |
| **Experiencia** | `POST` / `PUT` / `DELETE` | `/experiencia/create`, `/experiencia/update/{id}`, `/experiencia/delete/{id}` | `ROLE_ADMIN` |
| **Habilidades** | `GET` | `/habilidad/lista`, `/habilidad/detail/{id}` | Público |
| **Habilidades** | `POST` / `PUT` / `DELETE` | `/habilidad/create`, `/habilidad/update/{id}`, `/habilidad/delete/{id}` | `ROLE_ADMIN` |
| **Proyectos** | `GET` | `/proyecto/lista`, `/proyecto/detail/{id}` | Público |
| **Proyectos** | `POST` / `PUT` / `DELETE` | `/proyecto/create`, `/proyecto/update/{id}`, `/proyecto/delete/{id}` | `ROLE_ADMIN` |

---

## Variables de entorno

Copiá `.env.example` como `.env` para desarrollo local (o definilas en tu plataforma de despliegue como Render):

| Variable | Descripción | Default |
| :--- | :--- | :---: |
| `DB_URL` | URL JDBC de MySQL 8 | *(requerida)* |
| `DB_USERNAME` | Usuario de base de datos | *(requerida)* |
| `DB_PASSWORD` | Contraseña de base de datos | *(requerida)* |
| `DB_POOL_SIZE` | Tamaño máximo del pool Hikari | `2` |
| `PORT` | Puerto HTTP del servidor | `8080` |
| `JWT_SECRET` | Clave secreta Base64 (512 bits recomendado) | *(requerida)* |
| `JWT_EXPIRATION` | Expiración del token en segundos | `3600` |
| `APP_ADMIN_NAME` / `USERNAME` / `EMAIL` / `PASSWORD` | Bootstrap opcional del primer admin al iniciar | *(opcional)* |

---

## Ejecución local

### Opción 1 — Maven
```bash
./mvnw spring-boot:run
```

### Opción 2 — Docker
```bash
docker build -t arproback .
docker run -p 8080:8080 --env-file .env arproback
```

### Cargar datos reales iniciales (MySQL 8)
Luego del primer arranque (para que Hibernate cree/actualice las tablas y sus longitudes), ejecutá el script idempotente:
```bash
mysql -h <HOST> -u <USER> -p <DATABASE> < src/main/resources/data-seed-2026.sql
```

---

## Estructura de paquetes

```text
src/main/java/com/portfolio/back/
├── Controller/   # Controladores REST (CRUD + CORS)
├── Dto/          # Objetos de transferencia y validación
├── Entity/       # Entidades JPA (MySQL)
├── Repository/   # Repositorios Spring Data JPA
├── Service/      # Lógica de negocio
└── Security/     # Spring Security, JWT, AuthController y bootstrap admin
```

---

## Hoja de ruta (próximas mejoras opcionales)
* Migrar a **Spring Boot 3.x** + **JWT `jjwt 0.12.x`** (eliminando `jaxb-api`).
* Documentar endpoints con **OpenAPI / Swagger UI** (`springdoc-openapi`).
* Agregar tests de integración para autenticación y CRUD principales.

---

**Autor:** Richard López — [LinkedIn](https://www.linkedin.com/in/richarddlb/) · [GitHub](https://github.com/RichardDLB) · [Portfolio actual](https://richarddlb.github.io/portfolio/)
