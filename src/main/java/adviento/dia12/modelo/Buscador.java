package adviento.dia12.modelo;

import adviento.dia12.constantes.TallerConstantes;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

class Buscador {

    long[] distancias(Union union, List<Integer> fuentes) {
        long[] distancia = new long[union.nodos()];
        Arrays.fill(distancia, TallerConstantes.INFINITO);

        PriorityQueue<Pendiente> cola = new PriorityQueue<>();

        for (int fuente : fuentes) {
            distancia[fuente] = 0;
            cola.add(new Pendiente(0, fuente));
        }

        while (!cola.isEmpty()) {
            Pendiente actual = cola.remove();

            if (actual.distancia > distancia[actual.nodo]) {
                continue;
            }

            Bloque hijo = union.hijoDe(actual.nodo);
            int origen = union.puertaDe(actual.nodo);
            int primero = union.primeroDelHijo(actual.nodo);

            for (int destino = 0; destino < hijo.puertas(); destino++) {
                long peso = hijo.distancia(origen, destino);

                if (destino != origen && peso >= 0) {
                    relajar(distancia, cola, primero + destino, actual.distancia + peso);
                }
            }

            if (union.parejaDe(actual.nodo) >= 0) {
                relajar(distancia, cola, union.parejaDe(actual.nodo), actual.distancia + 1);
            }
        }

        return distancia;
    }

    private void relajar(long[] distancia, PriorityQueue<Pendiente> cola, int nodo, long candidata) {
        if (candidata < distancia[nodo]) {
            distancia[nodo] = candidata;
            cola.add(new Pendiente(candidata, nodo));
        }
    }

    private static class Pendiente implements Comparable<Pendiente> {

        private final long distancia;
        private final int nodo;

        private Pendiente(long distancia, int nodo) {
            this.distancia = distancia;
            this.nodo = nodo;
        }

        @Override
        public int compareTo(Pendiente otro) {
            return Long.compare(distancia, otro.distancia);
        }
    }
}
