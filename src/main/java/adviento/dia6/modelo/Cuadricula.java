package adviento.dia6.modelo;

import adviento.dia6.constantes.CuadriculaConstantes;

import java.util.List;

public class Cuadricula {

    private Conexiones conexiones;

    public void cargar(List<String> lineas) {
        conexiones = new Conexiones(lineas);
    }

    public int totalLuces() {
        comprobarCargado();
        return conexiones.total();
    }

    public String luzCentral() {
        comprobarCargado();
        return rejilla().centro();
    }

    public int[] posicion(String luz) {
        comprobarCargado();

        if (!conexiones.contiene(luz)) {
            throw new IllegalArgumentException(String.format(CuadriculaConstantes.ERROR_LUZ_DESCONOCIDA, luz));
        }

        return new Orientador(rejilla().coordenadasLocales()).orientar(luz);
    }

    private Rejilla rejilla() {
        return new Rejilla(conexiones, new Distancias(conexiones));
    }

    private void comprobarCargado() {
        if (conexiones == null) {
            throw new IllegalStateException(CuadriculaConstantes.ERROR_SIN_CARGAR);
        }
    }
}
