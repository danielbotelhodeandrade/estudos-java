package comparadores;

import classes.Tarefa;
import enums.Status;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class ComparadorPorStatus implements Comparator<Tarefa> {

    private final Map<Status, Integer> pesos = new HashMap<>();

    public ComparadorPorStatus(Status prioridade) {

        pesos.put(prioridade, 0);

        int peso = 1;

        for (Status status : Status.values()) {

            if (status != prioridade) {
                pesos.put(status, peso++);
            }
        }
    }

    @Override
    public int compare(Tarefa t1, Tarefa t2) {

        return Integer.compare(
                pesos.get(t1.getStatus()),
                pesos.get(t2.getStatus())
        );
    }
}