# Evidencias de la tienda

## Alcance y entorno

Las imágenes `01` a `03` son capturas previas de la interfaz pública desplegada. Las imágenes `04` a `13` se tomaron el 1 de diciembre de 2026 desde la aplicación local, conectada a un backend Spring Boot local con una base H2 en memoria. Las cuentas `*.example.test` y los datos de compra son ficticios y temporales; estas capturas no representan el entorno de producción.

La compra de prueba confirmó la creación de una boleta de demostración. La aplicación no procesa pagos reales. Los servicios locales y sus datos de prueba se detuvieron al finalizar la captura.

## Capturas

| Archivo | Evidencia |
|---|---|
| `01_catalogo.png` | Catálogo de productos en la versión pública consultada anteriormente. |
| `02_inicio_sesion.png` | Formulario de inicio de sesión en la versión pública consultada anteriormente. |
| `03_registro.png` | Formulario de registro en la versión pública consultada anteriormente. |
| `04_catalogo_local.png` | Catálogo cargado desde el backend local. |
| `05_carrito_local.png` | Carrito con un producto de prueba. |
| `06_panel_admin_local.png` | Listado de productos del rol ADMIN. |
| `07_admin_producto_creado_local.png` | Producto de demostración agregado por ADMIN y mostrado en el listado. |
| `08_categorias_local.png` | Categorías y productos cargados desde el backend local. |
| `09_filtro_categoria_local.png` | Catálogo filtrado por la categoría Accesorios. |
| `10_checkout_local.png` | Formulario de entrega con datos ficticios. |
| `11_compra_confirmada_local.png` | Confirmación de una boleta de prueba; no acredita un pago real. |
| `12_panel_vendedor_local.png` | Catálogo de consulta del rol VENDEDOR, sin controles CRUD. |
| `13_panel_vendedor_boletas_local.png` | Listado de una boleta de prueba consultada por el rol VENDEDOR. |

## Verificación de autorización API

El 1 de diciembre de 2026 se realizaron solicitudes contra la instancia local aislada. Se validaron estos códigos HTTP:

| Solicitud | Esperado | Observado |
|---|---:|---:|
| `GET /api/v1/productos` sin autenticación | 200 | 200 |
| `POST /api/productos` sin token | 401 | 401 |
| `POST /api/productos` con rol VENDEDOR | 403 | 403 |
| `POST /api/productos` con rol ADMIN | 201 | 201 |

La creación autorizada se realizó en la base H2 temporal usada para las capturas. También se verificó la sesión de renovación: login `200` con cookie `HttpOnly`, renovación `200` con cookie rotada, reutilización de cookie anterior `401`, logout `204` y reutilización de la cookie revocada `401`.

No se incluyen credenciales ni valores de tokens en este repositorio. Los reportes de cobertura automatizada están disponibles en [Tienda_frontend_coverage_report.zip](./Tienda_frontend_coverage_report.zip) y [Tienda_backend_coverage_report.zip](./Tienda_backend_coverage_report.zip).

## Pruebas automatizadas

Validación local del 1 de diciembre de 2026:

- Frontend: `npm test`, 11 de 11 pruebas aprobadas; cobertura de los módulos `ProductCard` y `httpClient`: 100% de instrucciones, funciones y líneas, 90% de ramas.
- Backend: `.\mvnw.cmd test`, 6 de 6 pruebas aprobadas; JaCoCo: 90,65% de instrucciones, 90,79% de líneas y 51,35% de ramas.
- `npm run build`, `npm run lint` y `npm audit`: aprobados; el análisis de dependencias reportó 0 vulnerabilidades.

La cobertura frontend corresponde solo a los dos módulos indicados, no al total de la aplicación.
