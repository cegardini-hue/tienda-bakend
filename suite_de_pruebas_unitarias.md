# Plan y resultado de pruebas — Tienda React Duoc

Las pruebas ejecutables del backend están en `backend/src/test/java/cl/tienda/api/ApiIntegrationTest.java`. Ejecuta desde la carpeta `backend`:

```powershell
.\mvnw.cmd test
```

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

En la raíz del proyecto ejecuta las pruebas React con Jasmine/Karma y el entorno DOM jsdom:

```powershell
npm test
npm run build
npx eslint src/api src/auth src/components/NavbarTienda.jsx src/components/AdminSidebar.jsx src/views/CheckoutView.jsx src/views/PagoExitosoView.jsx src/views/LoginView.jsx src/views/admin src/views/seller src/App.jsx
```

`npm test` compila los specs con Vite y los ejecuta en Karma/jsdom. Las cuatro pruebas frontend verifican que `ProductCard` renderice nombre, categoría y precio, y que el cliente guarde una sesión renovada o la limpie si el backend rechaza la cookie.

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