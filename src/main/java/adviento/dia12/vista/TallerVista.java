package adviento.dia12.vista;

import adviento.comun.Registro;
import adviento.dia12.constantes.TallerConstantes;

public class TallerVista {

    private final Registro registro;

    public TallerVista(Registro registro) {
        this.registro = registro;
    }

    public void mostrarPasos(int expansiones, long pasos) {
        registro.info(String.format(TallerConstantes.PARTE_1, expansiones, pasos));
    }

    public void mostrarError(String detalle) {
        registro.error(String.format(TallerConstantes.ERROR_PROCESAR, detalle));
    }
}