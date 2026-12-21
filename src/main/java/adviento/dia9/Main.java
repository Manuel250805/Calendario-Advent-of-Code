package adviento.dia9;

import java.io.IOException;

import adviento.comun.Lector;
import adviento.comun.Registro;
import adviento.dia9.controlador.PlacaControlador;
import adviento.dia9.modelo.PlacaBase;
import adviento.dia9.vista.PlacaVista;

public class Main {

    public static void main(String[] args) throws IOException {
        Registro registro = new Registro();
        Lector lector = new Lector();

        PlacaControlador controlador = new PlacaControlador(new PlacaBase(), new PlacaVista(registro), lector);

        if (!controlador.ejecutar(args)) {
            System.exit(1);
        }
    }
}
