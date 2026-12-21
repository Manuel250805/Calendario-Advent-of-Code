package adviento.dia10.modelo;

import java.util.ArrayList;
import java.util.List;

import adviento.dia10.constantes.RegionesConstantes;

class Lectura {

    List<char[][]> leer(List<String> lineas) {
        List<char[][]> regiones = new ArrayList<>();
        List<String> actual = new ArrayList<>();

        for (String linea : lineas) {
            String limpia = linea.trim();

            if (limpia.isEmpty()) {
                cerrarRegion(regiones, actual);
                continue;
            }

            validar(limpia);
            actual.add(limpia);
        }

        cerrarRegion(regiones, actual);

        if (regiones.isEmpty()) {
            throw new IllegalArgumentException(RegionesConstantes.ERROR_VACIO);
        }

        return regiones;
    }

    private void cerrarRegion(List<char[][]> regiones, List<String> filas) {
        if (filas.isEmpty()) {
            return;
        }

        char[][] region = new char[filas.size()][];

        for (int r = 0; r < filas.size(); r++) {
            region[r] = filas.get(r).toCharArray();
        }

        regiones.add(region);
        filas.clear();
    }

    private void validar(String linea) {
        for (char c : linea.toCharArray()) {
            boolean valido = c == RegionesConstantes.CRISTAL || c == RegionesConstantes.CAMINO
                    || c == RegionesConstantes.ROBOT || c == RegionesConstantes.REFUGIO;

            if (!valido) {
                throw new IllegalArgumentException(
                        String.format(RegionesConstantes.ERROR_CARACTER_INVALIDO, c, linea));
            }
        }
    }
}
