package adviento.dia10.modelo;

import java.util.Arrays;

import adviento.dia10.constantes.RegionesConstantes;

class Plano {

    private final int filas;
    private final int columnas;
    private final boolean[] muro;
    private final boolean[] refugio;
    private final boolean[] robot;
    private final int totalRobots;
    private final int totalRefugios;

    Plano(char[][] region) {
        int ancho = 0;

        for (char[] fila : region) {
            ancho = Math.max(ancho, fila.length);
        }

        this.filas = region.length;
        this.columnas = ancho;
        this.muro = new boolean[filas * columnas];
        this.refugio = new boolean[filas * columnas];
        this.robot = new boolean[filas * columnas];

        Arrays.fill(muro, true);

        int robots = 0;
        int refugios = 0;

        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < region[r].length; c++) {
                int indice = r * columnas + c;
                char tipo = region[r][c];

                muro[indice] = tipo == RegionesConstantes.CRISTAL;

                if (tipo == RegionesConstantes.REFUGIO) {
                    refugio[indice] = true;
                    refugios++;
                } else if (tipo == RegionesConstantes.ROBOT) {
                    robot[indice] = true;
                    robots++;
                }
            }
        }

        this.totalRobots = robots;
        this.totalRefugios = refugios;
    }

    int casillas() {
        return filas * columnas;
    }

    int totalRobots() {
        return totalRobots;
    }

    int totalRefugios() {
        return totalRefugios;
    }

    boolean esMuro(int posicion) {
        return muro[posicion];
    }

    boolean hayRobot(int posicion) {
        return robot[posicion];
    }

    boolean todosEnRefugio(int[] posiciones) {
        for (int posicion : posiciones) {
            if (!refugio[posicion]) {
                return false;
            }
        }

        return true;
    }

    int destino(int posicion, int direccion) {
        int r = posicion / columnas + RegionesConstantes.DESPLAZAMIENTO_FILA[direccion];
        int c = posicion % columnas + RegionesConstantes.DESPLAZAMIENTO_COLUMNA[direccion];

        if (r < 0 || r >= filas || c < 0 || c >= columnas || muro[r * columnas + c]) {
            return -1;
        }

        return r * columnas + c;
    }

    int[] mover(int[] origen, int direccion) {
        int[] posiciones = origen.clone();
        boolean ascendente = direccion == 0 || direccion == 3;

        for (int k = 0; k < posiciones.length; k++) {
            int i = ascendente ? k : posiciones.length - 1 - k;
            int destino = destino(posiciones[i], direccion);

            if (destino >= 0 && !ocupada(posiciones, destino)) {
                posiciones[i] = destino;
            }
        }

        Arrays.sort(posiciones);

        return posiciones;
    }

    private boolean ocupada(int[] posiciones, int destino) {
        for (int posicion : posiciones) {
            if (posicion == destino) {
                return true;
            }
        }

        return false;
    }
}
