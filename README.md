# Forohub

Forohub es una API REST para gestionar un foro de preguntas.
El proyecto está construido con **Spring Boot 3** y **Java 17** e incluye
autenticación mediante **JSON Web Tokens (JWT)** y base de datos en memoria **H2**.

## Endpoints principales

| Método | Ruta | Descripción |
|--------|------|-------------|
| `GET`  | `/topicos` | Lista todos los tópicos disponibles. |
| `POST` | `/topicos` | Crea un nuevo tópico (requiere autenticación). |
| `PUT`  | `/topicos/{id}` | Actualiza un tópico existente (requiere ser propietario). |
| `DELETE` | `/topicos/{id}` | Elimina un tópico existente (requiere ser propietario). |
| `POST` | `/auth` | Autentica un usuario y devuelve un token JWT. |

## Autenticación

Para acceder a los endpoints protegidos necesitas un token JWT. Primero realiza
una petición `POST /auth` enviando el correo y contraseña en el cuerpo:

```json
{
  "email": "admin@example.com",
  "password": "password"
}
```

Con el token obtenido, incluye la cabecera `Authorization: Bearer <token>` en las
peticiones protegidas.

El proyecto inicializa un usuario por defecto con las credenciales anteriores.

## Ejecución del proyecto

1. Asegúrate de tener **Java 17** y **Maven** instalados.
2. Clona el repositorio y ubícate en su raíz.
3. Ejecuta el proyecto con:

```bash
mvn spring-boot:run
```

La API estará disponible en `http://localhost:8080`.

## Base de datos

Se utiliza una base de datos en memoria **H2**. La consola web está habilitada en
`/h2-console` y la configuración de conexión se encuentra en
`src/main/resources/application.yml`.

## Licencia

Este proyecto es de código abierto y se distribuye bajo la licencia MIT.