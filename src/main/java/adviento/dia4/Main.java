package adviento.dia4;

import adviento.comun.Lector;
import adviento.comun.Registro;
import adviento.dia4.controlador.ProgramaControlador;
import adviento.dia4.modelo.Programa;
import adviento.dia4.vista.ProgramaVista;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        Programa modelo = new Programa();
        ProgramaVista vista = new ProgramaVista(new Registro());
        ProgramaControlador controlador = new ProgramaControlador(modelo, vista, new Lector());

        if (!controlador.ejecutar(args)) {
            System.exit(1);
        }
    }
}
