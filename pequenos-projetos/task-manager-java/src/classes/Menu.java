package classes;

import enums.Prioridade;
import enums.Status;

import java.util.List;
import java.util.Scanner;

public class Menu {
    Scanner scanner = new Scanner(System.in);
    Exibicao exibir = new Exibicao();

    public int principal() {
        System.out.printf("%n===== GERENCIADOR DE TAREFAS =====%n%n");
        System.out.printf("  1 - Criar tarefa%n" +
                "  2 - Remover tarefa%n" +
                "  3 - Editar tarefa%n" +
                "  4 - Listar tarefas ordenadas%n" +
                "  5 - Sair%n%n");
        System.out.print("Escolha: ");

        return scanner.nextInt();
    }

    public Prioridade prioridade() {
        System.out.printf("%nPrioridade:%n" +
                "  1 - Baixa%n" +
                "  2 - Média%n" +
                "  3 - Alta%n%n");

        int opcao;
        do {
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    return Prioridade.BAIXA;
                case 2:
                    return Prioridade.MEDIA;
                case 3:
                    return Prioridade.ALTA;
                default:
                    System.out.printf("%nValor inválido.%n");
            }
        } while (true);
    }

    public Status status() {
        System.out.printf("%nStatus:%n" +
                "  1 - Não aberta%n" +
                "  2 - Aberta%n" +
                "  3 - Concluída%n%n");

        int opcao;
        do {
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    return Status.NAO_ABERTA;
                case 2:
                    return Status.ABERTA;
                case 3:
                    return Status.CONCLUIDA;
                default:
                    System.out.printf("%nValor inválido.%n");
            }
        } while (true);
    }

    public Tarefa removerTarefa(List<Tarefa> tarefas) {
        exibir.removerTarefa(tarefas, Status.CONCLUIDA);
        System.out.printf("%nEscolha: ");
        return tarefas.get(scanner.nextInt() - 1);
    }

    public Tarefa editarTerefa(List<Tarefa> tarefas) {
        exibir.editarTarefa(tarefas);
        System.out.printf("%nEscolha: ");
        return tarefas.get(scanner.nextInt() - 1);
    }

    public int atributosTarefa(Tarefa tarefa) {
        System.out.printf("%nQual item da tarefa '%s' deseja editar?%n",
                tarefa.getNome());
        exibir.atributosTarefa();
        System.out.printf("%nEscolha: ");
        return scanner.nextInt();
    }

    public Prioridade editarPrioridade(Tarefa tarefa) {
        System.out.printf("%nSelecione a nova prioridade da tarefa '%s':%n",
                tarefa.getNome());

        exibir.prioridades();

        do {
            System.out.print("Escolha: ");

            switch (scanner.nextInt()) {
                case 1: return Prioridade.ALTA;
                case 2: return Prioridade.MEDIA;
                case 3: return Prioridade.BAIXA;
                default:
                    System.out.printf("%nValor inválido!%n");
            }
        } while (true);
    }

    public Status editarStatus(Tarefa tarefa) {
        System.out.printf("%nSelecione o novo status da tarefa '%s':%n",
                tarefa.getNome());

        exibir.status();

        do {
            System.out.print("Escolha: ");

            switch (scanner.nextInt()) {
                case 1: return Status.NAO_ABERTA;
                case 2: return Status.ABERTA;
                case 3: return Status.CONCLUIDA;
                default:
                    System.out.printf("%nValor inválido!%n");
            }
        } while (true);
    }

    public int ordenacoes() {
        System.out.printf("%nQual ordenação deseja?%n");
        exibir.ordenacoes();
        System.out.printf("%nEscolha: ");
        return (scanner.nextInt());
    }
}