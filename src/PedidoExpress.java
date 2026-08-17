/**
 * Pedido de tipo Compra Express (supermercado o farmacia).
 * Debe asignarse al repartidor más cercano con disponibilidad inmediata.
 */
public class PedidoExpress extends Pedido {

    private double distanciaKm;
    private boolean disponibilidadInmediata;

    public PedidoExpress(String idPedido, String direccionEntrega, double distanciaKm, boolean disponibilidadInmediata) {
        super(idPedido, direccionEntrega, "Express");
        this.distanciaKm = distanciaKm;
        this.disponibilidadInmediata = disponibilidadInmediata;
    }

    // Método SOBRESCRITO (override): comportamiento propio de Express
    @Override
    public void asignarRepartidor() {
        System.out.println("\n[Pedido Express]");
        System.out.println("Asignando repartidor...");
    }

    // Método SOBRECARGADO (overload) y SOBRESCRITO: busca al más cercano y disponible
    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        if (disponibilidadInmediata) {
            System.out.println("→ Repartidor más cercano con disponibilidad inmediata encontrado.");
        } else {
            System.out.println("→ Buscando repartidor alternativo, sin disponibilidad inmediata cercana.");
        }
        System.out.println("→ Pedido asignado a " + nombreRepartidor);
    }
}
