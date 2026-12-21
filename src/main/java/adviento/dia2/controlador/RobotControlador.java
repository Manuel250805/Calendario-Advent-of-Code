package adviento.dia2.controlador;

import adviento.comun.Lector;
import adviento.dia2.constantes.RobotConstantes;
import adviento.dia2.modelo.Robot;
import adviento.dia2.vista.RobotVista;

import java.io.IOException;

public class RobotControlador {

    private final Robot modelo;
    private final RobotVista vista;
    private final Lector lector;

    public RobotControlador(Robot modelo, RobotVista vista, Lector lector) {
        this.modelo = modelo;
        this.vista = vista;
        this.lector = lector;
    }

    public boolean ejecutar(String[] argumentos) {
        try {
            modelo.cargar(lector.leer(argumentos, RobotConstantes.RUTA_ENTRADA));

            vista.mostrarDistanciaRecorrida(modelo.distanciaRecorrida());
            vista.mostrarDistanciaReorganizada(modelo.distanciaReorganizada());

            return true;
        } catch (IOException | RuntimeException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }
    }
}
