# Tienda React Duoc — Backend

API REST de Spring Boot con persistencia JPA/H2 y autorización por roles.

## Requisitos y ejecución

- Java 21
- PowerShell en Windows

```powershell
.\mvnw.cmd test
$env:ADMIN_EMAIL="admin@ejemplo.cl"
$env:ADMIN_INITIAL_PASSWORD="CAMBIA_POR_UNA_CLAVE_SEGURA"
.\mvnw.cmd spring-boot:run
```

La API escucha en `127.0.0.1:8080`. H2 usa `DB_PATH` o, por defecto, `./data/tienda` relativo al directorio de ejecución. La cuenta administradora inicial se crea solo si el correo aún no existe.

## Configuración de autenticación

- `JWT_SECRET`: clave Base64 aleatoria de al menos 32 bytes.
- `JWT_EXPIRATION_SECONDS`: vigencia del JWT de acceso (900 s por defecto).
- `JWT_REFRESH_EXPIRATION_SECONDS`: vigencia de la cookie HttpOnly (604800 s por defecto).
- `JWT_REFRESH_COOKIE_SECURE`: debe ser `true` al usar HTTPS; usar `false` solo en HTTP local/desarrollo.
- `CORS_ALLOWED_ORIGINS`: orígenes explícitos autorizados; no usar `*` con cookies.

La API rota el token de renovación en cada uso, almacena su hash SHA-256 en `refresh_tokens` y lo revoca al cerrar sesión. La configuración de expiración/cookie debe coincidir con el entorno del despliegue.

## Rutas y persistencia

- OpenAPI/Swagger: `http://127.0.0.1:8080/swagger-ui/index.html`
- Autenticación: `/api/v1/auth`
- Productos: `/api/v1/productos`
- Categorías: `/api/v1/categorias`
- Boletas: `/api/v1/boletas`

Productos y boletas se guardan mediante servicios y repositorios JPA en H2. Consulta [`docs/API_Postman.md`](docs/API_Postman.md) para los endpoints y ejemplos.

La documentación del sistema y sus evidencias están en [`docs/`](docs/), incluidos el [manual de usuario](docs/Manual_Usuario.md), el [ERS](docs/ERS_Parcial3.md) y el [índice de evidencias](docs/evidencias/README.md).
