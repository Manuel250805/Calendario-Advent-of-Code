package adviento.dia5;

import adviento.comun.Lector;
import adviento.comun.Registro;
import adviento.dia5.controlador.MicroondasControlador;
import adviento.dia5.modelo.Microondas;
import adviento.dia5.vista.MicroondasVista;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        Microondas modelo = new Microondas();
        MicroondasVista vista = new MicroondasVista(new Registro());
        MicroondasControlador controlador = new MicroondasControlador(modelo, vista, new Lector());

        if (!controlador.ejecutar(args)) {
            System.exit(1);
        }
    }
}
