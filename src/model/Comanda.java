package model;

import java.util.ArrayList;
import java.util.List;

public class Comanda {
    private Mesa mesa;
    private List<Pedido> pedidos = new ArrayList<>();

    public Comanda(Mesa mesa) {
        this.mesa = mesa;
        mesa.ocupar();
    }

    public void adicionarPedido(Pedido p) {
        pedidos.add(p);
    }

    public void revisarPedidos() {
        pedidos.forEach(System.out::println);
    }

    public void enviarParaCozinha() {
        pedidos.forEach(Pedido::enviarCozinha);
        System.out.println("Pedido enviado para a cozinha!");
    }

    public double getTotal() {
        return pedidos.stream().mapToDouble(Pedido::getValor).sum();
    }

    public Mesa getMesa() {
        return mesa;
    }
}
