package adviento.dia12;

import java.io.IOException;

import adviento.comun.Lector;
import adviento.comun.Registro;
import adviento.dia12.controlador.TallerControlador;
import adviento.dia12.modelo.Taller;
import adviento.dia12.vista.TallerVista;

public class Main {

    public static void main(String[] args) throws IOException {
        Registro registro = new Registro();
        Lector lector = new Lector();

        TallerControlador controlador = new TallerControlador(new Taller(), new TallerVista(registro), lector);

        if (!controlador.ejecutar(args)) {
            System.exit(1);
        }
    }
}