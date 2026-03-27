package com.brenner.todo.main;

import com.brenner.todo.repository.TarefaRepository;
import com.brenner.todo.service.TarefaService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TarefaRepository repository = new TarefaRepository();
        TarefaService service = new TarefaService(repository);

        int opcao;

        do {
            System.out.println("\n=== TO DO LIST ===");
            System.out.println("1 - Criar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Concluir tarefa");
            System.out.println("4 - Remover tarefa");
            System.out.println("0 - Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Descrição: ");
                    String desc = scanner.nextLine();
                    service.criarTarefa(desc);
                    break;

                case 2:
                    service.listarTarefas().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("ID da tarefa: ");
                    int idConcluir = scanner.nextInt();
                    service.concluirTarefa(idConcluir);
                    break;

                case 4:
                    System.out.print("ID da tarefa: ");
                    int idRemover = scanner.nextInt();
                    service.removerTarefa(idRemover);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
