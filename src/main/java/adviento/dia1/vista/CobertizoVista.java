package adviento.dia1.vista;

import adviento.comun.Registro;
import adviento.dia1.constantes.CobertizoConstantes;

public class CobertizoVista {

    private final Registro registro;

    public CobertizoVista(Registro registro) {
        this.registro = registro;
    }

    public void mostrarProductoMasFrecuentes(int cantidad, long producto) {
        mostrar(CobertizoConstantes.PARTE_1, cantidad, producto);
    }

    public void mostrarProductoMenosFrecuentes(int cantidad, long producto) {
        mostrar(CobertizoConstantes.PARTE_2, cantidad, producto);
    }

    public void mostrarError(String detalle) {
        registro.error(String.format(CobertizoConstantes.ERROR_PROCESAR, detalle));
    }

    private void mostrar(String plantilla, Object... argumentos) {
        registro.info(String.format(plantilla, argumentos));
    }
}
