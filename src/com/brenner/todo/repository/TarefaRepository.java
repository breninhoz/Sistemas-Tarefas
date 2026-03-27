package com.brenner.todo.repository;

import com.brenner.todo.model.Tarefa;
import java.util.ArrayList;
import java.util.List;

public class TarefaRepository {

    private List<Tarefa> tarefas = new ArrayList<>();

    public void salvar(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public List<Tarefa> listar() {
        return tarefas;
    }

    public void remover(Tarefa tarefa) {
        tarefas.remove(tarefa);
    }
}
