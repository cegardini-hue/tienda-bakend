# Plan y resultado de pruebas — Tienda React Duoc

Las pruebas se distribuyen en los dos repositorios separados. Para el backend, ejecuta desde la raíz de `tienda-bakend`:

```powershell
.\mvnw.cmd test
```

El comando también genera el reporte JaCoCo en `target/site/jacoco/index.html`; la suite está en `src/test/java/cl/tienda/api/ApiIntegrationTest.java`.
En la última ejecución pasaron las 6 pruebas backend (0 fallos); la cobertura agregada fue 90,65% de instrucciones, 90,79% de líneas y 51,35% de branches.

## Cobertura automatizada backend

| Caso | Resultado esperado |
|---|---|
| Consultar catálogo y categorías sin token | `200`; productos iniciales y categorías disponibles. |
| Intentar crear producto sin autenticación | `401`. |
| Administrador ejecuta CRUD de producto | Crear `201`, consultar/actualizar `200`, eliminar `204`, luego consultar `404`. |
| Registrar cliente e iniciar sesión | `201` en registro; `200` en login con JWT, expiración y rol `CLIENTE`. |
| Cliente intenta modificar catálogo | `403`. |
| Cliente DUOC registra una compra | `201`; subtotal, descuento del 20%, total y detalle calculados con el precio de servidor. |
| Vendedor consulta boletas | `200` para listado y detalle; no puede actualizar productos (`403`). |
| Renovar sesión | Login entrega cookie HttpOnly; renovación rota la cookie y el token anterior responde `401`; logout revoca la cookie vigente. |

## Verificaciones frontend

En la raíz de `tienda-frontend` ejecuta las pruebas React con Jasmine/Karma y el entorno DOM jsdom:

```powershell
npm test
npm run build
npx eslint src/api src/auth src/components/NavbarTienda.jsx src/components/AdminSidebar.jsx src/views/CheckoutView.jsx src/views/PagoExitosoView.jsx src/views/LoginView.jsx src/views/admin src/views/seller src/App.jsx
```

`npm test` compila los specs con Vite y los ejecuta en Karma/jsdom. Genera `coverage/frontend/html/index.html` y `coverage/frontend/lcov.info`; la cobertura incluye los módulos `ProductCard` y `httpClient`, no toda la aplicación. En la última ejecución esos módulos alcanzaron 100% de statements, funciones y líneas, y 90% de branches. Las once pruebas frontend verifican el renderizado y el carrito de `ProductCard`, además de almacenamiento, renovación, reintento de solicitudes y rechazo de sesiones inválidas en el cliente HTTP. El runner exige al menos 90% de statements, funciones y líneas, y 85% de branches en esos módulos.

## Pruebas manuales de aceptación

1. Abrir la tienda y verificar que el catálogo aparece desde Spring Boot.
2. Registrar e iniciar sesión como cliente; verificar que el token se guarda en `sessionStorage`.
3. Confirmar en la pestaña Network que la cookie `refreshToken` es HttpOnly y que `POST /api/v1/auth/refresh` emite una cookie rotada. No copies su valor a una captura.
4. Agregar productos al carrito y confirmar una compra. Revisar la respuesta `201` de `POST /api/v1/boletas` y la pantalla con el número de boleta.
5. Probar una cuenta DUOC y otra no DUOC; comparar el descuento que calcula el backend.
6. Iniciar sesión como administrador, completar CRUD de producto y revisar boletas.
7. Iniciar sesión como vendedor; comprobar consulta de productos/boletas y rechazo de escrituras.
8. Abrir `/swagger-ui/index.html` y verificar que se publica el contrato OpenAPI.
9. Reiniciar Spring Boot y comprobar que las boletas continúan en H2.

No compartas ni incluyas en evidencias contraseñas, tokens JWT, archivos de base H2 o claves SSH.