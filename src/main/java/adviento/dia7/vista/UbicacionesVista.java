package adviento.dia7.vista;

import adviento.comun.Registro;
import adviento.dia7.constantes.UbicacionesConstantes;

public class UbicacionesVista {

    private final Registro registro;

    public UbicacionesVista(Registro registro) {
        this.registro = registro;
    }

    public void mostrarCoordenadas(String nombre, long[] coordenadas) {
        registro.info(String.format(UbicacionesConstantes.PARTE_1, nombre, coordenadas[0], coordenadas[1]));
    }

    public void mostrarError(String detalle) {
        registro.error(String.format(UbicacionesConstantes.ERROR_PROCESAR, detalle));
    }

    public void mostrarPala(String nombre, long[] coordenadas) {
        registro.info(String.format(UbicacionesConstantes.PARTE_1, nombre, coordenadas[0], coordenadas[1]));
    }

    public void mostrarBarril(String nombre, long[] coordenadas) {
        registro.info(String.format(UbicacionesConstantes.PARTE_2, nombre, coordenadas[0], coordenadas[1]));
    }
}
