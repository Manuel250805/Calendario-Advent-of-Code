package adviento.dia6.modelo;

import adviento.dia6.constantes.CuadriculaConstantes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Rejilla {

    private final Conexiones conexiones;
    private final Distancias distancias;
    private final int lado;

    Rejilla(Conexiones conexiones, Distancias distancias) {
        this.conexiones = conexiones;
        this.distancias = distancias;
        this.lado = calcularLado();
    }

    String centro() {
        if (lado % 2 == 0) {
            throw new IllegalStateException(String.format(CuadriculaConstantes.ERROR_SIN_CENTRO, lado, lado));
        }

        if (lado == 1) {
            return conexiones.luces().iterator().next();
        }

        int mitad = lado - 1;
        String[] esquinas = esquinasContiguas();
        Map<String, Integer> desdeA = distancias.desde(esquinas[0]);
        Map<String, Integer> desdeB = distancias.desde(esquinas[1]);

        for (String luz : conexiones.luces()) {
            if (desdeA.get(luz) == mitad && desdeB.get(luz) == mitad) {
                return luz;
            }
        }

        throw new IllegalStateException(String.format(CuadriculaConstantes.ERROR_SIN_CENTRO, lado, lado));
    }

    Map<String, int[]> coordenadasLocales() {
        int mitad = lado - 1;
        String[] esquinas = esquinasContiguas();
        Map<String, Integer> desdeA = distancias.desde(esquinas[0]);
        Map<String, Integer> desdeB = distancias.desde(esquinas[1]);
        Map<String, int[]> locales = new HashMap<>();

        for (String luz : conexiones.luces()) {
            int x = (desdeA.get(luz) - desdeB.get(luz) + mitad) / 2;
            int y = desdeA.get(luz) - x;
            locales.put(luz, new int[] {x, y});
        }

        return locales;
    }

    private int calcularLado() {
        int calculado = (int) Math.round(Math.sqrt(conexiones.total()));

        if (calculado * calculado != conexiones.total()) {
            throw new IllegalStateException(String.format(CuadriculaConstantes.ERROR_NO_CUADRADA, conexiones.total()));
        }

        return calculado;
    }

    private String[] esquinasContiguas() {
        List<String> esquinas = new ArrayList<>();

        for (String luz : conexiones.luces()) {
            if (conexiones.vecinasDe(luz).size() == CuadriculaConstantes.CONEXIONES_ESQUINA) {
                esquinas.add(luz);
            }
        }

        if (esquinas.size() != 4) {
            throw new IllegalStateException(CuadriculaConstantes.ERROR_SIN_ESQUINAS);
        }

        Map<String, Integer> desdeA = distancias.desde(esquinas.get(0));

        for (String esquina : esquinas) {
            if (desdeA.get(esquina) == lado - 1) {
                return new String[] {esquinas.get(0), esquina};
            }
        }

        throw new IllegalStateException(CuadriculaConstantes.ERROR_SIN_ESQUINAS);
    }
}
