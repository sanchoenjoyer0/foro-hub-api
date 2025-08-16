# ForoHub API

API REST desarrollada con **Spring Boot** para la gestión de un foro.  
Permite administrar usuarios, cursos, perfiles, tópicos y respuestas, incluyendo autenticación con **JWT**.

---

## 🚀 Tecnologías

- [Java 17+](https://adoptium.net/)
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring Security + JWT](https://spring.io/projects/spring-security)
- [Spring Data JPA / Hibernate](https://spring.io/projects/spring-data-jpa)
- [Flyway](https://flywaydb.org/) (migraciones)
- [PostgreSQL](https://www.postgresql.org/)
- [Maven](https://maven.apache.org/)
especificamente se ocupo postgreSQL 16 y se puso aprueba con insomnia pero con una version del 2023

---

## 📂 Estructura del proyecto

src/main/java/com/forohub/api
├── controller # Controladores REST (AuthController, TopicoController)
├── domain
│ ├── config # Configuración de seguridad (JWT, filtros, etc.)
│ ├── curso # Entidad Curso y su repositorio
│ ├── dto # Objetos de transferencia de datos (DTOs)
│ ├── perfil # Entidad Perfil y repositorio
│ ├── respuesta # Entidad Respuesta y repositorio
│ ├── service # Servicios (TokenService, etc.)
│ └── topico # Entidad Tópico, estados y repositorio
└── resources
├── db/migration # Migraciones Flyway
└── application.properties # Configuración de la aplicación

yaml
Copiar
Editar

---

## ⚙️ Configuración

En el archivo `src/main/resources/application.properties` debes configurar tu base de datos y JWT:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/foro_hub
spring.datasource.username=postgres
spring.datasource.password=YOUR_DB_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.flyway.enabled=true
spring.flyway.locations=classpath:db/migration

jwt.secret=YOUR_JWT_SECRET
jwt.expiration=3600000
▶️ Ejecución
Clonar el repositorio:

bash
Copiar
Editar
git clone https://github.com/tu-usuario/foro-hub-api.git
cd foro-hub-api
Configurar la base de datos PostgreSQL y credenciales en application.properties.

Ejecutar el proyecto:

bash
Copiar
Editar
./mvnw spring-boot:run
🔑 Endpoints principales
Autenticación
POST /auth/login → Iniciar sesión y obtener token JWT.

POST /auth/register → Registrar nuevo usuario.

Tópicos
GET /topicos → Listar todos los tópicos.

POST /topicos → Crear un nuevo tópico.

PUT /topicos/{id} → Actualizar un tópico.

DELETE /topicos/{id} → Eliminar un tópico.

(puedes agregar más según implementes nuevos controladores)

📜 Migraciones con Flyway
El proyecto incluye migraciones SQL en la carpeta resources/db/migration:

v1_create-table-perfil.sql

v2_create-table-usuario.sql

v3_create-table-cursos.sql

v4_crear-tipo-topico-status.sql

v5_create-table-topico.sql

v6_create-table-respuesta.sql

v7_add-unique-topico-titulo-mensaje.sql
