package adviento.dia1;

import adviento.comun.Lector;
import adviento.comun.Registro;
import adviento.dia1.controlador.CobertizoControlador;
import adviento.dia1.modelo.Cobertizo;
import adviento.dia1.vista.CobertizoVista;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        Cobertizo modelo = new Cobertizo();
        CobertizoVista vista = new CobertizoVista(new Registro());
        CobertizoControlador controlador = new CobertizoControlador(modelo, vista, new Lector());

        if (!controlador.ejecutar(args)) {
            System.exit(1);
        }
    }
}
