package model;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ZonaDeCarga {
    BlockingQueue<Pedido> pedidos = new LinkedBlockingQueue<>();

    public synchronized void agregarPedido(Pedido pedido) {
        pedidos.add(pedido);
        System.out.println("Se agrego el pedido: " + pedido + " a la zona de carga, estado: " + pedido.getEstado());
    }

    public synchronized Pedido retirarPedido() {
        return pedidos.poll();
    }
}
