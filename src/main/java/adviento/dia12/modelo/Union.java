package adviento.dia12.modelo;

import adviento.dia12.constantes.TallerConstantes;

class Union {

    private final Bloque[][] hijos;
    private final int[][] inicio;
    private final int nodos;
    private final int[] fila;
    private final int[] columna;
    private final int[] puerta;
    private final int[] pareja;

    Union(Bloque[][] hijos) {
        int lado = hijos.length;
        int total = 0;

        this.hijos = hijos;
        this.inicio = new int[lado][lado];

        for (int f = 0; f < lado; f++) {
            for (int c = 0; c < lado; c++) {
                inicio[f][c] = total;
                total += hijos[f][c].puertas();
            }
        }

        this.nodos = total;
        this.fila = new int[total];
        this.columna = new int[total];
        this.puerta = new int[total];
        this.pareja = new int[total];

        for (int f = 0; f < lado; f++) {
            for (int c = 0; c < lado; c++) {
                for (int p = 0; p < hijos[f][c].puertas(); p++) {
                    int nodo = inicio[f][c] + p;
                    fila[nodo] = f;
                    columna[nodo] = c;
                    puerta[nodo] = p;
                    pareja[nodo] = buscarPareja(f, c, hijos[f][c].lado(p), hijos[f][c].posicion(p));
                }
            }
        }
    }

    int nodos() {
        return nodos;
    }

    int hijosPorLado() {
        return hijos.length;
    }

    Bloque hijoDe(int nodo) {
        return hijos[fila[nodo]][columna[nodo]];
    }

    int puertaDe(int nodo) {
        return puerta[nodo];
    }

    int primeroDelHijo(int nodo) {
        return nodo - puerta[nodo];
    }

    int parejaDe(int nodo) {
        return pareja[nodo];
    }

    int filaDe(int nodo) {
        return fila[nodo];
    }

    int columnaDe(int nodo) {
        return columna[nodo];
    }

    int ladoDe(int nodo) {
        return hijoDe(nodo).lado(puerta[nodo]);
    }

    int posicionDe(int nodo) {
        return hijoDe(nodo).posicion(puerta[nodo]);
    }

    boolean esFrontera(int nodo) {
        int ultimo = hijos.length - 1;
        int lado = ladoDe(nodo);

        return (lado == TallerConstantes.OESTE && columna[nodo] == 0)
                || (lado == TallerConstantes.ESTE && columna[nodo] == ultimo)
                || (lado == TallerConstantes.NORTE && fila[nodo] == 0)
                || (lado == TallerConstantes.SUR && fila[nodo] == ultimo);
    }

    private int buscarPareja(int f, int c, int lado, int posicion) {
        int vf = f;
        int vc = c;
        int opuesto;

        if (lado == TallerConstantes.OESTE) {
            vc--;
            opuesto = TallerConstantes.ESTE;
        } else if (lado == TallerConstantes.ESTE) {
            vc++;
            opuesto = TallerConstantes.OESTE;
        } else if (lado == TallerConstantes.NORTE) {
            vf--;
            opuesto = TallerConstantes.SUR;
        } else {
            vf++;
            opuesto = TallerConstantes.NORTE;
        }

        if (vf < 0 || vf >= hijos.length || vc < 0 || vc >= hijos.length) {
            return TallerConstantes.SIN_VISITAR;
        }

        int vecina = hijos[vf][vc].puertaEn(posicion, opuesto);

        return vecina < 0 ? TallerConstantes.SIN_VISITAR : inicio[vf][vc] + vecina;
    }
}
