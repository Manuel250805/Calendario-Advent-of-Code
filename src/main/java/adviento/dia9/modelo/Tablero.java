package adviento.dia9.modelo;

import java.util.ArrayList;
import java.util.List;

import adviento.dia9.constantes.PlacaConstantes;

class Tablero {

    private final char[][] celdas;
    private final int filas;
    private final int columnas;

    Tablero(List<String> lineas) {
        List<String> validas = new ArrayList<>();

        for (String linea : lineas) {
            String limpia = linea.trim();

            if (!limpia.isEmpty()) {
                validas.add(limpia);
            }
        }

        if (validas.isEmpty()) {
            throw new IllegalArgumentException(PlacaConstantes.ERROR_VACIO);
        }

        filas = validas.size();
        columnas = validas.get(0).length();
        celdas = new char[filas][];

        for (int r = 0; r < filas; r++) {
            String linea = validas.get(r);

            if (linea.length() != columnas) {
                throw new IllegalArgumentException(
                        String.format(PlacaConstantes.ERROR_LINEA_INVALIDA, linea)
                );
            }

            celdas[r] = linea.toCharArray();

            for (int c = 0; c < columnas; c++) {
                comprobarCaracter(celdas[r][c], linea);
            }
        }
    }

    int filas() {
        return filas;
    }

    int columnas() {
        return columnas;
    }

    int identificador(int r, int c) {
        return r * columnas + c;
    }

    int total() {
        return filas * columnas;
    }

    char celda(int r, int c) {
        return celdas[r][c];
    }

    boolean dentro(int r, int c) {
        return r >= 0 && r < filas && c >= 0 && c < columnas;
    }

    boolean obstruida(int r, int c) {
        return celdas[r][c] == PlacaConstantes.OBSTRUCCION;
    }

    boolean danada(int r, int c) {
        return celdas[r][c] == PlacaConstantes.DANADA;
    }

    int contarCasillasValidas() {
        int total = 0;

        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < columnas; c++) {
                if (!obstruida(r, c)) {
                    total++;
                }
            }
        }

        return total;
    }

    private void comprobarCaracter(char caracter, String linea) {
        boolean conocido = caracter == PlacaConstantes.OBSTRUCCION
                || caracter == PlacaConstantes.DANADA
                || PlacaConstantes.FORMAS.indexOf(caracter) >= 0;

        if (!conocido) {
            throw new IllegalArgumentException(
                    String.format(PlacaConstantes.ERROR_LINEA_INVALIDA, linea)
            );
        }
    }
}
