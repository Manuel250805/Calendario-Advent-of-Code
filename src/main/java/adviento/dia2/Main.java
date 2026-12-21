package adviento.dia2;

import adviento.comun.Lector;
import adviento.comun.Registro;
import adviento.dia2.controlador.RobotControlador;
import adviento.dia2.modelo.Robot;
import adviento.dia2.vista.RobotVista;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        Robot modelo = new Robot();
        RobotVista vista = new RobotVista(new Registro());
        RobotControlador controlador = new RobotControlador(modelo, vista, new Lector());

        if (!controlador.ejecutar(args)) {
            System.exit(1);
        }
    }
}
