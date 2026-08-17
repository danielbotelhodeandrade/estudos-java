package comparadores;

import classes.Tarefa;

import java.util.Comparator;

public class ComparadorPorPrioridade implements Comparator<Tarefa> {
    @Override
    public int compare(Tarefa t1, Tarefa t2) {
        return t1.getPrioridade().compareTo(t2.getPrioridade());
    }
}
