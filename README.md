# SpeedFast - Sistema de Asignación de Repartidores

Proyecto académico que implementa una jerarquía de clases en Java aplicando
**polimorfismo** mediante:

- **Sobrecarga (overload):** `asignarRepartidor()` y `asignarRepartidor(String nombreRepartidor)`.
- **Sobrescritura (override):** cada subclase personaliza ambos métodos según su lógica de negocio.

## Estructura de clases

- `Pedido` — clase base (idPedido, direccionEntrega, tipoPedido).
- `PedidoComida` — valida mochila térmica.
- `PedidoEncomienda` — valida peso y embalaje.
- `PedidoExpress` — busca repartidor más cercano con disponibilidad inmediata.
- `Main` — clase de prueba que instancia los 3 tipos de pedido y llama a ambas versiones del método.

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Ejecutar la clase `Main`.

## Salida esperada

```
[Pedido Comida]
Asignando repartidor...
→ Verificando mochila térmica... OK
→ Pedido asignado a Juan Pérez

[Pedido Encomienda]
Asignando repartidor...
→ Validando peso y embalaje... OK
→ Pedido asignado a Camila Soto

[Pedido Express]
Asignando repartidor...
→ Repartidor más cercano con disponibilidad inmediata encontrado.
→ Pedido asignado a Luis Díaz
```

## Autor
Juan Andrés Miranda Sepúlveda
