package monolitico;

import java.util.ArrayList;
import java.util.Scanner;

public class Monolito {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> descricoes = new ArrayList<>();
        ArrayList<Boolean> concluidas = new ArrayList<>();
        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n1. Adicionar Tarefa | 2. Listar Tarefas | 3. Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Digite a tarefa: ");
                String desc = scanner.nextLine();

                if (!desc.trim().isEmpty()) {
                    descricoes.add(desc);
                    concluidas.add(false);
                    System.out.println("Feito!");
                } else {
                    System.out.println("A tarefa não pode ser vazia!");
                }

            } else if (opcao == 2) {
                System.out.println("\n--- Suas Tarefas ---");
                if (descricoes.isEmpty()) {
                    System.out.println("Nenhuma tarefa na lista.");
                } else {
                    for (int i = 0; i < descricoes.size(); i++) {
                        String status = concluidas.get(i) ? "[X]" : "[ ]";
                        System.out.println((i + 1) + ". " + status + " " + descricoes.get(i));
                    }
                }
            } else if (opcao != 3) {
                System.out.println("Opção inválida.");
            }
        }

        System.out.println("Saindo do programa...");
        scanner.close();
    }
}