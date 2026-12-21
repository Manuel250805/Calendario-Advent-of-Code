package adviento.dia10.modelo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

import adviento.dia10.constantes.RegionesConstantes;

class Recorridos {

    List<int[]> buscar(char[][] region, char objetivo) {
        List<int[]> posiciones = new ArrayList<>();

        for (int r = 0; r < region.length; r++) {
            for (int c = 0; c < region[r].length; c++) {
                if (region[r][c] == objetivo) {
                    posiciones.add(new int[]{r, c});
                }
            }
        }

        return posiciones;
    }

    int[][] distanciasDesde(char[][] region, int[] origen) {
        int[][] distancias = new int[region.length][];

        for (int r = 0; r < region.length; r++) {
            distancias[r] = new int[region[r].length];
            Arrays.fill(distancias[r], -1);
        }

        Deque<int[]> cola = new ArrayDeque<>();

        distancias[origen[0]][origen[1]] = 0;
        cola.add(origen);

        while (!cola.isEmpty()) {
            int[] actual = cola.poll();

            for (int d = 0; d < RegionesConstantes.DESPLAZAMIENTO_FILA.length; d++) {
                int nr = actual[0] + RegionesConstantes.DESPLAZAMIENTO_FILA[d];
                int nc = actual[1] + RegionesConstantes.DESPLAZAMIENTO_COLUMNA[d];

                boolean dentro = nr >= 0 && nr < region.length && nc >= 0 && nc < region[nr].length;

                if (dentro && region[nr][nc] != RegionesConstantes.CRISTAL && distancias[nr][nc] < 0) {
                    distancias[nr][nc] = distancias[actual[0]][actual[1]] + 1;
                    cola.add(new int[]{nr, nc});
                }
            }
        }

        return distancias;
    }
}
