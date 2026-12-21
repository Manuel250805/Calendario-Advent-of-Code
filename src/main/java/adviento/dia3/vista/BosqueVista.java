package adviento.dia3.vista;

import adviento.comun.Registro;
import adviento.dia3.constantes.BosqueConstantes;

public class BosqueVista {

    private final Registro registro;

    public BosqueVista(Registro registro) {
        this.registro = registro;
    }

    public void mostrarCuadradosAlineados(long total) {
        mostrar(BosqueConstantes.PARTE_1, total);
    }

    public void mostrarCuadradosRotados(long total) {
        mostrar(BosqueConstantes.PARTE_2, total);
    }

    public void mostrarError(String detalle) {
        registro.error(String.format(BosqueConstantes.ERROR_PROCESAR, detalle));
    }

    private void mostrar(String plantilla, Object... argumentos) {
        registro.info(String.format(plantilla, argumentos));
    }
}
