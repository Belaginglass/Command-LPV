package sorveteria.command;

public class FechamentoLojaTarefa implements Tarefa {

    private LojaSorvete loja;

    public FechamentoLojaTarefa(LojaSorvete loja) {
        this.loja = loja;
    }

    public void executar() {
        this.loja.fecharLoja();
    }

    public void cancelar() {
        this.loja.abrirLoja();
    }
}