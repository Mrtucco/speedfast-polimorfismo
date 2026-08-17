/**
 * Pedido de tipo Comida (restaurantes).
 * Requiere que el repartidor cuente con mochila térmica.
 */
public class PedidoComida extends Pedido {

    private boolean mochilaTermica;

    public PedidoComida(String idPedido, String direccionEntrega) {
        super(idPedido, direccionEntrega, "Comida");
        this.mochilaTermica = true; // se valida al asignar el repartidor
    }

    // Método SOBRESCRITO (override): comportamiento propio de Comida
    @Override
    public void asignarRepartidor() {
        System.out.println("\n[Pedido Comida]");
        System.out.println("Asignando repartidor...");
    }

    // Método SOBRECARGADO (overload) y además SOBRESCRITO respecto al padre:
    // valida la mochila térmica antes de confirmar la asignación.
    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        if (mochilaTermica) {
            System.out.println("→ Verificando mochila térmica... OK");
        } else {
            System.out.println("→ Verificando mochila térmica... FALLA (no cumple requisito)");
        }
        System.out.println("→ Pedido asignado a " + nombreRepartidor);
    }
}
