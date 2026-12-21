package adviento.dia10.modelo;

import java.util.ArrayList;
import java.util.List;

public class Difusion {

    private final Plano plano;
    private final List<int[]> grupos;

    public Difusion(char[][] region) {
        this.plano = new Plano(region);
        this.grupos = new Zonas(plano).agruparRobots();
    }

    public long minimoInstrucciones() {
        if (plano.totalRobots() > plano.totalRefugios()) {
            return -1;
        }

        ConstructorAutomatas constructor = new ConstructorAutomatas(plano);
        List<Automata> automatas = new ArrayList<>();

        for (int[] robots : grupos) {
            automatas.add(constructor.construir(robots));
        }

        if (automatas.isEmpty()) {
            return 0;
        }

        for (Automata automata : automatas) {
            if (automata.distancia(0) < 0) {
                return -1;
            }
        }

        if (automatas.size() == 1) {
            return automatas.get(0).distancia(0);
        }

        return new Busqueda(automatas).minimoInstrucciones();
    }
}
