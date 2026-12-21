package adviento.dia5.vista;

import adviento.comun.Registro;
import adviento.dia5.constantes.MicroondasConstantes;

public class MicroondasVista {

    private final Registro registro;

    public MicroondasVista(Registro registro) {
        this.registro = registro;
    }

    public void mostrarSuma(int pulsaciones, long suma) {
        mostrar(MicroondasConstantes.PARTE_1, pulsaciones, suma);
    }

    public void mostrarSumaSinLimite(long suma) {
        mostrar(MicroondasConstantes.PARTE_2, suma);
    }

    public void mostrarError(String detalle) {
        registro.error(String.format(MicroondasConstantes.ERROR_PROCESAR, detalle));
    }

    private void mostrar(String plantilla, Object... argumentos) {
        registro.info(String.format(plantilla, argumentos));
    }
}
