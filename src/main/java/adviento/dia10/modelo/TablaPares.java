package adviento.dia10.modelo;

import java.util.Arrays;

import adviento.dia10.constantes.RegionesConstantes;

class TablaPares {

    int[] distancias(Automata a, Automata b) {
        int na = a.tamano();
        int nb = b.tamano();
        int[] distancia = new int[na * nb];
        int[] cola = new int[na * nb];
        int cabeza = 0;
        int fin = 0;

        Arrays.fill(distancia, -1);

        for (int ia = 0; ia < na; ia++) {
            for (int ib = 0; ib < nb; ib++) {
                if (a.esMeta(ia) && b.esMeta(ib)) {
                    distancia[ia * nb + ib] = 0;
                    cola[fin++] = ia * nb + ib;
                }
            }
        }

        while (cabeza < fin) {
            int actual = cola[cabeza++];
            int ia = actual / nb;
            int ib = actual % nb;

            for (int d = 0; d < RegionesConstantes.DESPLAZAMIENTO_FILA.length; d++) {
                for (int p = a.primerAnterior(d, ia); p < a.finAnteriores(d, ia); p++) {
                    for (int q = b.primerAnterior(d, ib); q < b.finAnteriores(d, ib); q++) {
                        int previo = a.anterior(d, p) * nb + b.anterior(d, q);

                        if (distancia[previo] < 0) {
                            distancia[previo] = distancia[actual] + 1;
                            cola[fin++] = previo;
                        }
                    }
                }
            }
        }

        return distancia;
    }
}
