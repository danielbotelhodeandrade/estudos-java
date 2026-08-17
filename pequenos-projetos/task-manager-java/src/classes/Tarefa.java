package classes;

import enums.Prioridade;
import enums.Status;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Tarefa implements Comparable<Tarefa> {
    private String titulo;
    private Prioridade prioridade;
    private Status status;

    static Exibicao exibir = new Exibicao();
    static Menu menu = new Menu();
    static Scanner scanner = new Scanner(System.in);

    @Override
    public int compareTo(Tarefa outra) {
        return this.prioridade.compareTo(outra.prioridade);
    }

    public Tarefa(String nome, Prioridade prioridade, Status status) {
        this.titulo = nome;
        this.prioridade = prioridade;
        this.status = status;
    }

    public static void criarTarefa(List<Tarefa> tarefas) {
        String nome;
        Prioridade prioridade;
        Status status;

        System.out.printf("%n===== CRIANDO TAREFA =====%n%n");
        System.out.printf("%nNome da tarefa: ");
        nome = scanner.nextLine();
        prioridade = menu.prioridade();
        status = menu.status();

        tarefas.add(new Tarefa(nome, prioridade, status));
    }

    public static void removerTarefa(List<Tarefa> tarefas) {
        Tarefa tarefaEscolhida = menu.removerTarefa(tarefas);
        System.out.printf("%nTarefa '%s' removida.%n",
                tarefaEscolhida.getNome());
        tarefas.remove(tarefaEscolhida);
    }

    public static void editarTarefa(List<Tarefa> tarefas) {
        Tarefa tarefaEscolhida = menu.editarTerefa(tarefas);
        switch (menu.atributosTarefa(tarefaEscolhida)) {
            case 1:
                System.out.printf("%nNovo nome: ");
                tarefaEscolhida.setNome(scanner.nextLine());
                break;
            case 2:
                tarefaEscolhida.setPrioridade(menu.editarPrioridade(tarefaEscolhida));
                break;
            case 3:
                tarefaEscolhida.setStatus(menu.editarStatus(tarefaEscolhida));
                break;
            default: break;
        }
    }


    @Override
    public String toString() {
        return "Tarefa {" +
                "Nome: " + titulo +
                ", " + prioridade.getDescricao() +
                ", Status: " + status.getDescricao() +
                '}';
    }

    public String getNome() {
        return titulo;
    }

    public void setNome(String nome) {
        this.titulo = nome;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
