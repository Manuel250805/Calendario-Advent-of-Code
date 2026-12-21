package adviento.dia11.vista;

import adviento.comun.Registro;
import adviento.dia11.constantes.LogisticaConstantes;

public class LogisticaVista {

    private final Registro registro;

    public LogisticaVista(Registro registro) {
        this.registro = registro;
    }

    public void mostrarUbicacion(long articulo, long ubicacion) {
        registro.info(String.format(LogisticaConstantes.PARTE_1, articulo, ubicacion));
    }

    public void mostrarError(String detalle) {
        registro.error(String.format(LogisticaConstantes.ERROR_PROCESAR, detalle));
    }

    public void mostrarCantidad(long articulo, long cantidad) {
    registro.info(String.format(LogisticaConstantes.PARTE_2, articulo, cantidad));
}
}