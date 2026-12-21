package adviento.dia9.modelo;

import adviento.dia9.constantes.PlacaConstantes;

class Candidatas {

    private final Tablero tablero;
    private int[][] mascaras;

    Candidatas(Tablero tablero) {
        this.tablero = tablero;
        this.mascaras = new int[tablero.filas()][tablero.columnas()];

        for (int r = 0; r < tablero.filas(); r++) {
            for (int c = 0; c < tablero.columnas(); c++) {
                mascaras[r][c] = formasIniciales(tablero.celda(r, c));
            }
        }
    }

    int mascara(int r, int c) {
        return mascaras[r][c];
    }

    void fijar(int r, int c, int mascara) {
        mascaras[r][c] = mascara;
    }

    int[][] copiar() {
        int[][] copia = new int[mascaras.length][];

        for (int i = 0; i < mascaras.length; i++) {
            copia[i] = mascaras[i].clone();
        }

        return copia;
    }

    void restaurar(int[][] copia) {
        mascaras = new int[copia.length][];

        for (int i = 0; i < copia.length; i++) {
            mascaras[i] = copia[i].clone();
        }
    }

    boolean hayContradiccion() {
        for (int r = 0; r < tablero.filas(); r++) {
            for (int c = 0; c < tablero.columnas(); c++) {
                if (!tablero.obstruida(r, c) && mascaras[r][c] == 0) {
                    return true;
                }
            }
        }

        return false;
    }

    int elegirCasilla() {
        int mejor = -1;
        int minimo = Integer.MAX_VALUE;

        for (int r = 0; r < tablero.filas(); r++) {
            for (int c = 0; c < tablero.columnas(); c++) {
                int cantidad = Integer.bitCount(mascaras[r][c]);

                if (cantidad > 1 && cantidad < minimo) {
                    minimo = cantidad;
                    mejor = tablero.identificador(r, c);
                }
            }
        }

        return mejor;
    }

    private int formasIniciales(char caracter) {
        if (caracter == PlacaConstantes.OBSTRUCCION) {
            return 0;
        }

        if (caracter == PlacaConstantes.DANADA) {
            return PlacaConstantes.TODAS_LAS_FORMAS;
        }

        return 1 << PlacaConstantes.FORMAS.indexOf(caracter);
    }
}
