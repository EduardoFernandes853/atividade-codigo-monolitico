package modularizado;

import java.util.Scanner;
import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaDeTarefas minhaLista = new ListaDeTarefas();
        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n1. Adicionar Tarefa | 2. Listar Tarefas | 3. Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Digite a tarefa: ");
                String desc = scanner.nextLine();
                minhaLista.adicionar(desc);
                System.out.println("Feito!");
            } else if (opcao == 2) {
                exibirTarefas(minhaLista.obterTodas());
            } else if (opcao != 3) {
                System.out.println("Opção inválida.");
            }
        }

        System.out.println("Saindo...");
        scanner.close();
    }

    private static void exibirTarefas(ArrayList<Tarefa> tarefas) {
        System.out.println("\n--- Suas Tarefas ---");
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa na lista.");
        } else {
            for (int i = 0; i < tarefas.size(); i++) {
                System.out.println((i + 1) + ". " + tarefas.get(i).formatarParaExibicao());
            }
        }
    }
}