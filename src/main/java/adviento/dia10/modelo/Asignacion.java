package adviento.dia10.modelo;

import java.util.Arrays;

import adviento.dia10.constantes.RegionesConstantes;

class Asignacion {

    long minima(long[][] coste) {
        int n = coste.length;
        int m = coste[0].length;

        long[] u = new long[n + 1];
        long[] v = new long[m + 1];
        int[] pareja = new int[m + 1];
        int[] camino = new int[m + 1];

        for (int i = 1; i <= n; i++) {
            pareja[0] = i;

            int j0 = 0;
            long[] minimos = new long[m + 1];
            boolean[] usada = new boolean[m + 1];

            Arrays.fill(minimos, RegionesConstantes.INFINITO);

            do {
                usada[j0] = true;

                int i0 = pareja[j0];
                long delta = RegionesConstantes.INFINITO;
                int j1 = 0;

                for (int j = 1; j <= m; j++) {
                    if (usada[j]) {
                        continue;
                    }

                    long actual = coste[i0 - 1][j - 1] - u[i0] - v[j];

                    if (actual < minimos[j]) {
                        minimos[j] = actual;
                        camino[j] = j0;
                    }

                    if (minimos[j] < delta) {
                        delta = minimos[j];
                        j1 = j;
                    }
                }

                for (int j = 0; j <= m; j++) {
                    if (usada[j]) {
                        u[pareja[j]] += delta;
                        v[j] -= delta;
                    } else {
                        minimos[j] -= delta;
                    }
                }

                j0 = j1;
            } while (pareja[j0] != 0);

            do {
                int j1 = camino[j0];

                pareja[j0] = pareja[j1];
                j0 = j1;
            } while (j0 != 0);
        }

        long total = 0;

        for (int j = 1; j <= m; j++) {
            if (pareja[j] != 0) {
                total += coste[pareja[j] - 1][j - 1];
            }
        }

        return total;
    }
}
