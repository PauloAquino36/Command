package command;

public class Pedido {

    private int numero;
    private String cliente;
    private String status;

    public Pedido(int numero, String cliente) {
        this.numero = numero;
        this.cliente = cliente;
    }

    public String getStatus() {
        return status;
    }

    public void confirmarPedido() {
        this.status = "Pedido confirmado";
    }

    public void cancelarPedido() {
        this.status = "Pedido cancelado";
    }
}
