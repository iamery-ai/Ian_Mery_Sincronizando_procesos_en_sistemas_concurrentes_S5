package model;

public class Repartidor implements Runnable{
    private ZonaDeCarga zonaDeCarga;
    String nombre;

    public Repartidor(ZonaDeCarga zonaDeCarga, String nombre) {
        this.zonaDeCarga = zonaDeCarga;
        this.nombre = nombre;
    }

    @Override
    public void run() {
        while (true) {
            Pedido pedido = zonaDeCarga.retirarPedido();
            if (pedido == null) {
                break;
            }
            pedido.setEstado(Pedido.EstadoPedido.EN_REPARTO);
            System.out.println(nombre + " " + pedido.getEstado() + "  pedido: " + pedido + " a " + pedido.getDireccionEntrega());
            System.out.println();
            try {
                Thread.sleep(1000 + (int)(Math.random() * 2000));
                pedido.setEstado(Pedido.EstadoPedido.ENTREGADO);
                System.out.println(pedido + " " + pedido.getEstado() + " por " + nombre + " en " + pedido.getDireccionEntrega());
                System.out.println();
            } catch (InterruptedException e) {
                e.printStackTrace();
                break;
            }
        }
        System.out.println(nombre + " ha terminado su trabajo");
    }
}
