package adviento.dia10.modelo;

import java.util.List;

import adviento.dia10.constantes.RegionesConstantes;

class Refugios {

    private final Recorridos recorridos = new Recorridos();
    private final Asignacion asignacion = new Asignacion();

    long minimoInstrucciones(char[][] region, int numero) {
        List<int[]> robots = recorridos.buscar(region, RegionesConstantes.ROBOT);
        List<int[]> refugios = recorridos.buscar(region, RegionesConstantes.REFUGIO);

        if (robots.size() > refugios.size()) {
            throw new IllegalStateException(String.format(
                    RegionesConstantes.ERROR_FALTAN_REFUGIOS, numero, robots.size(), refugios.size()));
        }

        long[][] coste = new long[robots.size()][refugios.size()];

        for (int i = 0; i < robots.size(); i++) {
            int[][] distancias = recorridos.distanciasDesde(region, robots.get(i));

            for (int j = 0; j < refugios.size(); j++) {
                int distancia = distancias[refugios.get(j)[0]][refugios.get(j)[1]];

                coste[i][j] = distancia < 0 ? RegionesConstantes.SIN_CAMINO : distancia;
            }
        }

        long total = asignacion.minima(coste);

        if (total >= RegionesConstantes.SIN_CAMINO) {
            throw new IllegalStateException(String.format(RegionesConstantes.ERROR_SIN_SOLUCION, numero));
        }

        return total;
    }
}
