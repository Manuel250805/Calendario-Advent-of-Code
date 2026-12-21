package adviento.dia3.modelo;

import adviento.dia3.constantes.BosqueConstantes;

import java.util.ArrayList;
import java.util.List;

public class Bosque {

    private final char arbol = BosqueConstantes.CARACTER_ARBOL;

    private boolean[][] arboles;
    private int filas;
    private int columnas;

    public void cargar(List<String> lineas) {
        List<String> mapa = new ArrayList<>();

        for (String linea : lineas) {
            String limpia = linea.trim();

            if (!limpia.isEmpty()) {
                mapa.add(limpia);
            }
        }

        filas = mapa.size();
        columnas = 0;

        for (String linea : mapa) {
            columnas = Math.max(columnas, linea.length());
        }

        arboles = new boolean[filas][columnas];

        for (int f = 0; f < filas; f++) {
            String linea = mapa.get(f);

            for (int c = 0; c < linea.length(); c++) {
                arboles[f][c] = linea.charAt(c) == arbol;
            }
        }
    }

    public long cuadradosAlineados() {
        comprobarCargado();

        long total = 0;

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (hayArbol(f, c)) {
                    total += alineadosDesde(f, c);
                }
            }
        }

        return total;
    }

    public long cuadradosRotados() {
        comprobarCargado();

        long total = 0;

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (hayArbol(f, c)) {
                    total += rotadosDesde(f, c);
                }
            }
        }

        return total;
    }

    private long alineadosDesde(int fila, int columna) {
        long total = 0;
        int lado = 1;

        while (fila + lado < filas && columna + lado < columnas) {
            if (hayArbol(fila, columna + lado)
                    && hayArbol(fila + lado, columna)
                    && hayArbol(fila + lado, columna + lado)) {
                total++;
            }

            lado++;
        }

        return total;
    }

    private long rotadosDesde(int fila, int columna) {
        long total = 0;

        for (int df = 1; fila + df < filas; df++) {
            for (int dc = 0; columna + dc < columnas; dc++) {
                if (esCuadrado(fila, columna, df, dc)) {
                    total++;
                }
            }
        }

        return total;
    }

    private boolean esCuadrado(int fila, int columna, int df, int dc) {
        return hayArbol(fila + df, columna + dc)
                && hayArbol(fila - dc, columna + df)
                && hayArbol(fila + df - dc, columna + dc + df);
    }

    private boolean hayArbol(int fila, int columna) {
        if (fila < 0 || fila >= filas || columna < 0 || columna >= columnas) {
            return false;
        }

        return arboles[fila][columna];
    }

    private void comprobarCargado() {
        if (arboles == null) {
            throw new IllegalStateException(BosqueConstantes.ERROR_SIN_CARGAR);
        }
    }
}
