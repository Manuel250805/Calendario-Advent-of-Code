package adviento.dia6.modelo;

import adviento.dia6.constantes.CuadriculaConstantes;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Conexiones {

    private final Map<String, Set<String>> vecinas = new HashMap<>();

    Conexiones(List<String> lineas) {
        for (String linea : lineas) {
            String limpia = linea.trim();

            if (limpia.isEmpty()) {
                continue;
            }

            String[] partes = limpia.split(CuadriculaConstantes.SEPARADOR_LUZ);

            if (partes.length != 2) {
                throw new IllegalArgumentException(String.format(CuadriculaConstantes.ERROR_LINEA_INVALIDA, limpia));
            }

            String luz = partes[0].trim();
            registrar(luz);

            for (String vecina : partes[1].split(CuadriculaConstantes.SEPARADOR_CONEXIONES)) {
                conectar(luz, vecina.trim());
            }
        }
    }

    int total() {
        return vecinas.size();
    }

    Set<String> luces() {
        return vecinas.keySet();
    }

    Set<String> vecinasDe(String luz) {
        return vecinas.get(luz);
    }

    boolean contiene(String luz) {
        return vecinas.containsKey(luz);
    }

    private void conectar(String luz, String vecina) {
        registrar(luz);
        registrar(vecina);
        vecinas.get(luz).add(vecina);
        vecinas.get(vecina).add(luz);
    }

    private void registrar(String luz) {
        if (!vecinas.containsKey(luz)) {
            vecinas.put(luz, new HashSet<>());
        }
    }
}
