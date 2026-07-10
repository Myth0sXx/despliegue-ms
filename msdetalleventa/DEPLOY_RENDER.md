# Despliegue de msdetalleventa en Render (Docker + PostgreSQL)

## 1. Crear la base de datos PostgreSQL en Render
1. En el dashboard de Render: **New > PostgreSQL**.
2. Anota el **Internal Database URL** (o los datos de host, puerto, base, usuario, password).

## 2. Crear el Web Service
1. **New > Web Service** > selecciona el repositorio.
2. **Root Directory**: la carpeta de este módulo (donde está este `Dockerfile`).
3. **Runtime**: Docker (Render detecta el `Dockerfile` automáticamente).
4. **Instance type**: el que corresponda a tu plan.

## 3. Variables de entorno a configurar en Render
| Variable | Valor de ejemplo |
|---|---|
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://<host>:5432/<db>?sslmode=require` |
| `SPRING_DATASOURCE_USERNAME` | usuario de la base de datos |
| `SPRING_DATASOURCE_PASSWORD` | password de la base de datos |

> `PORT` la define Render automáticamente; `application.yml` ya la lee con `${PORT:8080}`.

## 4. Verificación post-deploy
- Swagger UI: `https://<tu-servicio>.onrender.com/swagger-ui/index.html`
- Página de pruebas CRUD: `https://<tu-servicio>.onrender.com/index.html`
- Endpoint de ejemplo: `GET https://<tu-servicio>.onrender.com/api/detalle-venta`

## 5. Notas
- El servicio ya NO depende de Eureka ni de otros microservicios para iniciar: se quitó
  la dependencia `spring-cloud-starter-netflix-eureka-client`, la anotación
  `@EnableDiscoveryClient` y toda la configuración `eureka.*` de `application.yml`.
- `ddl-auto: update` creará/actualizará la tabla `detalle_venta` automáticamente en el
  primer arranque contra PostgreSQL.
- `DataInitializer` carga 3 registros de ejemplo solo si la tabla está vacía (no duplica
  datos en reinicios posteriores).
