/**
 * Pedido de tipo Encomienda (documentos o paquetes).
 * Requiere validación de peso y embalaje.
 */
public class PedidoEncomienda extends Pedido {

    private double pesoKg;
    private boolean embalajeCorrecto;

    public PedidoEncomienda(String idPedido, String direccionEntrega, double pesoKg, boolean embalajeCorrecto) {
        super(idPedido, direccionEntrega, "Encomienda");
        this.pesoKg = pesoKg;
        this.embalajeCorrecto = embalajeCorrecto;
    }

    // Método SOBRESCRITO (override): comportamiento propio de Encomienda
    @Override
    public void asignarRepartidor() {
        System.out.println("\n[Pedido Encomienda]");
        System.out.println("Asignando repartidor...");
    }

    // Método SOBRECARGADO (overload) y SOBRESCRITO: valida peso y embalaje
    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        if (pesoKg <= 25 && embalajeCorrecto) {
            System.out.println("→ Validando peso y embalaje... OK");
        } else {
            System.out.println("→ Validando peso y embalaje... FALLA (revisar paquete)");
        }
        System.out.println("→ Pedido asignado a " + nombreRepartidor);
    }
}
