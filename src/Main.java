/**
 * Clase principal para probar el sistema de asignación de repartidores
 * de SpeedFast, demostrando polimorfismo mediante:
 *  - Sobrescritura (override) de asignarRepartidor()
 *  - Sobrecarga (overload) de asignarRepartidor(String nombreRepartidor)
 */
public class Main {
    public static void main(String[] args) {

        // Se crea un arreglo de tipo Pedido (clase base) apuntando
        // a instancias de las subclases -> POLIMORFISMO
        Pedido[] pedidos = new Pedido[3];

        pedidos[0] = new PedidoComida("PC-001", "Av. Siempre Viva 123");
        pedidos[1] = new PedidoEncomienda("PE-002", "Calle Los Aromos 456", 4.5, true);
        pedidos[2] = new PedidoExpress("PX-003", "Pasaje Las Rosas 789", 1.2, true);

        String[] repartidores = {"Juan Pérez", "Camila Soto", "Luis Díaz"};

        for (int i = 0; i < pedidos.length; i++) {
            // Llamada a la versión SOBRESCRITA (sin argumentos)
            pedidos[i].asignarRepartidor();

            // Llamada a la versión SOBRECARGADA (con nombre del repartidor)
            pedidos[i].asignarRepartidor(repartidores[i]);
        }

        System.out.println();
    }
}
