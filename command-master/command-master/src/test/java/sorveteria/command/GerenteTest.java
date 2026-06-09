package sorveteria.command;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GerenteTest {

    LojaSorvete loja;
    Gerente gerente;

    @BeforeEach
    void setUp() {
        loja = new LojaSorvete("Sorveteria Central");
        gerente = new Gerente();
    }

    @Test
    void deveAbrirLoja() {
        Tarefa abertura = new AberturaLojaTarefa(loja);
        gerente.executarTarefa(abertura);

        assertEquals("Aberta", loja.getEstado());
    }

    @Test
    void deveFecharLoja() {
        // Primeiro abrimos para poder fechar
        Tarefa abertura = new AberturaLojaTarefa(loja);
        gerente.executarTarefa(abertura);

        Tarefa fechamento = new FechamentoLojaTarefa(loja);
        gerente.executarTarefa(fechamento);

        assertEquals("Fechada", loja.getEstado());
    }

    @Test
    void deveCancelarFechamentoLoja() {
        Tarefa abertura = new AberturaLojaTarefa(loja);
        Tarefa fechamento = new FechamentoLojaTarefa(loja);

        gerente.executarTarefa(abertura);
        gerente.executarTarefa(fechamento);

        // Undo no fechamento (deve reabrir)
        gerente.cancelarUltimaTarefa();

        assertEquals("Aberta", loja.getEstado());
    }

    @Test
    void deveCancelarAberturaLoja() {
        Tarefa abertura = new AberturaLojaTarefa(loja);
        gerente.executarTarefa(abertura); // Abre

        gerente.cancelarUltimaTarefa();

        assertEquals("Fechada", loja.getEstado());
    }
}