package model;

public class Pedido {
    private String descricao;
    private double valor;
    private StatusPedido status;

    public Pedido(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
        this.status = StatusPedido.CRIADO;
    }

    public double getValor() {
        return valor;
    }

    public void enviarCozinha() {
        status = StatusPedido.ENVIADO_COZINHA;
    }

    public StatusPedido getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return descricao + " - R$ " + valor + " [" + status + "]";
    }
}
