package sorveteria.command;

public class LojaSorvete {

    private String estado;
    private String nome;

    public LojaSorvete(String nome) {
        this.nome = nome;
        this.estado = "Fechada"; // Estado inicial
    }

    public String getEstado() {
        return estado;
    }

    public void abrirLoja() {
        this.estado = "Aberta";
    }

    public void fecharLoja() {
        this.estado = "Fechada";
    }
}