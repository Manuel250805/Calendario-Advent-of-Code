package adviento.dia10;

import java.io.IOException;

import adviento.comun.Lector;
import adviento.comun.Registro;
import adviento.dia10.controlador.RegionesControlador;
import adviento.dia10.modelo.Regiones;
import adviento.dia10.vista.RegionesVista;

public class Main {

    public static void main(String[] args) throws IOException {
        Registro registro = new Registro();
        Lector lector = new Lector();

        RegionesControlador controlador = new RegionesControlador(new Regiones(), new RegionesVista(registro), lector);

        if (!controlador.ejecutar(args)) {
            System.exit(1);
        }
    }
}
