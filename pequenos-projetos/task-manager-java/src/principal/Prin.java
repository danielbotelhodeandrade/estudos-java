package principal;

import classes.Exibicao;
import classes.Menu;
import classes.Tarefa;
import enums.Prioridade;
import enums.Status;
import comparadores.*;

import java.util.*;

public class Prin {
    public static void main(String[] args) {

        List<Tarefa> tarefas = new ArrayList<>();

        Exibicao exibicao = new Exibicao();
        Menu menu = new Menu();
        Comparator<Tarefa> comparadorPrioridade = new ComparadorPorPrioridade();
        Comparator<Tarefa> comparadorStatusConcluida = new ComparadorPorStatus(Status.CONCLUIDA);
        Comparator<Tarefa> comparadorStatusAberta = new ComparadorPorStatus(Status.ABERTA);
        Scanner scanner = new Scanner(System.in);

        inicializar(tarefas);
        exibicao.tarefasTotais(tarefas);

        do {
            switch(menu.principal()) {
                case 1:
                    Tarefa.criarTarefa(tarefas);
                    break;
                case 2:
                    Tarefa.removerTarefa(tarefas);
                    break;
                case 3:
                    Tarefa.editarTarefa(tarefas);
                    break;
                case 4:
                    switch (menu.ordenacoes()) {
                        case 1:
                            Collections.sort(tarefas, Comparator.comparing(Tarefa::getNome));
                            exibicao.tarefasTotais(tarefas);
                            break;
                        case 2:
                            Collections.sort(tarefas, comparadorPrioridade);
                            exibicao.tarefasTotais(tarefas);
                            break;
                        case 3:
                            Collections.sort(tarefas, comparadorPrioridade.reversed());
                            exibicao.tarefasTotais(tarefas);
                            break;
                        case 4:
                            Collections.sort(tarefas, comparadorStatusAberta);
                            exibicao.tarefasTotais(tarefas);
                            break;
                        case 5:
                            Collections.sort(tarefas, comparadorStatusConcluida);
                            exibicao.tarefasTotais(tarefas);
                            break;
                        default: break;
                    }
                    break;
                case 5:
                    return;
                default:
                    System.out.println("ESCOLHA INÁLIDA!");
                    break;
            }
        } while (true);
    }

    public static void inicializar(List<Tarefa> tarefas) {
        tarefas.add(new Tarefa("Resolver lista de física",
                Prioridade.MEDIA, Status.NAO_ABERTA));
        tarefas.add(new Tarefa("Fazer relatório de P.I",
                Prioridade.ALTA, Status.ABERTA));
        tarefas.add(new Tarefa("Pagar mensalidade",
                Prioridade.ALTA, Status.CONCLUIDA));
        tarefas.add(new Tarefa("Fazer atividade de Gestão de Projetos",
                Prioridade.BAIXA, Status.NAO_ABERTA));
        tarefas.add(new Tarefa("Fazer atividade de Paradigmas da Programação",
                Prioridade.MEDIA, Status.ABERTA));
        tarefas.add(new Tarefa("Montar circuito no arduino",
                Prioridade.BAIXA, Status.CONCLUIDA));
        tarefas.add(new Tarefa("Responder Avaliação Institucional",
                Prioridade.BAIXA, Status.CONCLUIDA));
    }
}
