package adviento.dia7.modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Sistema {

    private final Mapa mapa;

    Sistema(Mapa mapa) {
        this.mapa = mapa;
    }

    long resolver(Set<String> ubicaciones, boolean ejeX, String nombre) {
        List<String> nombres = new ArrayList<>(ubicaciones);
        Map<String, Integer> indices = new HashMap<>();

        for (int i = 0; i < nombres.size(); i++) {
            indices.put(nombres.get(i), i);
        }

        int cantidad = nombres.size();
        List<double[]> ecuaciones = new ArrayList<>();

        anadirConocidas(ecuaciones, indices, cantidad, ejeX);
        anadirRelativas(ecuaciones, indices, cantidad, ejeX);
        anadirMedios(ecuaciones, indices, cantidad);

        double[][] matriz = ecuaciones.toArray(new double[0][]);

        return Math.round(new Gauss().resolver(matriz, cantidad, indices.get(nombre)));
    }

    private void anadirConocidas(List<double[]> ecuaciones, Map<String, Integer> indices,
            int cantidad, boolean ejeX) {

        for (Map.Entry<String, long[]> entrada : mapa.conocidas.entrySet()) {
            if (indices.containsKey(entrada.getKey())) {
                double[] fila = new double[cantidad + 1];

                fila[indices.get(entrada.getKey())] = 1;
                fila[cantidad] = entrada.getValue()[ejeX ? 0 : 1];

                ecuaciones.add(fila);
            }
        }
    }

    private void anadirRelativas(List<double[]> ecuaciones, Map<String, Integer> indices,
            int cantidad, boolean ejeX) {

        for (Relativa r : mapa.relativas) {
            if (indices.containsKey(r.nombre) && indices.containsKey(r.origen)) {
                double[] fila = new double[cantidad + 1];

                fila[indices.get(r.nombre)] = 1;
                fila[indices.get(r.origen)] = -1;
                fila[cantidad] = ejeX ? r.dx : r.dy;

                ecuaciones.add(fila);
            }
        }
    }

    private void anadirMedios(List<double[]> ecuaciones, Map<String, Integer> indices, int cantidad) {
        for (Medio m : mapa.medios) {
            if (indices.containsKey(m.nombre)
                    && indices.containsKey(m.a)
                    && indices.containsKey(m.b)) {

                double[] fila = new double[cantidad + 1];

                fila[indices.get(m.nombre)] = 2;
                fila[indices.get(m.a)] = -1;
                fila[indices.get(m.b)] = -1;

                ecuaciones.add(fila);
            }
        }
    }
}
