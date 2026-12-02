# Tienda React Duoc — Frontend

Frontend de la tienda desarrollado con React y Vite. Consume la API REST de Spring Boot; el backend conserva productos, usuarios, boletas y sesiones de renovación.

## Requisitos

- Node.js 24.x y npm
- Backend ejecutándose en `http://127.0.0.1:8080`

## Configuración y ejecución

Copia `.env.example` como `.env.local` y ajusta `VITE_API_URL` si la API usa otra dirección. Luego:

```powershell
npm ci
npm run dev
```

## Verificación

```powershell
npm test
npm run build
npm run lint
```

Las pruebas usan Jasmine, Karma y jsdom. `npm test` genera el reporte de cobertura en `coverage/frontend` (HTML y LCOV) para `ProductCard` y el cliente HTTP autenticado. Para probar autenticación entre orígenes, el backend debe permitir el origen del frontend en `CORS_ALLOWED_ORIGINS` y aceptar credenciales.

El frontend envía el JWT de acceso como Bearer y recibe la cookie HttpOnly de renovación del backend. No guardes tokens, claves ni archivos `.env.local` en el repositorio.
