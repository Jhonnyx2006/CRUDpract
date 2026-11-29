# Ciclo de vida de un artículo de inventario

A continuación se describe el ciclo de vida completo de un dato (en este caso, un artículo de inventario) que involucra a todas las tablas del esquema.  
Se crean los registros necesarios en orden lógico, respetando las claves foráneas y las jerarquías de entidades.  
El ejemplo muestra desde el alta de datos maestros hasta la facturación final de una venta.

---

## Paso 0 – Alta de usuario del sistema
Se registra un usuario con permisos para operar el sistema.  
**Tabla involucrada:** `Usuarios`

```sql
INSERT INTO Usuarios (nombre, apellido, email, password, rol)
VALUES ('Ana', 'López', 'ana@example.com', 'hash123', 'admin');
```

---

## Paso 1 – Alta de direcciones
Se necesitan direcciones para la sucursal, el proveedor y el cliente.  
**Tabla involucrada:** `Direccion`

```sql
-- Dirección de la sucursal
INSERT INTO Direccion (calle, numero_exterior, colonia, ciudad, estado, pais, codigo_postal)
VALUES ('Av. Central', '100', 'Centro', 'CDMX', 'CDMX', 'México', '06000');

-- Dirección del proveedor (empresa)
INSERT INTO Direccion (calle, numero_exterior, colonia, ciudad, estado, pais, codigo_postal)
VALUES ('Calle Industrial', '45', 'Parque Industrial', 'Monterrey', 'NL', 'México', '64000');

-- Dirección del cliente (persona física)
INSERT INTO Direccion (calle, numero_exterior, colonia, ciudad, estado, pais, codigo_postal)
VALUES ('Calle Roble', '12', 'Jardines', 'Guadalajara', 'JAL', 'México', '44100');
```

---

## Paso 2 – Alta de entidades y sus subtipos
Se crean las entidades base y luego sus especializaciones (proveedor y cliente).  
**Tablas involucradas:** `Entidades`, `Empresas`, `Proveedores`, `Personas`, `Clientes`

```sql
-- Entidad proveedor (moral)
INSERT INTO Entidades (tipo, rfc, email, telefono) 
VALUES ('moral', 'ABC123456XYZ', 'ventas@proveedor.com', '555-0101');

INSERT INTO Empresas (id_entidad, razon_social, nombre_comercial)
VALUES (1, 'Tecnología Avanzada S.A. de C.V.', 'TecAvanz');

INSERT INTO Proveedores (id_entidad, contacto, condiciones_pago)
VALUES (1, 'Ing. Pérez', '30 días');

-- Entidad cliente (física)
INSERT INTO Entidades (tipo, rfc, email, telefono) 
VALUES ('fisica', 'PERJ800101ABC', 'juan@cliente.com', '555-0202');

INSERT INTO Personas (id_entidad, nombre, apellido)
VALUES (2, 'Juan', 'Pérez');

INSERT INTO Clientes (id_entidad, es_mostrador, credito_maximo, condiciones_pago)
VALUES (2, false, 50000.00, '15 días');
```

---

## Paso 3 – Historial de direcciones de entidades
Se asocia cada entidad a su dirección actual (fecha_hasta = NULL).  
**Tabla involucrada:** `EntidadDireccionHistorial`

```sql
-- Proveedor usa dirección 2
INSERT INTO EntidadDireccionHistorial (id_entidad, id_direccion, fecha_desde)
VALUES (1, 2, NOW());

-- Cliente usa dirección 3
INSERT INTO EntidadDireccionHistorial (id_entidad, id_direccion, fecha_desde)
VALUES (2, 3, NOW());
```

---

## Paso 4 – Alta de sucursal y su historial de dirección
**Tablas involucradas:** `Sucursales`, `SucursalDireccionHistorial`

```sql
INSERT INTO Sucursales (nombre, telefono) 
VALUES ('Sucursal Centro', '555-0303');

INSERT INTO SucursalDireccionHistorial (id_sucursal, id_direccion, fecha_desde)
VALUES (1, 1, NOW());
```

---

## Paso 5 – Alta de sección y artículo
Se crea una sección para clasificar el producto y luego el artículo mismo.  
**Tablas involucradas:** `Secciones`, `Articulos`

```sql
INSERT INTO Secciones (nombre, descripcion) 
VALUES ('Electrónica', 'Equipos de cómputo y accesorios');

INSERT INTO Articulos (id_seccion, nombre, descripcion, precio, sku, marca, modelo, activo)
VALUES (1, 'Laptop X', 'Laptop 16GB RAM, 512GB SSD', 25000.00, 'LAP-X-001', 'MarcaA', 'ModeloX', true);
```

---

## Paso 6 – Alta de inventario en sucursal
Se indica cuántas unidades del artículo estarán disponibles en la sucursal.  
**Tabla involucrada:** `Inventarios`

```sql
INSERT INTO Inventarios (id_articulo, id_sucursal, stock, stock_minimo)
VALUES (1, 1, 50, 5);
```

---

## Paso 7 – Compra al proveedor
Se registra una compra del artículo al proveedor y su detalle.  
**Tablas involucradas:** `Compras`, `DetalleCompras`

```sql
INSERT INTO Compras (id_entidad, fecha, total, estado)
VALUES (1, NOW(), 50000.00, 'pagada');  -- id_entidad 1 = proveedor

INSERT INTO DetalleCompras (id_compra, id_articulo, cantidad, precio_unitario)
VALUES (1, 1, 10, 22000.00);  -- Se compran 10 laptops a $22,000 c/u
```

*Nota: El stock en `Inventarios` se actualizaría mediante un trigger o lógica de aplicación, quedando en 60 unidades.*

---

## Paso 8 – Venta al cliente
Se registra una venta del artículo al cliente, con su detalle.  
**Tablas involucradas:** `Ventas`, `DetalleVentas`

```sql
INSERT INTO Ventas (id_entidad, fecha, total, metodo_pago, estado, tipo_venta)
VALUES (2, NOW(), 25000.00, 'tarjeta', 'pagada', 'fisica');  -- id_entidad 2 = cliente

INSERT INTO DetalleVentas (id_venta, id_articulo, cantidad, precio_unitario)
VALUES (1, 1, 1, 25000.00);  -- Venta de 1 laptop a precio de lista
```

*El inventario se reduce a 59 unidades.*

---

## Paso 9 – Registro del pago de la venta
**Tabla involucrada:** `Pagos`

```sql
INSERT INTO Pagos (id_venta, metodo, referencia, monto, fecha, estado)
VALUES (1, 'tarjeta', 'AUTH-123456', 25000.00, NOW(), 'confirmado');
```

---

## Paso 10 – Facturación de la venta
**Tabla involucrada:** `Facturas`

```sql
INSERT INTO Facturas (id_venta, folio, fecha, subtotal, iva, total)
VALUES (1, 'FAC-2025-001', NOW(), 21551.72, 3448.28, 25000.00);
```

---

## Posible actualización de dirección (historial)
Si alguna entidad o sucursal cambia de dirección, se cierra el registro anterior y se crea uno nuevo.  
**Tablas involucradas:** `EntidadDireccionHistorial`, `SucursalDireccionHistorial`

```sql
-- Cliente cambia de dirección
UPDATE EntidadDireccionHistorial 
SET fecha_hasta = NOW() 
WHERE id_entidad = 2 AND fecha_hasta IS NULL;

INSERT INTO EntidadDireccionHistorial (id_entidad, id_direccion, fecha_desde)
VALUES (2, 3, NOW());  -- usar la nueva dirección (id 4, por ejemplo)
```

---

## Resumen de tablas involucradas en el ciclo

| Tabla | Participación |
|-------|---------------|
| `Usuarios` | Alta de usuario administrador (paso 0) |
| `Direccion` | Alta de direcciones de sucursal, proveedor, cliente (paso 1) |
| `Entidades` | Alta de proveedor y cliente (paso 2) |
| `Empresas` | Subtipo de entidad moral (proveedor) |
| `Proveedores` | Rol de proveedor |
| `Personas` | Subtipo de entidad física (cliente) |
| `Clientes` | Rol de cliente |
| `EntidadDireccionHistorial` | Asociación de direcciones a entidades (paso 3 y 10) |
| `Sucursales` | Alta de sucursal (paso 4) |
| `SucursalDireccionHistorial` | Asociación de dirección a sucursal (paso 4) |
| `Secciones` | Alta de categoría (paso 5) |
| `Articulos` | Alta del producto (paso 5) |
| `Inventarios` | Stock inicial en sucursal (paso 6) |
| `Compras` | Compra al proveedor (paso 7) |
| `DetalleCompras` | Detalle de la compra (paso 7) |
| `Ventas` | Venta al cliente (paso 8) |
| `DetalleVentas` | Detalle de la venta (paso 8) |
| `Pagos` | Pago de la venta (paso 9) |
| `Factura` | Factura de la venta (paso 10) |