package adviento.dia10.modelo;

import java.util.Arrays;

import adviento.dia10.constantes.RegionesConstantes;

class Automata {

    private final int[][] siguiente;
    private final boolean[] meta;
    private final int[][] anterioresInicio = new int[RegionesConstantes.DESPLAZAMIENTO_FILA.length][];
    private final int[][] anterioresDatos = new int[RegionesConstantes.DESPLAZAMIENTO_FILA.length][];
    private int[] distancia;

    Automata(int[][] siguiente, boolean[] meta) {
        this.siguiente = siguiente;
        this.meta = meta;

        for (int d = 0; d < anterioresInicio.length; d++) {
            construirAnteriores(d);
        }

        calcularDistancias();
    }

    int tamano() {
        return siguiente.length;
    }

    int siguiente(int estado, int direccion) {
        return siguiente[estado][direccion];
    }

    boolean esMeta(int estado) {
        return meta[estado];
    }

    int distancia(int estado) {
        return distancia[estado];
    }

    int primerAnterior(int direccion, int estado) {
        return anterioresInicio[direccion][estado];
    }

    int finAnteriores(int direccion, int estado) {
        return anterioresInicio[direccion][estado + 1];
    }

    int anterior(int direccion, int posicion) {
        return anterioresDatos[direccion][posicion];
    }

    private void construirAnteriores(int direccion) {
        int n = siguiente.length;
        int[] inicio = new int[n + 1];

        for (int[] fila : siguiente) {
            inicio[fila[direccion] + 1]++;
        }

        for (int i = 0; i < n; i++) {
            inicio[i + 1] += inicio[i];
        }

        int[] datos = new int[n];
        int[] relleno = Arrays.copyOf(inicio, n);

        for (int estado = 0; estado < n; estado++) {
            datos[relleno[siguiente[estado][direccion]]++] = estado;
        }

        anterioresInicio[direccion] = inicio;
        anterioresDatos[direccion] = datos;
    }

    private void calcularDistancias() {
        int n = siguiente.length;
        int[] cola = new int[n];
        int cabeza = 0;
        int fin = 0;

        distancia = new int[n];
        Arrays.fill(distancia, -1);

        for (int i = 0; i < n; i++) {
            if (meta[i]) {
                distancia[i] = 0;
                cola[fin++] = i;
            }
        }

        while (cabeza < fin) {
            int actual = cola[cabeza++];

            for (int d = 0; d < anterioresInicio.length; d++) {
                for (int k = anterioresInicio[d][actual]; k < anterioresInicio[d][actual + 1]; k++) {
                    int previo = anterioresDatos[d][k];

                    if (distancia[previo] < 0) {
                        distancia[previo] = distancia[actual] + 1;
                        cola[fin++] = previo;
                    }
                }
            }
        }
    }
}
