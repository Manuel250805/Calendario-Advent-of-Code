package adviento.dia12.modelo;

import adviento.dia12.constantes.TallerConstantes;

import java.util.HashMap;
import java.util.Map;

class Bloque {

    private final int tamano;
    private final int[] lados;
    private final int[] posiciones;
    private final long[][] distancias;
    private final Map<Long, Integer> indice;

    private Bloque(int tamano, int[] lados, int[] posiciones, long[][] distancias) {
        this.tamano = tamano;
        this.lados = lados;
        this.posiciones = posiciones;
        this.distancias = distancias;
        this.indice = new HashMap<>();

        for (int p = 0; p < lados.length; p++) {
            indice.put(clave(posiciones[p], lados[p]), p);
        }
    }

    static Bloque compactado(int tamano, int[] lados, int[] posiciones, long[][] matriz) {
        int total = lados.length;
        int[] nuevo = new int[total];
        int vivas = 0;

        for (int a = 0; a < total; a++) {
            nuevo[a] = TallerConstantes.SIN_VISITAR;

            for (int b = 0; b < total; b++) {
                if (a != b && matriz[a][b] >= 0) {
                    nuevo[a] = vivas;
                    vivas++;
                    break;
                }
            }
        }

        int[] ladosVivos = new int[vivas];
        int[] posicionesVivas = new int[vivas];
        long[][] distanciasVivas = new long[vivas][vivas];

        for (int a = 0; a < total; a++) {
            if (nuevo[a] < 0) {
                continue;
            }

            ladosVivos[nuevo[a]] = lados[a];
            posicionesVivas[nuevo[a]] = posiciones[a];

            for (int b = 0; b < total; b++) {
                if (nuevo[b] >= 0) {
                    distanciasVivas[nuevo[a]][nuevo[b]] = matriz[a][b];
                }
            }
        }

        return new Bloque(tamano, ladosVivos, posicionesVivas, distanciasVivas);
    }

    int tamano() {
        return tamano;
    }

    int puertas() {
        return lados.length;
    }

    int lado(int puerta) {
        return lados[puerta];
    }

    int posicion(int puerta) {
        return posiciones[puerta];
    }

    long distancia(int origen, int destino) {
        return distancias[origen][destino];
    }

    int puertaEn(int posicion, int lado) {
        Integer puerta = indice.get(clave(posicion, lado));

        return puerta == null ? TallerConstantes.SIN_VISITAR : puerta;
    }

    private static long clave(int posicion, int lado) {
        return (long) posicion * TallerConstantes.LADOS + lado;
    }
}
