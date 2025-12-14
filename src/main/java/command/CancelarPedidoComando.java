package command;

public class CancelarPedidoComando implements Comando {

    private Pedido pedido;

    public CancelarPedidoComando(Pedido pedido) {
        this.pedido = pedido;
    }

    public void executar() {
        this.pedido.cancelarPedido();
    }

    public void desfazer() {
        this.pedido.confirmarPedido();
    }
}
