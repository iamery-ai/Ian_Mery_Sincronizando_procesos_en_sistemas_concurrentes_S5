package model;

public class Pedido {
    private int id;
    private String direccionEntrega;
    private static EstadoPedido estado;
    
    public enum EstadoPedido {
        PENDIENTE, EN_REPARTO, ENTREGADO
    }

    public Pedido(int id, String direccionEntrega) {
        this.id = id;
        this.direccionEntrega = direccionEntrega;
        this.estado = EstadoPedido.PENDIENTE; // Initialize with default state
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public  EstadoPedido getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return "Pedido [id=" + id + ", direccionEntrega=" + direccionEntrega + "]";
    }
}
