package adviento.dia11;

import java.io.IOException;

import adviento.comun.Lector;
import adviento.comun.Registro;
import adviento.dia11.controlador.LogisticaControlador;
import adviento.dia11.modelo.Logistica;
import adviento.dia11.vista.LogisticaVista;

public class Main {

    public static void main(String[] args) throws IOException {
        Registro registro = new Registro();
        Lector lector = new Lector();

        LogisticaControlador controlador = new LogisticaControlador(new Logistica(), new LogisticaVista(registro), lector);

        if (!controlador.ejecutar(args)) {
            System.exit(1);
        }
    }
}