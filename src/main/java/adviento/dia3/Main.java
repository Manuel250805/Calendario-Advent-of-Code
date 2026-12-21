package adviento.dia3;

import adviento.comun.Lector;
import adviento.comun.Registro;
import adviento.dia3.controlador.BosqueControlador;
import adviento.dia3.modelo.Bosque;
import adviento.dia3.vista.BosqueVista;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        Bosque modelo = new Bosque();
        BosqueVista vista = new BosqueVista(new Registro());
        BosqueControlador controlador = new BosqueControlador(modelo, vista, new Lector());

        if (!controlador.ejecutar(args)) {
            System.exit(1);
        }
    }
}
