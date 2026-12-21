package adviento.dia12.modelo;

import adviento.dia12.constantes.TallerConstantes;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

class ConstructorBloques {

    private final Esquema esquema;
    private final Buscador buscador;
    private final Map<Integer, Bloque> bloques = new HashMap<>();

    ConstructorBloques(Esquema esquema, Buscador buscador) {
        this.esquema = esquema;
        this.buscador = buscador;
    }

    Bloque[][] hijos(char nombre, int nivel) {
        char[][] diagrama = esquema.diagrama(nombre);
        int lado = diagrama.length;
        Bloque[][] hijos = new Bloque[lado][lado];

        for (int f = 0; f < lado; f++) {
            for (int c = 0; c < lado; c++) {
                hijos[f][c] = bloque(diagrama[f][c], nivel);
            }
        }

        return hijos;
    }

    private Bloque bloque(char nombre, int nivel) {
        int clave = nivel * TallerConstantes.CLAVE_NOMBRE + nombre;

        if (bloques.containsKey(clave)) {
            return bloques.get(clave);
        }

        Bloque resultado = nivel == 0 ? bloqueBase(nombre) : bloqueCompuesto(nombre, nivel);
        bloques.put(clave, resultado);

        return resultado;
    }

    private Bloque bloqueBase(char nombre) {
        char[][] sala = esquema.sala(nombre);
        int n = sala.length;
        List<int[]> puertas = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (sala[i][0] == TallerConstantes.VACIO) {
                puertas.add(new int[] {TallerConstantes.OESTE, i, i, 0});
            }

            if (sala[i][n - 1] == TallerConstantes.VACIO) {
                puertas.add(new int[] {TallerConstantes.ESTE, i, i, n - 1});
            }

            if (sala[0][i] == TallerConstantes.VACIO) {
                puertas.add(new int[] {TallerConstantes.NORTE, i, 0, i});
            }

            if (sala[n - 1][i] == TallerConstantes.VACIO) {
                puertas.add(new int[] {TallerConstantes.SUR, i, n - 1, i});
            }
        }

        int total = puertas.size();
        int[] lados = new int[total];
        int[] posiciones = new int[total];
        long[][] matriz = new long[total][total];

        for (int a = 0; a < total; a++) {
            int[] puerta = puertas.get(a);
            lados[a] = puerta[0];
            posiciones[a] = puerta[1];

            int[][] distancia = recorrer(sala, puerta[2], puerta[3]);

            for (int b = 0; b < total; b++) {
                int[] otra = puertas.get(b);
                matriz[a][b] = distancia[otra[2]][otra[3]];
            }
        }

        return Bloque.compactado(n, lados, posiciones, matriz);
    }

    private int[][] recorrer(char[][] sala, int filaInicial, int columnaInicial) {
        int n = sala.length;
        int[][] distancia = new int[n][n];

        for (int[] fila : distancia) {
            Arrays.fill(fila, TallerConstantes.SIN_VISITAR);
        }

        Queue<int[]> cola = new ArrayDeque<>();
        distancia[filaInicial][columnaInicial] = 0;
        cola.add(new int[] {filaInicial, columnaInicial});

        while (!cola.isEmpty()) {
            int[] actual = cola.remove();

            for (int d = 0; d < TallerConstantes.LADOS; d++) {
                int f = actual[0] + TallerConstantes.DESPLAZAMIENTO_FILA[d];
                int c = actual[1] + TallerConstantes.DESPLAZAMIENTO_COLUMNA[d];

                if (f >= 0 && f < n && c >= 0 && c < n && sala[f][c] == TallerConstantes.VACIO
                        && distancia[f][c] == TallerConstantes.SIN_VISITAR) {
                    distancia[f][c] = distancia[actual[0]][actual[1]] + 1;
                    cola.add(new int[] {f, c});
                }
            }
        }

        return distancia;
    }

    private Bloque bloqueCompuesto(char nombre, int nivel) {
        Bloque[][] hijos = hijos(nombre, nivel - 1);
        Union union = new Union(hijos);
        int tamanoHijo = hijos[0][0].tamano();
        List<Integer> frontera = new ArrayList<>();

        for (int nodo = 0; nodo < union.nodos(); nodo++) {
            if (union.esFrontera(nodo)) {
                frontera.add(nodo);
            }
        }

        int total = frontera.size();
        int[] lados = new int[total];
        int[] posiciones = new int[total];
        long[][] matriz = new long[total][total];

        for (int a = 0; a < total; a++) {
            int nodo = frontera.get(a);
            lados[a] = union.ladoDe(nodo);
            boolean horizontal = lados[a] == TallerConstantes.OESTE || lados[a] == TallerConstantes.ESTE;
            int bloqueFila = horizontal ? union.filaDe(nodo) : union.columnaDe(nodo);
            posiciones[a] = bloqueFila * tamanoHijo + union.posicionDe(nodo);
        }

        for (int a = 0; a < total; a++) {
            List<Integer> fuente = new ArrayList<>();
            fuente.add(frontera.get(a));
            long[] distancia = buscador.distancias(union, fuente);

            for (int b = 0; b < total; b++) {
                long valor = distancia[frontera.get(b)];
                matriz[a][b] = valor == TallerConstantes.INFINITO ? TallerConstantes.SIN_CAMINO : valor;
            }
        }

        return Bloque.compactado(tamanoHijo * hijos.length, lados, posiciones, matriz);
    }
}
