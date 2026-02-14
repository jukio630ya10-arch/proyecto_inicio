# ¿Dónde se guardan los datos?

Este proyecto guarda datos en la base de datos **MySQL** `ventas_db` (configurada en `application.properties`).

## Tablas y datos

### Módulo original (ventas)
- `usuario`: usuarios que aparecen en `/usuarios`.
- `venta`: cabecera de venta (fecha, cliente, total, usuario que registra).
- `venta_detalle`: detalle por producto de cada venta.

> Nota: en este módulo el campo `cliente` se guarda como **texto** en `venta.cliente` (no existe una tabla `cliente` separada en el código actual).

### Módulo inventario
- `categoria`: categorías de productos.
- `producto`: productos con stock y precio.
- `usuario_sistema`: usuarios operativos del módulo inventario.
- `movimiento_inventario`: entradas y salidas de stock.

## Script a ejecutar

Ejecuta este archivo en MySQL para crear todas las tablas:

- `docs/mysql_schema.sql`

Por ejemplo:

```sql
SOURCE /ruta/a/tu/proyecto/docs/mysql_schema.sql;
```
