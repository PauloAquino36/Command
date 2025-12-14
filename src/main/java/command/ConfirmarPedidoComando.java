package command;

public class ConfirmarPedidoComando implements Comando {

    private Pedido pedido;

    public ConfirmarPedidoComando(Pedido pedido) {
        this.pedido = pedido;
    }

    public void executar() {
        this.pedido.confirmarPedido();
    }

    public void desfazer() {
        this.pedido.cancelarPedido();
    }
}
