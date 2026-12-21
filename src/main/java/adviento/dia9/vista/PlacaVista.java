package adviento.dia9.vista;

import adviento.comun.Registro;
import adviento.dia9.constantes.PlacaConstantes;

public class PlacaVista {

    private final Registro registro;

    public PlacaVista(Registro registro) {
        this.registro = registro;
    }

    public void mostrarTiempo(long microsegundos) {
        registro.info(
                String.format(PlacaConstantes.PARTE_2, microsegundos)
        );
    }

    public void mostrarError(String detalle) {
        registro.error(
                String.format(PlacaConstantes.ERROR_PROCESAR, detalle)
        );
    }
}
