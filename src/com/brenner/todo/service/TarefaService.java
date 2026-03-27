package com.brenner.todo.service;

import com.brenner.todo.model.Tarefa;
import com.brenner.todo.repository.TarefaRepository;

import java.util.List;

public class TarefaService {

    private TarefaRepository repository;
    private int contadorId = 1;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    public void criarTarefa(String descricao) {
        Tarefa tarefa = new Tarefa(contadorId++, descricao);
        repository.salvar(tarefa);
    }

    public List<Tarefa> listarTarefas() {
        return repository.listar();
    }

    public void concluirTarefa(int id) {
        for (Tarefa t : repository.listar()) {
            if (t.getId() == id) {
                t.concluir();
                return;
            }
        }
        System.out.println("Tarefa não encontrada.");
    }

    public void removerTarefa(int id) {
        Tarefa encontrada = null;

        for (Tarefa t : repository.listar()) {
            if (t.getId() == id) {
                encontrada = t;
                return;
            }
        }

        if (encontrada != null) {
            repository.remover(encontrada);
        } else {
            System.out.println("Tarefa não encontrada.");
        }
    }
}
