# Spring Security JWT

Una aplicación Spring Boot que implementa autenticación y autorización usando JSON Web Tokens (JWT) con Spring Security.

## 📋 Descripción

Este proyecto demuestra la implementación de un sistema de autenticación seguro utilizando:
- **Spring Boot 3.5.7**
- **Spring Security**
- **JWT (JSON Web Tokens)**
- **JPA/Hibernate**
- **MySQL**

## 🚀 Características

- ✅ Registro de usuarios
- ✅ Autenticación con JWT
- ✅ Autorización basada en roles
- ✅ Endpoints protegidos
- ✅ Filtro personalizado de autenticación JWT
- ✅ Configuración de seguridad personalizada

## 🛠️ Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.5.7**
- **Spring Security**
- **Spring Data JPA**
- **MySQL**
- **JWT (jjwt 0.11.5)**
- **Lombok**
- **Maven**

## 📁 Estructura del Proyecto

```
src/main/java/com/security_jwt/
├── config/
│   ├── ApplicationConfig.java      # Configuración de la aplicación
│   ├── JwtAuthenticationFilter.java # Filtro JWT personalizado
│   └── SecurityConfig.java         # Configuración de Spring Security
├── controller/
│   ├── AuthController.java         # Endpoints de autenticación
│   └── ProfileController.java      # Endpoints protegidos
├── dto/
│   ├── JwtResponse.java            # Respuesta con token JWT
│   ├── LoginRequest.java           # Request de login
│   └── RegisterRequest.java        # Request de registro
├── entity/
│   ├── Role.java                   # Enum de roles
│   └── Usuario.java                # Entidad Usuario
├── repository/
│   └── UsuarioRepository.java      # Repositorio de usuarios
├── service/
│   ├── AuthService.java            # Servicio de autenticación
│   └── JwtService.java             # Servicio JWT
└── SpringsecurityJwtApplication.java
```

## ⚙️ Configuración

### Prerrequisitos

- Java 17 o superior
- Maven 3.6+
- MySQL 8.0+

### Base de Datos

1. Crear una base de datos MySQL:
```sql
CREATE DATABASE spring_jwt_db;
```

2. Configurar las credenciales en `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/spring_jwt_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Instalación

1. Clonar el repositorio:
```bash
git clone <url-del-repositorio>
cd spring_security_jwt
```

2. Instalar dependencias:
```bash
mvn clean install
```

3. Ejecutar la aplicación:
```bash
mvn spring-boot:run
```

La aplicación estará disponible en `http://localhost:8080`

## 📚 API Endpoints

### Autenticación

| Método | Endpoint | Descripción | Autenticación |
|--------|----------|-------------|---------------|
| POST | `/auth/register` | Registrar nuevo usuario | No |
| POST | `/auth/login` | Iniciar sesión | No |

### Perfil (Protegido)

| Método | Endpoint | Descripción | Autenticación |
|--------|----------|-------------|---------------|
| GET | `/profile` | Obtener perfil del usuario | Sí (JWT) |

### Ejemplos de Uso

#### Registro de Usuario
```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "usuario",
    "email": "usuario@email.com",
    "password": "password123"
  }'
```

#### Login
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "usuario",
    "password": "password123"
  }'
```

#### Acceder a Perfil (con JWT)
```bash
curl -X GET http://localhost:8080/profile \
  -H "Authorization: Bearer <tu-jwt-token>"
```

## 🔐 Seguridad

- Las contraseñas se almacenan encriptadas usando BCrypt
- Los tokens JWT tienen una expiración configurable
- Los endpoints están protegidos según los roles de usuario
- Implementación de filtro personalizado para validación de JWT

## 🧪 Testing

Ejecutar las pruebas:
```bash
mvn test
```

## 📝 Notas de Desarrollo

- El proyecto utiliza Lombok para reducir el código boilerplate
- La configuración de CORS está habilitada para desarrollo
- Los tokens JWT incluyen información del usuario y roles
- La aplicación sigue las mejores prácticas de Spring Security
