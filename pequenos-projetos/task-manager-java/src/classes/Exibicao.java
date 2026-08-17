package classes;

import comparadores.ComparadorPorStatus;
import enums.Status;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Exibicao {
    Scanner scanner = new Scanner(System.in);

    public void tarefasTotais(List<Tarefa> tarefas) {

        System.out.printf("%n%-90s %-15s %-15s%n",
                "TAREFA", "PRIORIDADE", "STATUS");

        System.out.println("----------------------------------------------------------------------------------------------------------------------------");

        for (Tarefa tarefa : tarefas) {
            System.out.printf("%-90s %-15s %-15s%n",
                    tarefa.getNome(),
                    tarefa.getPrioridade().getDescricao(),
                    tarefa.getStatus().getDescricao());
        }
    }

    public void removerTarefa(List<Tarefa> tarefas, Status status) {

        Comparator<Tarefa> comparador = new ComparadorPorStatus(Status.CONCLUIDA);

        if (status == Status.CONCLUIDA) {
            tarefas.sort(comparador);
        } else {
            tarefas.sort(comparador.reversed());
        }

        System.out.printf("%n%-94s %-15s%n",
                "TAREFA A REMOVER", "STATUS");

        System.out.println("----------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < tarefas.size(); i++) {
            System.out.printf((i + 1) + " - %-90s %-15s%n",
                    tarefas.get(i).getNome(),
                    tarefas.get(i).getStatus().getDescricao());
        }
    }

    public void editarTarefa(List<Tarefa> tarefas) {

        Collections.sort(tarefas);

        System.out.printf("%n%-90s %-15s %-15s%n",
                "TAREFA A EDITAR", "PRIORIDADE", "STATUS");

        System.out.println("----------------------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < tarefas.size(); i++) {
            System.out.printf((i + 1) + " - %-90s %-15s %-15s%n",
                    tarefas.get(i).getNome(),
                    tarefas.get(i).getPrioridade().getDescricao(),
                    tarefas.get(i).getStatus().getDescricao());
        }
    }

    public void atributosTarefa(){
        System.out.printf("%n  1 - Nome" +
                "%n  2 - Prioridade" +
                "%n  3 - Status%n");
    }

    public void prioridades(){
        System.out.printf("%n  1 - Alta" +
                "%n  2 - Media" +
                "%n  3 - Baixa%n");
    }

    public void status(){
        System.out.printf("%n  1 - Não aberta" +
                "%n  2 - Aberta" +
                "%n  3 - Concluída%n");
    }

    public void ordenacoes() {
        System.out.printf("%n  1 - Por ordem alfabética" +
                "%n  2 - Por prioridade (ALTA -> BAIXA)" +
                "%n  3 - Por prioridade (BAIXA -> ALTA)" +
                "%n  4 - Por status (ABERTO -> CONCLUIDO)" +
                "%n  5 - Por status (NÃO ABERTO -> CONCLUÍDO)%n");
    }
}