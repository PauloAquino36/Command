package command;

import java.util.ArrayList;
import java.util.List;

public class Atendente {

    private List<Comando> comandos = new ArrayList<Comando>();

    public void executarComando(Comando comando) {
        this.comandos.add(comando);
        comando.executar();
    }

    public void desfazerUltimoComando() {
        if (comandos.size() != 0) {
            Comando comando = this.comandos.get(this.comandos.size() - 1);
            comando.desfazer();
            this.comandos.remove(this.comandos.size() - 1);
        }
    }

}
