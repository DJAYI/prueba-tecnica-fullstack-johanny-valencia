# Sistema de Autorizacion y Generacion de Stickers -- SiscarV2

Sistema full-stack para la gestion de autorizaciones y generacion de carnets temporales (stickers) destinados a empleados y visitantes de empresas. La aplicacion permite registrar solicitudes de acceso, vincular empleados y areas autorizadas, y generar stickers en formato imprimible con los datos del empleado, fechas y horarios de vigencia.

---

## Tecnologias Utilizadas

| Capa                 | Tecnologia                                    | Version |
| -------------------- | --------------------------------------------- | ------- |
| Front-end            | Angular (SPA, standalone components, signals) | 21.2.0  |
| Lenguaje Front-end   | TypeScript                                    | 5.9.2   |
| Libreria UI          | Spartan NG UI (Brain + Helm)                  | 21.x    |
| Tablas               | TanStack Angular Table                        | 8.21.4  |
| Estilos              | Tailwind CSS                                  | 4.3.0   |
| Fechas               | Luxon                                         | 3.7.2   |
| Iconos               | Lucide (ng-icons)                             | 2.x     |
| Back-end             | Spring Boot (Maven)                           | 4.0.6   |
| Lenguaje Back-end    | Java                                          | 21 LTS  |
| ORM / Persistencia   | Spring Data JPA (Hibernate)                   | 3.x     |
| Base de Datos        | Microsoft SQL Server                          | 2022    |
| Contenedores         | Docker + Docker Compose                       |         |
| Reverse Proxy (prod) | Nginx                                         | Alpine  |
| Pruebas Front-end    | Vitest                                        | 4.0.8   |

---

## Arquitectura y Diseno

### Principios Generales

- **Desacoplamiento**: Separacion estricta entre capas de presentacion, logica de negocio y persistencia.
- **Interfaces explicitas**: Cada feature define un contrato en el paquete `logic/repository` que es implementado por adaptadores JPA concretos.
- **Inyeccion de dependencias**: Spring Boot gestiona el grafo de objetos mediante clases de configuracion (`@Configuration`) por feature, sin anotaciones `@Autowired` en las clases de dominio.
- **Clean Architecture**: Las dependencias apuntan hacia el dominio. Los casos de uso (`use_cases`) coordinan la logica sin depender de frameworks externos.

### Estructura del Back-end

```
com.johanny.valencia.sticker_prove_backend
 |-- shared/                          # DTOs compartidos, configuracion CORS, error handling, seeder
 |-- features/
      |-- stickers/                   # CRUD de stickers, consultas paginadas, detalles
      |-- solicitudes/                # Registro de solicitudes, tipos de solicitud, areas por solicitud
      |-- empleados/                  # Registro y consulta de empleados
      |-- empresas/                   # Busqueda por razon social/NIT y consulta
      |-- areas/                      # Listado y consulta de areas
```

Cada feature sigue la misma organizacion interna:

```
feature/
 |-- http/              # Controladores REST (@RestController)
 |-- domain/            # Entidades de dominio puras (POJOs sin anotaciones JPA)
 |-- config/di/         # Configuracion de Spring para inyeccion de dependencias
 |-- logic/
 |    |-- repository/   # Interfaces (puertos) del repositorio
 |    |-- use_cases/    # Casos de uso (servicios de aplicacion)
 |-- persistance/jpa/   # Entidades JPA, Spring Data repositories, implementaciones
```

### Estructura del Front-end

```
src/app/
 |-- pages/
 |    |-- vista-formulario-sticker/    # Pagina principal: formulario de registro de sticker
 |    |-- vista-preliminar-stickers/   # Pagina de previsualizacion e impresion
 |-- features/
 |    |-- stickers/                    # Tabla de stickers (TanStack Table)
 |    |-- empleados/                   # Tabla de empleados
 |    |-- empresas/                    # Tabla de empresas, dialogo de busqueda
 |-- data/
 |    |-- interfaces/                  # Interfaces TypeScript (Sticker, Empleado, Empresa, etc.)
 |    |-- services/                    # Servicios HTTP con estado reactivo (Signals)
 |    |-- requests/                    # DTOs para comandos al backend
 |-- shared/data/interfaces/          # Tipos compartidos (PaginationResult)
```

### Enfoque Transaccional

El flujo de guardado en el backend involucra las siguientes entidades en orden:

1. **Solicitudes**: Se persiste la solicitud principal con `saveAndFlush`.
2. **Solicitudes_Areas**: Se vinculan las areas seleccionadas a la solicitud.
3. **SolicitudEmpleado**: Se asocia el empleado a la solicitud creada.
4. **Stickers**: Se genera y persiste el sticker a partir de la solicitud registrada.

**Observacion**: Actualmente las etapas 1-3 se ejecutan dentro del metodo `JpaSolicitudRepositoryImpl.save()`, y la etapa 4 en una llamada separada desde `StickerController.register()`. La operacion completa no se encuentra envuelta en una unica transaccion atomica declarada con `@Transactional` a nivel de controlador o servicio orquestador, lo que implica que ante una falla en la creacion del sticker los datos de la solicitud ya habran sido confirmados. Esto constituye un area de mejora identificada.

### Modelo de Datos

La base de datos `SiscarV2` contiene 27 tablas que modelan el dominio completo de un sistema de control de acceso y seguridad. Las tablas principales utilizadas por la aplicacion actual son:

| Tabla               | Proposito                                                                 |
| ------------------- | ------------------------------------------------------------------------- |
| `Empresas`          | Maestro de empresas                                                       |
| `Empleados`         | Maestro de empleados (con foto, tipo de identificacion, datos personales) |
| `Solicitudes`       | Solicitudes de acceso/permiso                                             |
| `Tipos_Solicitud`   | Tipos de solicitud (PTP-01 a PTP-06)                                      |
| `Solicitudes_Areas` | Relacion solicitud-area (N:M)                                             |
| `SolicitudEmpleado` | Relacion solicitud-empleado (N:M)                                         |
| `Areas`             | Maestro de areas de trabajo                                               |
| `Stickers`          | Carnets/permisos generados                                                |

El script `init.sql` (818 lineas) crea el esquema completo incluyendo tablas auxiliares no mapeadas por la aplicacion actual (vehiculos, capacitaciones, requisitos, eventos de usuario, parametrizacion, etc.).

### Semilla de Datos

La clase `DatabaseSeeder` inicializa datos de prueba al arrancar si la base de datos se encuentra vacia:

- 3 empresas
- 8 empleados (distribuidos entre las empresas)
- 6 tipos de solicitud
- 6 areas
- 8 solicitudes con sus respectivos stickers

---

## Estado de los Requisitos

### Stack Tecnologico

| Requisito                                      | Estado   | Observacion                             |
| ---------------------------------------------- | -------- | --------------------------------------- |
| Front-end en Angular (ultima version)          | Cumplido | Angular 21.2.0                          |
| Back-end en Spring Boot, API REST, Java 21 LTS | Cumplido | Spring Boot 4.0.6, Java 21, REST        |
| Base de datos SQL Server (script SiscarV2.sql) | Cumplido | SQL Server 2022, init.sql de 818 lineas |

### Requisitos del Front-end

| Paso  | Requisito                                                               | Estado                | Observacion                                                                                                                                                         |
| ----- | ----------------------------------------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 1     | Busqueda y seleccion de empresa por razon social                        | Cumplido              | Dialogo `EmpresaSelectorDialogComponent` con debounced search (GET /empresas/q)                                                                                     |
| 2     | Formulario de fechas y horas (entrada/salida)                           | Cumplido              | Date range picker + inputs time en formulario reactivo                                                                                                              |
| 2     | Indicador de permiso temporal                                           | Cumplido              | Checkbox "Es Temporal" en el formulario                                                                                                                             |
| 2     | Seleccion de areas desde base de datos                                  | Cumplido              | Select multiple con datos de GET /areas                                                                                                                             |
| 2     | Busqueda de empleados por cedula y carga automatica                     | Parcialmente cumplido | El backend expone POST /empleados para creacion, pero el front-end carece de busqueda por cedula; carga empleados por empresa mediante GET /empresas/{id}/empleados |
| 2     | Creacion de nuevo empleado si no existe                                 | Parcialmente cumplido | Endpoint POST /empleados implementado; la UI no expone formulario de creacion de empleado nuevo                                                                     |
| 2     | Seleccion de empleados a autorizar                                      | Cumplido              | Tabla `EmpleadoDataTableComponent` con boton "Seleccionar"                                                                                                          |
| 3     | Listado de stickers generados                                           | Cumplido              | POST /stickers retorna vista; tabla `StickerDataTableComponent` en pagina de previsualizacion                                                                       |
| 4 y 5 | Previsualizacion de sticker para impresion (foto, datos, fechas, areas) | Cumplido              | `VistaPreliminarPage` con tarjeta de 135x70mm, CSS @media print, foto del empleado, datos completos y codigos de area                                               |
| 4 y 5 | Boton "Vista" o "Imprimir"                                              | Cumplido              | Boton "Imprimir Sticker" que ejecuta `window.print()`                                                                                                               |

### Requisitos del Back-end

| Requisito                                                                              | Estado                | Observacion                                                                                                                                  |
| -------------------------------------------------------------------------------------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| Diseno desacoplado con interfaces                                                      | Cumplido              | Cada feature define su interfaz de repositorio en `logic/repository`                                                                         |
| Anotaciones Spring                                                                     | Cumplido              | `@RestController`, `@Repository`, `@Configuration`, `@Bean`                                                                                  |
| Inyeccion de dependencias                                                              | Cumplido              | Configuraciones DI explicitas por feature                                                                                                    |
| Uso de JPA                                                                             | Cumplido              | Spring Data JPA con Hibernate, entidades JPA en `persistance/jpa`                                                                            |
| Guardado en una unica transaccion                                                      | Parcialmente cumplido | El flujo se ejecuta en dos llamadas separadas (solicitud + sticker) sin envoltura transaccional atomica. Ver seccion "Enfoque Transaccional" |
| Orden de entidades: Solicitudes -> Solicitudes_Areas -> Solicitud Empleado -> Stickers | Parcialmente cumplido | Las primeras tres etapas se ejecutan en orden dentro de `JpaSolicitudRepositoryImpl.save()`; el sticker se persiste en llamada separada      |

### Entregables

| Entregable                               | Estado    | Observacion                                                           |
| ---------------------------------------- | --------- | --------------------------------------------------------------------- |
| Repositorio Git con front-end y back-end | Cumplido  | Repositorio unificado con ambas aplicaciones                          |
| Archivo Docker Compose                   | Cumplido  | `compose.yml` con 4 servicios (sqlserver, db-init, backend, frontend) |
| Video en YouTube explicando la solucion  | Pendiente | Enlace no encontrado en el codigo fuente                              |
| URL de despliegue en la nube             | Pendiente | URL no encontrada en el codigo fuente                                 |

---

## Instrucciones de Instalacion y Ejecucion Local

### Requisitos Previos

- Docker Engine 24.x o superior
- Docker Compose v2.x o superior
- Puertos disponibles: `1433` (SQL Server), `8080` (Back-end), `80` (Front-end)

### Configuracion de Variables de Entorno

El backend requiere un archivo `.env` en el directorio `sticker_prove_backend/`. Se proporciona un archivo de ejemplo:

```bash
cd sticker_prove_backend
cp .env.example .env
```

Edite `.env` con los valores correspondientes. Para el entorno Docker, los valores por defecto son:

```dotenv
DB_URL=jdbc:sqlserver://sqlserver:1433;databaseName=SiscarV2;trustServerCertificate=true
DB_USERNAME=sa
DB_PASSWORD=MyStrongPass2026!
```

### Ejecucion con Docker Compose

Desde la raiz del repositorio:

```bash
docker compose up -d
```

Esto levantara los siguientes servicios en orden:

1. **sqlserver** (puerto 1433): Instancia de SQL Server 2022. Espera a que el healthcheck confirme que el motor esta operativo.
2. **db-init** (sin puerto expuesto): Ejecuta `init.sql` para crear la base de datos `SiscarV2` y todas sus tablas. Se ejecuta una sola vez.
3. **backend** (puerto 8080): API REST Spring Boot compilada con JDK 21. Espera a que `db-init` finalice exitosamente.
4. **frontend** (puerto 80): Aplicacion Angular servida por Nginx con proxy inverso hacia el backend en `/api`.

### Verificacion

Una vez que todos los contenedores esten en ejecucion:

- **Front-end**: Abra `http://localhost` en su navegador.
- **API REST**: `http://localhost:8080/api/stickers`
- **SQL Server**: `localhost:1433` (autenticacion SQL, usuario `sa`)

Para detener todos los servicios:

```bash
docker compose down
```

Para detener y eliminar los volumenes de datos (base de datos incluida):

```bash
docker compose down -v
```

### Ejecucion en Modo Desarrollo

#### Back-end (Spring Boot)

```bash
cd sticker_prove_backend
./mvnw spring-boot:run
```

Requiere una instancia de SQL Server accesible con la base de datos `SiscarV2` creada. El perfil `application.yaml` usa `ddl-auto: validate`, por lo que las tablas deben existir previamente. Ejecute `init.sql` manualmente si no utiliza Docker.

#### Front-end (Angular)

```bash
cd stickers-prove-frontend
npm install --force
ng serve
```

El front-end se servira en `http://localhost:4200` y realizara peticiones a `http://localhost:8080/api` segun la configuracion de `environment.development.ts`.

### Pruebas

- **Back-end**: `./mvnw test`
- **Front-end**: `npx vitest run`

---

## Endpoints de la API REST

Todos los endpoints se sirven bajo el contexto `/api`.

### Empresas

| Metodo | Ruta                        | Descripcion                                 |
| ------ | --------------------------- | ------------------------------------------- |
| GET    | `/empresas/nit/{nit}`       | Buscar empresa por NIT                      |
| GET    | `/empresas/q?socialReason=` | Buscar empresas por razon social (paginado) |
| GET    | `/empresas/{id}`            | Obtener empresa por ID                      |
| GET    | `/empresas/{id}/empleados`  | Listar empleados de una empresa (paginado)  |

### Empleados

| Metodo | Ruta                               | Descripcion                               |
| ------ | ---------------------------------- | ----------------------------------------- |
| POST   | `/empleados`                       | Registrar nuevo empleado                  |
| GET    | `/empleados/{id}`                  | Obtener empleado por ID                   |
| GET    | `/empleados/{empleadoId}/stickers` | Listar stickers de un empleado (paginado) |

### Areas

| Metodo | Ruta          | Descripcion            |
| ------ | ------------- | ---------------------- |
| GET    | `/areas`      | Listar todas las areas |
| GET    | `/areas/{id}` | Obtener area por ID    |

### Tipos de Solicitud

| Metodo | Ruta                    | Descripcion                         |
| ------ | ----------------------- | ----------------------------------- |
| GET    | `/tipos-solicitud`      | Listar todos los tipos de solicitud |
| GET    | `/tipos-solicitud/{id}` | Obtener tipo de solicitud por ID    |

### Stickers

| Metodo | Ruta             | Descripcion                                 |
| ------ | ---------------- | ------------------------------------------- |
| POST   | `/stickers`      | Registrar nueva solicitud y generar sticker |
| GET    | `/stickers`      | Listar stickers generados (paginado)        |
| GET    | `/stickers/{id}` | Obtener detalles de un sticker por ID       |

---

## Enlaces Importantes

- **Video de YouTube explicando la solucion**: [PENDIENTE]
- **URL de despliegue en la nube**: [Despliegue en Instancia AWS EC2](http://3.12.148.0/)

---

## Informacion de Contacto

**Autor y Desarrollador**: Danilo José Arenas Yi

- Email: danilo.arenasyi@gmail.com

---
