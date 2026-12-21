package adviento.dia12.modelo;

import adviento.dia12.constantes.TallerConstantes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Esquema {

    private final Map<Character, char[][]> recursivas = new HashMap<>();
    private final Map<Character, char[][]> normales = new HashMap<>();

    Esquema(List<String> lineas) {
        int i = 0;

        while (i < lineas.size()) {
            String cabecera = lineas.get(i).trim();
            int inicio = inicioNombre(cabecera);

            if (inicio < 0) {
                i++;
                continue;
            }

            char nombre = cabecera.charAt(inicio);
            List<List<String>> partes = new ArrayList<>();
            List<String> actual = new ArrayList<>();
            i++;

            while (i < lineas.size() && inicioNombre(lineas.get(i).trim()) < 0) {
                String limpia = lineas.get(i).trim();

                if (limpia.isEmpty()) {
                    if (!actual.isEmpty()) {
                        partes.add(actual);
                        actual = new ArrayList<>();
                    }
                } else {
                    actual.add(limpia);
                }

                i++;
            }

            if (!actual.isEmpty()) {
                partes.add(actual);
            }

            if (partes.size() != 2) {
                throw new IllegalArgumentException(String.format(TallerConstantes.ERROR_SALA_INVALIDA, nombre));
            }

            recursivas.put(nombre, aMatriz(partes.get(0), nombre));
            normales.put(nombre, aMatriz(partes.get(1), nombre));
        }

        if (!recursivas.containsKey(TallerConstantes.SALA_RAIZ)) {
            throw new IllegalArgumentException(String.format(TallerConstantes.ERROR_SALA_DESCONOCIDA, TallerConstantes.SALA_RAIZ));
        }
    }

    char[][] diagrama(char nombre) {
        return buscar(recursivas, nombre);
    }

    char[][] sala(char nombre) {
        return buscar(normales, nombre);
    }

    private char[][] buscar(Map<Character, char[][]> mapa, char nombre) {
        char[][] matriz = mapa.get(nombre);

        if (matriz == null) {
            throw new IllegalArgumentException(String.format(TallerConstantes.ERROR_SALA_DESCONOCIDA, nombre));
        }

        return matriz;
    }

    private int inicioNombre(String linea) {
        for (String prefijo : TallerConstantes.PREFIJOS_SALA) {
            if (linea.startsWith(prefijo) && linea.length() > prefijo.length()) {
                return prefijo.length();
            }
        }

        return -1;
    }

    private char[][] aMatriz(List<String> filas, char nombre) {
        char[][] matriz = new char[filas.size()][];

        for (int f = 0; f < filas.size(); f++) {
            if (filas.get(f).length() != filas.size()) {
                throw new IllegalArgumentException(String.format(TallerConstantes.ERROR_SALA_INVALIDA, nombre));
            }

            matriz[f] = filas.get(f).toCharArray();
        }

        return matriz;
    }
}
