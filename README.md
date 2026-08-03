# API REST - Gestión de Productos

API REST desarrollada con **Spring Boot** y **MySQL** para la gestión de productos, categorías, pedidos y usuarios de una tienda. Implementa operaciones CRUD completas, DTOs para el control de los datos expuestos y filtros de consulta personalizados.

## Tecnologías

- Java 21
- Spring Boot 3.5 (Web, Data JPA)
- MySQL
- Lombok
- Maven

## Cómo ejecutarlo

1. Clona el repositorio.
2. Crea una base de datos MySQL llamada `GESTION_PEDIDOS_BBDD`.
3. Configura las credenciales de acceso mediante variables de entorno (por defecto usa `root` / `changeme` en local):

   ```
   DB_USERNAME=tu_usuario
   DB_PASSWORD=tu_contraseña
   ```

4. Arranca la aplicación con el wrapper de Maven:

   ```bash
   ./mvnw spring-boot:run
   ```

   La API quedará disponible en `http://localhost:8087`.

## Endpoints

### Productos (`/productos`)

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/productos` | Lista todos los productos |
| GET | `/dto/productos` | Lista todos los productos (formato DTO) |
| GET | `/productos/{id}` | Obtiene un producto por id |
| POST | `/productos` | Crea un producto |
| PUT | `/productos/{id}` | Modifica un producto |
| DELETE | `/productos/{id}` | Elimina un producto |
| GET | `/productos/por-categoria/{idCategoria}` | Filtra productos por categoría |
| GET | `/productos/stock-menor/{stock}` | Filtra productos con stock menor que el indicado |

### Categorías (`/categorias`)

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/categorias` | Lista todas las categorías |
| GET | `/categorias/{id}` | Obtiene una categoría por id |
| GET | `/res/categorias/{id}` | Igual que la anterior, devolviendo el estado HTTP explícito |
| POST | `/categorias` | Crea una categoría |
| PUT | `/categorias/{id}` | Modifica una categoría |
| DELETE | `/categorias/{id}` | Elimina una categoría |

### Clientes (`/clientes`)

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/clientes/todos` | Lista todos los clientes |
| GET | `/clientes/por-email/{texto}` | Busca clientes por email |
| GET | `/clientes/algun-pedido` | Lista clientes con algún pedido realizado |
| GET | `/clientes/despues-fecha/{fecha}` | Lista clientes registrados después de una fecha (`AAAA-MM-DD`) |

### Pedidos (`/pedidos`)

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/pedidos/clientes` | Lista clientes con algún pedido realizado |

### Líneas de pedido

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/lineapedido/venta-productos` | Total vendido por producto |

## Estructura del proyecto

```
src/main/java/apirest/gestion/
├── dto/              # DTOs de entrada/salida
├── entidades/        # Entidades JPA
├── repositorio/      # Repositorios Spring Data
├── restcontroller/   # Controladores REST
└── servicios/        # Lógica de negocio
```
