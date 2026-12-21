package adviento.dia10.modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import adviento.dia10.constantes.RegionesConstantes;

class ConstructorAutomatas {

    private final Plano plano;

    ConstructorAutomatas(Plano plano) {
        this.plano = plano;
    }

    Automata construir(int[] robots) {
        List<int[]> estados = new ArrayList<>();
        List<int[]> siguientes = new ArrayList<>();
        Map<Estado, Integer> identificadores = new HashMap<>();

        estados.add(robots);
        identificadores.put(new Estado(robots), 0);

        for (int i = 0; i < estados.size(); i++) {
            int[] fila = new int[RegionesConstantes.DESPLAZAMIENTO_FILA.length];

            for (int d = 0; d < fila.length; d++) {
                int[] destino = plano.mover(estados.get(i), d);
                Estado clave = new Estado(destino);
                Integer id = identificadores.get(clave);

                if (id == null) {
                    id = estados.size();

                    if (id >= RegionesConstantes.MAX_ESTADOS_AUTOMATA) {
                        throw new IllegalStateException(RegionesConstantes.ERROR_REGION_GRANDE);
                    }

                    identificadores.put(clave, id);
                    estados.add(destino);
                }

                fila[d] = id;
            }

            siguientes.add(fila);
        }

        boolean[] meta = new boolean[estados.size()];

        for (int i = 0; i < meta.length; i++) {
            meta[i] = plano.todosEnRefugio(estados.get(i));
        }

        return new Automata(siguientes.toArray(new int[0][]), meta);
    }
}
