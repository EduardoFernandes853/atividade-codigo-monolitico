package modularizado;

public class Tarefa {
    String descricao;
    boolean concluida;

    public Tarefa(String descricao) {
        this.descricao = descricao;
        this.concluida = false;
    }

    public String formatarParaExibicao() {
        if (concluida) {
            return "[X] " + descricao;
        } else {
            return "[ ] " + descricao;
        }
    }
}