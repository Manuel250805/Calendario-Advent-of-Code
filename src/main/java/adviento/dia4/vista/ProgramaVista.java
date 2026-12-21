package adviento.dia4.vista;

import adviento.comun.Registro;
import adviento.dia4.constantes.ProgramaConstantes;

public class ProgramaVista {

    private final Registro registro;

    public ProgramaVista(Registro registro) {
        this.registro = registro;
    }

    public void mostrarLongitudCodigo(int longitud) {
        mostrar(ProgramaConstantes.LONGITUD_CODIGO, longitud);
    }

    public void mostrarInstruccionesMinimas(int instrucciones) {
        mostrar(ProgramaConstantes.INSTRUCCIONES_MINIMAS, instrucciones);
    }

    public void mostrarError(String detalle) {
        registro.error(String.format(ProgramaConstantes.ERROR_PROCESAR, detalle));
    }

    private void mostrar(String plantilla, Object... argumentos) {
        registro.info(String.format(plantilla, argumentos));
    }
}
