package adviento.dia8.vista;

import adviento.comun.Registro;
import adviento.dia8.constantes.ContrasenaConstantes;

public class ContrasenaVista {

    private final Registro registro;

    public ContrasenaVista(Registro registro) {
        this.registro = registro;
    }

    public void mostrarContrasena(String contrasena) {
        registro.info(String.format(ContrasenaConstantes.PARTE_1, contrasena));
    }

    public void mostrarError(String detalle) {
        registro.error(String.format(ContrasenaConstantes.ERROR_PROCESAR, detalle));
    }

    public void mostrarContrasenaSegura(String contrasena) {
        registro.info(String.format(ContrasenaConstantes.PARTE_2, contrasena));
    }
}
