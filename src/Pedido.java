/**
 * Clase base que representa un pedido genérico del sistema SpeedFast.
 * Contiene los atributos comunes a cualquier tipo de pedido y define
 * el método asignarRepartidor() de forma genérica, el cual será
 * sobrescrito (override) por cada subclase según su lógica propia.
 */
public class Pedido {

    protected String idPedido;
    protected String direccionEntrega;
    protected String tipoPedido;

    public Pedido(String idPedido, String direccionEntrega, String tipoPedido) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.tipoPedido = tipoPedido;
    }

    // Versión genérica (sin parámetros) -> será SOBRESCRITA en las subclases
    public void asignarRepartidor() {
        System.out.println("Asignando repartidor de forma genérica para el pedido " + idPedido + "...");
    }

    // Versión SOBRECARGADA: recibe el nombre del repartidor.
    // Esta firma es la base; cada subclase la sobrescribe además
    // para agregar sus propias validaciones antes de confirmar la asignación.
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Pedido asignado a " + nombreRepartidor);
    }

    public String getIdPedido() {
        return idPedido;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public String getTipoPedido() {
        return tipoPedido;
    }
}
