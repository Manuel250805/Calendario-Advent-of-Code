package adviento.dia2.vista;

import adviento.comun.Registro;
import adviento.dia2.constantes.RobotConstantes;

public class RobotVista {

    private final Registro registro;

    public RobotVista(Registro registro) {
        this.registro = registro;
    }

    public void mostrarDistanciaRecorrida(int distancia) {
        mostrar(RobotConstantes.PARTE_1, distancia);
    }

    public void mostrarDistanciaReorganizada(int distancia) {
        mostrar(RobotConstantes.PARTE_2, distancia);
    }

    public void mostrarError(String detalle) {
        registro.error(String.format(RobotConstantes.ERROR_PROCESAR, detalle));
    }

    private void mostrar(String plantilla, Object... argumentos) {
        registro.info(String.format(plantilla, argumentos));
    }
}
