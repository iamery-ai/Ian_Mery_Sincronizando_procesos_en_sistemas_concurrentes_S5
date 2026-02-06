package model;

public class Main {
    public static void main(String[] args) {
        ZonaDeCarga zonaDeCarga = new ZonaDeCarga();

        for (int i = 1; i <= 5; i++) {
            zonaDeCarga.agregarPedido(new Pedido(i, "Calle " + i));
        }
        System.out.println();

        Repartidor repartidor = new Repartidor(zonaDeCarga, "Ana");
        Thread threadRepartidor = new Thread(repartidor);
        threadRepartidor.start();

        Repartidor repartidor2 = new Repartidor(zonaDeCarga, "Juan");
        Thread threadRepartidor2 = new Thread(repartidor2);
        threadRepartidor2.start();

        Repartidor repartidor3 = new Repartidor(zonaDeCarga, "Pedro");
        Thread threadRepartidor3 = new Thread(repartidor3);
        threadRepartidor3.start();

        try {
            threadRepartidor.join();
            threadRepartidor2.join();
            threadRepartidor3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Todos los pedidos han sido entregados");

    }
}
