package adviento.dia6.modelo;

import adviento.dia6.constantes.CuadriculaConstantes;

import java.util.Map;

class Orientador {

    private final Map<String, int[]> locales;

    Orientador(Map<String, int[]> locales) {
        this.locales = locales;
    }

    int[] orientar(String luz) {
        int[] primera = local(CuadriculaConstantes.LUCES_REFERENCIA[0]);

        for (int intercambio = 0; intercambio < 2; intercambio++) {
            for (int signoX = -1; signoX <= 1; signoX += 2) {
                for (int signoY = -1; signoY <= 1; signoY += 2) {
                    int[] giro = {intercambio, signoX, signoY, 0, 0};
                    int[] girada = girar(primera, giro);
                    giro[3] = CuadriculaConstantes.COORDENADAS_REFERENCIA[0][0] - girada[0];
                    giro[4] = CuadriculaConstantes.COORDENADAS_REFERENCIA[0][1] - girada[1];

                    if (coincideConReferencias(giro)) {
                        return mover(girar(local(luz), giro), giro);
                    }
                }
            }
        }

        throw new IllegalStateException(CuadriculaConstantes.ERROR_SIN_ORIENTACION);
    }

    private boolean coincideConReferencias(int[] giro) {
        for (int i = 0; i < CuadriculaConstantes.LUCES_REFERENCIA.length; i++) {
            int[] destino = mover(girar(local(CuadriculaConstantes.LUCES_REFERENCIA[i]), giro), giro);

            if (destino[0] != CuadriculaConstantes.COORDENADAS_REFERENCIA[i][0]
                    || destino[1] != CuadriculaConstantes.COORDENADAS_REFERENCIA[i][1]) {
                return false;
            }
        }

        return true;
    }

    private int[] local(String luz) {
        int[] coordenadas = locales.get(luz);

        if (coordenadas == null) {
            throw new IllegalArgumentException(String.format(CuadriculaConstantes.ERROR_LUZ_DESCONOCIDA, luz));
        }

        return coordenadas;
    }

    private int[] girar(int[] punto, int[] giro) {
        int x = giro[0] == 1 ? punto[1] : punto[0];
        int y = giro[0] == 1 ? punto[0] : punto[1];

        return new int[] {giro[1] * x, giro[2] * y};
    }

    private int[] mover(int[] punto, int[] giro) {
        return new int[] {punto[0] + giro[3], punto[1] + giro[4]};
    }
}
