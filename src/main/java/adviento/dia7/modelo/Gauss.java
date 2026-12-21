package adviento.dia7.modelo;

class Gauss {

    private static final double TOLERANCIA = 0.000000001;

    double resolver(double[][] matriz, int columnas, int indiceObjetivo) {
        int[] pivotes = escalonar(matriz, columnas);

        comprobarContradicciones(matriz, columnas);

        int filaObjetivo = pivotes[indiceObjetivo];

        if (filaObjetivo == -1) {
            throw new IllegalStateException(
                    "No se puede determinar la ubicación de forma única");
        }

        for (int i = 0; i < columnas; i++) {
            if (pivotes[i] == -1 && Math.abs(matriz[filaObjetivo][i]) > TOLERANCIA) {
                throw new IllegalStateException(
                        "No se puede determinar la ubicación de forma única");
            }
        }

        return matriz[filaObjetivo][columnas];
    }

    private int[] escalonar(double[][] matriz, int columnas) {
        int filas = matriz.length;
        int filaPivote = 0;
        int[] pivotes = new int[columnas];

        for (int i = 0; i < columnas; i++) {
            pivotes[i] = -1;
        }

        for (int columna = 0; columna < columnas; columna++) {
            if (filaPivote >= filas) {
                break;
            }

            int mejorFila = filaPivote;

            for (int i = filaPivote + 1; i < filas; i++) {
                if (Math.abs(matriz[i][columna]) > Math.abs(matriz[mejorFila][columna])) {
                    mejorFila = i;
                }
            }

            if (Math.abs(matriz[mejorFila][columna]) < TOLERANCIA) {
                continue;
            }

            double[] temporal = matriz[filaPivote];
            matriz[filaPivote] = matriz[mejorFila];
            matriz[mejorFila] = temporal;

            eliminar(matriz, columnas, filaPivote, columna);

            pivotes[columna] = filaPivote;
            filaPivote++;
        }

        return pivotes;
    }

    private void eliminar(double[][] matriz, int columnas, int filaPivote, int columna) {
        double pivote = matriz[filaPivote][columna];

        for (int j = columna; j <= columnas; j++) {
            matriz[filaPivote][j] /= pivote;
        }

        for (int i = 0; i < matriz.length; i++) {
            if (i == filaPivote) {
                continue;
            }

            double factor = matriz[i][columna];

            for (int j = columna; j <= columnas; j++) {
                matriz[i][j] -= factor * matriz[filaPivote][j];
            }
        }
    }

    private void comprobarContradicciones(double[][] matriz, int columnas) {
        for (int i = 0; i < matriz.length; i++) {
            boolean filaCero = true;

            for (int j = 0; j < columnas; j++) {
                if (Math.abs(matriz[i][j]) > TOLERANCIA) {
                    filaCero = false;
                    break;
                }
            }

            if (filaCero && Math.abs(matriz[i][columnas]) > TOLERANCIA) {
                throw new IllegalStateException(
                        "Las instrucciones contienen contradicciones");
            }
        }
    }
}
