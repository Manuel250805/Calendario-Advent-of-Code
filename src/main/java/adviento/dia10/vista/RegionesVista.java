package adviento.dia10.vista;

import java.math.BigInteger;

import adviento.comun.Registro;
import adviento.dia10.constantes.RegionesConstantes;

public class RegionesVista {

    private final Registro registro;

    public RegionesVista(Registro registro) {
        this.registro = registro;
    }

    public void mostrarProducto(BigInteger producto) {
        registro.info(String.format(RegionesConstantes.PARTE_1, producto));
    }

    public void mostrarError(String detalle) {
        registro.error(String.format(RegionesConstantes.ERROR_PROCESAR, detalle));
    }

    public void mostrarProductoDifusion(BigInteger producto) {
        registro.info(String.format(RegionesConstantes.PARTE_2, producto));
    }
}
