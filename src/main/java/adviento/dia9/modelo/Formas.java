package adviento.dia9.modelo;

import adviento.dia9.constantes.PlacaConstantes;

final class Formas {

    private Formas() {
    }

    static boolean contiene(int mascara, int forma) {
        return (mascara & (1 << forma)) != 0;
    }

    static boolean conecta(int forma, int direccion) {
        return (PlacaConstantes.CONEXIONES[forma] & PlacaConstantes.BITS[direccion]) != 0;
    }

    static boolean algunaConecta(int mascara, int direccion) {
        for (int forma = 0; forma < PlacaConstantes.FORMAS.length(); forma++) {
            if (contiene(mascara, forma) && conecta(forma, direccion)) {
                return true;
            }
        }

        return false;
    }

    static boolean algunaNoConecta(int mascara, int direccion) {
        for (int forma = 0; forma < PlacaConstantes.FORMAS.length(); forma++) {
            if (contiene(mascara, forma) && !conecta(forma, direccion)) {
                return true;
            }
        }

        return false;
    }

    static boolean todasConectan(int mascara, int direccion) {
        return !algunaNoConecta(mascara, direccion);
    }

    static int opuesta(int direccion) {
        return (direccion + 2) % PlacaConstantes.BITS.length;
    }
}
