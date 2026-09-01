# Ferretería Los Maestros — Backend de microservicios

Proyecto DSY1104 — Desarrollo FullStack II (Duoc UC), caso "Ferretería Los
Maestros" (Forma E). Backend construido con **Spring Boot + arquitectura de
microservicios**, siguiendo el mismo patrón usado en el proyecto anterior
del ramo Fullstack I (Eureka + API Gateway + Docker + MySQL, un servicio =
una base de datos).

Este backend expone la API REST que consume el frontend (React SPA) y las
maquetas HTML/CSS/Bootstrap entregadas en la etapa anterior del proyecto.

## Arquitectura

```
                         ┌───────────────────┐
                         │   API Gateway      │  :8080
                         │ (Spring Cloud GW)  │
                         └─────────┬──────────┘
                                   │
        ┌───────────┬─────────────┼─────────────┬───────────────┐
        │            │             │             │               │
 ┌──────▼─────┐ ┌────▼──────┐ ┌────▼─────┐ ┌─────▼──────┐ ┌──────▼───────────┐
 │autenticacion│ │inventario │ │ despacho │ │  pedidos   │ │ cuenta-corriente │
 │   :8090     │ │  :8091    │ │  :8092   │ │   :8093    │ │      :8094       │
 └──────┬──────┘ └────┬──────┘ └────┬─────┘ └──────┬─────┘ └────────┬─────────┘
        │             │             │              │                │
        └─────────────┴──────┬──────┴──────────────┴────────────────┘
                              │
                       ┌──────▼──────┐
                       │   MySQL     │  :3306  (una BD por servicio)
                       └─────────────┘

              Todos los servicios se registran en:
                   Eureka Server — :8761
```

| Microservicio       | Puerto | Responsabilidad                                                   | Base de datos                     |
|----------------------|--------|---------------------------------------------------------------------|------------------------------------|
| `eureka-server`      | 8761   | Registro y descubrimiento de servicios                             | —                                   |
| `api-gateway`        | 8080   | Puerta de entrada única, enruta por prefijo de URL                 | —                                   |
| `autenticacion`      | 8090   | Login (JWT), usuarios y roles (ADMINISTRADOR/VENDEDOR/CONTRATISTA) | `ferreteria_auth_db`               |
| `inventario`         | 8091   | Catálogo de productos, stock y alertas de reposición                | `ferreteria_inventario_db`         |
| `despacho`           | 8092   | Zonas de cobertura y costo de despacho por comuna                   | `ferreteria_despacho_db`           |
| `pedidos`            | 8093   | Carrito → pedido, retiro/despacho, estado del pedido                | `ferreteria_pedidos_db`            |
| `cuenta-corriente`   | 8094   | Saldo y movimientos de cuenta corriente de contratistas             | `ferreteria_cuentacorriente_db`    |

`pedidos` se comunica con `inventario` (descuenta stock) y con `despacho`
(calcula el costo de envío) vía **RestTemplate balanceado por Eureka**
(`http://INVENTARIO/...`, `http://DESPACHO/...`), el mismo patrón de
comunicación entre microservicios que ya viste en Fullstack I.

## Cómo levantarlo

Requiere **Docker Desktop** instalado y corriendo.

```bash
cd ferreteria-microservicios
docker compose up --build
```

La primera vez tarda varios minutos (compila los 7 servicios con Maven
dentro de cada contenedor). Cuando termine:

- Eureka (ver todos los servicios registrados): http://localhost:8761
- Punto de entrada único de la API: http://localhost:8080
- Swagger de cada servicio (accediendo directo, sin pasar por el Gateway):
  `http://localhost:<puerto>/swagger-ui.html` (ej. `http://localhost:8090/swagger-ui.html`)

Para desarrollar un servicio en tu IDE sin Docker: cambia
`spring.datasource.url` en su `application.properties` a `localhost` (ya
viene así por defecto) y ejecútalo directo — solo asegúrate de tener MySQL
corriendo en `localhost:3306` (o levanta únicamente el contenedor de mysql
con `docker compose up mysql`).

## Rutas expuestas por el API Gateway

| Prefijo                          | Va a                |
|-----------------------------------|---------------------|
| `/auth/**`, `/usuarios/**`, `/roles/**` | `autenticacion` |
| `/productos/**`                   | `inventario`         |
| `/despacho/**`                    | `despacho`            |
| `/pedidos/**`                     | `pedidos`             |
| `/cuenta-corriente/**`            | `cuenta-corriente`    |

## Usuarios de prueba (creados automáticamente por el `DataLoader`)

| Mail                          | Contraseña         | Rol            |
|-------------------------------|---------------------|-----------------|
| manuel.rojas@losmaestros.cl   | admin123            | ADMINISTRADOR   |
| carla.munoz@losmaestros.cl    | vendedor123         | VENDEDOR        |
| contacto@andina-cl.com        | contratista123      | CONTRATISTA     |

El contratista de prueba ya tiene una cuenta corriente abierta con saldo
pendiente de `$184.500` (ver `cuenta-corriente.DataLoader`).

`inventario` carga automáticamente 27 productos reales (muestra del
catálogo de la ferretería, 3 por categoría) para poder probar el sistema
sin cargar el Excel completo a mano.

`despacho` carga 5 comunas de la Región de Coquimbo (La Serena, Coquimbo,
Vicuña, Ovalle, Andacollo) con su costo de despacho.

## Flujo de ejemplo: crear un pedido

1. `POST /auth/login` con mail/pass → devuelve el JWT.
2. `GET /productos/listar` → catálogo completo.
3. `POST /pedidos/crear` con el carrito armado en el frontend:
   ```json
   {
     "mailCliente": "contacto@andina-cl.com",
     "tipoEntrega": "DESPACHO_OBRA",
     "direccionDespacho": "Los Carrera 450",
     "comuna": "La Serena",
     "formaPago": "CUENTA_CORRIENTE",
     "detalle": [
       { "codigoProducto": "MC001", "nombreProducto": "Cemento Polpaico gris 25 kg", "precioUnitario": 5990, "cantidad": 4 }
     ]
   }
   ```
   El microservicio `pedidos` calcula el total, descuenta stock en
   `inventario` y consulta el costo de despacho en `despacho`
   automáticamente.

## Qué falta para producción (fuera del alcance de esta entrega)

- **Frontend React (SPA)**: esta entrega es solo el backend. El maquetado
  estático (HTML+CSS+Bootstrap) hecho en la etapa anterior debe migrarse a
  componentes React que consuman esta API.
- **Autorización por rol a nivel de Gateway**: hoy la validación de rol se
  hace a mano dentro de cada controller leyendo el JWT (igual que en el
  proyecto de referencia). Para producción conviene centralizarla en un
  `GatewayFilter` que valide el token antes de enrutar.
- **Despliegue en AWS**: el `docker-compose.yml` sirve para desarrollo
  local; para AWS habría que llevarlo a ECS/EKS (o EC2 con Docker) y mover
  las contraseñas a Secrets Manager en vez de dejarlas en texto plano.
- **README de cada microservicio individual** con el detalle de sus
  endpoints (hoy la documentación de endpoints vive en Swagger).
# ferreteria-
# ferreteria-
