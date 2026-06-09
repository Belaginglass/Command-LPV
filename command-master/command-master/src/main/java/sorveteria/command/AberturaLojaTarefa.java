package sorveteria.command;

public class AberturaLojaTarefa implements Tarefa {

    private LojaSorvete loja;

    public AberturaLojaTarefa(LojaSorvete loja) {
        this.loja = loja;
    }

    public void executar() {
        this.loja.abrirLoja();
    }

    public void cancelar() {
        this.loja.fecharLoja();
    }
}