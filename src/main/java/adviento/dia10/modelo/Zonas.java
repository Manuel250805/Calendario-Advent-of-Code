package adviento.dia10.modelo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

import adviento.dia10.constantes.RegionesConstantes;

class Zonas {

    private final Plano plano;

    Zonas(Plano plano) {
        this.plano = plano;
    }

    List<int[]> agruparRobots() {
        List<int[]> grupos = new ArrayList<>();
        boolean[] visitada = new boolean[plano.casillas()];

        for (int inicio = 0; inicio < visitada.length; inicio++) {
            if (plano.esMuro(inicio) || visitada[inicio]) {
                continue;
            }

            int[] robotsDeLaZona = robotsAlcanzables(inicio, visitada);

            if (robotsDeLaZona.length > 0) {
                Arrays.sort(robotsDeLaZona);
                grupos.add(robotsDeLaZona);
            }
        }

        return grupos;
    }

    private int[] robotsAlcanzables(int inicio, boolean[] visitada) {
        List<Integer> robots = new ArrayList<>();
        Deque<Integer> cola = new ArrayDeque<>();

        visitada[inicio] = true;
        cola.add(inicio);

        while (!cola.isEmpty()) {
            int actual = cola.poll();

            if (plano.hayRobot(actual)) {
                robots.add(actual);
            }

            for (int d = 0; d < RegionesConstantes.DESPLAZAMIENTO_FILA.length; d++) {
                int vecino = plano.destino(actual, d);

                if (vecino >= 0 && !visitada[vecino]) {
                    visitada[vecino] = true;
                    cola.add(vecino);
                }
            }
        }

        int[] resultado = new int[robots.size()];

        for (int i = 0; i < resultado.length; i++) {
            resultado[i] = robots.get(i);
        }

        return resultado;
    }
}
