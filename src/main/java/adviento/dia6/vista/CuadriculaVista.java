package adviento.dia6.vista;

import adviento.comun.Registro;
import adviento.dia6.constantes.CuadriculaConstantes;

public class CuadriculaVista {

    private final Registro registro;

    public CuadriculaVista(Registro registro) {
        this.registro = registro;
    }

    public void mostrarLuzCentral(String luz) {
        registro.info(String.format(CuadriculaConstantes.PARTE_1, luz));
    }

    public void mostrarPosicion(String luz, int[] posicion) {
        registro.info(String.format(CuadriculaConstantes.PARTE_2, luz, posicion[0], posicion[1]));
    }

    public void mostrarError(String detalle) {
        registro.error(String.format(CuadriculaConstantes.ERROR_PROCESAR, detalle));
    }
}
