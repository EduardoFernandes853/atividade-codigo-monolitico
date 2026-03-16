package modularizado;

import java.util.ArrayList;

public class ListaDeTarefas {
    ArrayList<Tarefa> tarefas = new ArrayList<>();

    public void adicionar(String descricao) {
        if (!descricao.trim().isEmpty()) {
            Tarefa novaTarefa = new Tarefa(descricao);
            tarefas.add(novaTarefa);
        }
    }

    public ArrayList<Tarefa> obterTodas() {
        return tarefas;
    }
}
