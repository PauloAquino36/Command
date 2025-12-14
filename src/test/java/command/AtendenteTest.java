package command;

import command.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AtendenteTest {

    Atendente atendente;
    Pedido pedido;

    @BeforeEach
    void setUp() {
        atendente = new Atendente();
        pedido = new Pedido(101, "João Silva");
    }

    @Test
    void deveConfirmarPedido() {
        Comando confirmarPedido = new ConfirmarPedidoComando(pedido);
        atendente.executarComando(confirmarPedido);

        assertEquals("Pedido confirmado", pedido.getStatus());
    }

    @Test
    void deveCancelarPedido() {
        Comando cancelarPedido = new CancelarPedidoComando(pedido);
        atendente.executarComando(cancelarPedido);

        assertEquals("Pedido cancelado", pedido.getStatus());
    }

    @Test
    void deveDesfazerCancelamentoPedido() {
        Comando confirmarPedido = new ConfirmarPedidoComando(pedido);
        Comando cancelarPedido = new CancelarPedidoComando(pedido);

        atendente.executarComando(confirmarPedido);
        atendente.executarComando(cancelarPedido);

        atendente.desfazerUltimoComando();

        assertEquals("Pedido confirmado", pedido.getStatus());
    }

}
