package adviento.dia9.modelo;

import java.util.List;

import adviento.dia9.constantes.PlacaConstantes;

public class PlacaBase {

    private Tablero tablero;
    private Candidatas candidatas;

    public void cargar(List<String> lineas) {
        tablero = new Tablero(lineas);
        candidatas = new Candidatas(tablero);

        if (!new Resolutor(tablero, candidatas).resolver()) {
            throw new IllegalArgumentException(PlacaConstantes.ERROR_SIN_SOLUCION);
        }
    }

    public long tiempoImpresion() {
        comprobarCargado();

        long total = 0;

        for (int r = 0; r < tablero.filas(); r++) {
            for (int c = 0; c < tablero.columnas(); c++) {
                if (tablero.obstruida(r, c)) {
                    continue;
                }

                total += tiempoDe(r, c);
            }
        }

        return total;
    }

    private long tiempoDe(int r, int c) {
        int mascara = candidatas.mascara(r, c);

        if (Integer.bitCount(mascara) != 1) {
            throw new IllegalStateException(PlacaConstantes.ERROR_SIN_SOLUCION);
        }

        int forma = Integer.numberOfTrailingZeros(mascara);
        long factor = 1L + r + (long) PlacaConstantes.FACTOR_COLUMNA * c;

        return PlacaConstantes.TIEMPOS[forma] * factor;
    }

    private void comprobarCargado() {
        if (candidatas == null) {
            throw new IllegalStateException(PlacaConstantes.ERROR_SIN_CARGAR);
        }
    }
}
