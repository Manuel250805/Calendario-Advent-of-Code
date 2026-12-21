package adviento.dia6.modelo;

import adviento.dia6.constantes.CuadriculaConstantes;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

class Distancias {

    private final Conexiones conexiones;

    Distancias(Conexiones conexiones) {
        this.conexiones = conexiones;
    }

    Map<String, Integer> desde(String origen) {
        Map<String, Integer> distancia = new HashMap<>();

        for (String luz : conexiones.luces()) {
            distancia.put(luz, CuadriculaConstantes.DISTANCIA_SIN_VISITAR);
        }

        Queue<String> cola = new ArrayDeque<>();
        distancia.put(origen, 0);
        cola.add(origen);

        while (!cola.isEmpty()) {
            String actual = cola.remove();

            for (String vecina : conexiones.vecinasDe(actual)) {
                if (distancia.get(vecina) == CuadriculaConstantes.DISTANCIA_SIN_VISITAR) {
                    distancia.put(vecina, distancia.get(actual) + 1);
                    cola.add(vecina);
                }
            }
        }

        return distancia;
    }
}
