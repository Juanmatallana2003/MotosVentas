# MotosTaller Pro

Sistema de gestión para concesionario de motos.
Backend en Java Spring Boot, Frontend en React, Base de datos MySQL.

## Arquitectura

```
Usuario → Frontend (puerto 80) → Backend (puerto 8080) → Base de Datos (puerto 3306)
```

## Estructura del proyecto

```
project/
├── README.md
├── backend/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
└── frontend/
    ├── src/
    ├── nginx.conf
    ├── Dockerfile
    └── package.json
```

---

## Paso 1 — Construir las imágenes Docker

Desde la carpeta raíz del proyecto:

```bash
# Imagen del backend
docker build -t motos-backend ./backend

# Imagen del frontend
docker build -t motos-frontend ./frontend
```

---

## Paso 2 — Crear el volumen

```bash
docker volume create db-volume
```

---

## Paso 3 — Crear las redes Docker

```bash
# Red entre backend y base de datos
docker network create red-back-db

# Red entre backend y frontend
docker network create red-back-front
```

---

## Paso 4 — Ejecutar los contenedores

### 4.1 Base de datos

```bash
docker run -d \
  --name motos-mysql \
  --network red-back-db \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=motos_db \
  -v db-volume:/var/lib/mysql \
  -p 3306:3306 \
  mysql:8.0
```

Espera 20 segundos a que MySQL termine de inicializarse.

### 4.2 Backend

```bash
docker run -d \
  --name motos-backend \
  --network red-back-db \
  -e DB_HOST=motos-mysql \
  -e DB_NAME=motos_db \
  -e DB_USER=root \
  -e DB_PASSWORD=root \
  -p 8080:8080 \
  motos-backend
```

Conectar el backend también a la red del frontend:

```bash
docker network connect red-back-front motos-backend
```

### 4.3 Frontend

```bash
docker run -d \
  --name motos-frontend \
  --network red-back-front \
  -p 80:80 \
  motos-frontend
```

---

## Paso 5 — Verificar que todo está corriendo

```bash
docker ps
```

Debes ver 3 contenedores con estado **Up**:
- motos-mysql
- motos-backend
- motos-frontend

---

## Acceso al sistema

| Servicio | URL |
|----------|-----|
| Frontend | http://localhost |
| API Backend | http://localhost:8080 |
| Base de datos | localhost:3306 |

---

## Comandos útiles

```bash
# Ver logs del backend
docker logs motos-backend

# Ver logs de la base de datos
docker logs motos-mysql

# Ver logs del frontend
docker logs motos-frontend

# Ver redes creadas
docker network ls

# Ver volúmenes
docker volume ls

# Detener todos los contenedores
docker stop motos-frontend motos-backend motos-mysql

# Eliminar contenedores
docker rm motos-frontend motos-backend motos-mysql

# Eliminar imágenes
docker rmi motos-frontend motos-backend

# Eliminar redes
docker network rm red-back-front red-back-db

# Reconstruir todo desde cero
docker build -t motos-backend ./backend
docker build -t motos-frontend ./frontend
```

---

## Endpoints de la API

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | /api/clientes | Lista clientes |
| POST | /api/clientes | Crea cliente |
| PUT | /api/clientes/{id} | Actualiza cliente |
| DELETE | /api/clientes/{id} | Elimina cliente |
| GET | /api/inventario | Lista inventario |
| POST | /api/inventario | Agrega moto |
| PUT | /api/inventario/{id} | Actualiza moto |
| DELETE | /api/inventario/{id} | Elimina moto |
| GET | /api/ventas | Lista ventas |
| POST | /api/ventas | Registra venta |
| DELETE | /api/ventas/{id} | Elimina venta |
| GET | /api/empleados | Lista empleados |
| POST | /api/empleados | Crea empleado |
| PUT | /api/empleados/{id} | Actualiza empleado |
| DELETE | /api/empleados/{id} | Elimina empleado |
| GET | /api/dashboard/stats | Estadísticas |
