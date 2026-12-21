package adviento.dia8;

import java.io.IOException;

import adviento.comun.Lector;
import adviento.comun.Registro;
import adviento.dia8.controlador.ContrasenaControlador;
import adviento.dia8.modelo.Contrasena;
import adviento.dia8.vista.ContrasenaVista;

public class Main {

    public static void main(String[] args) throws IOException {
        Registro registro = new Registro();
        Lector lector = new Lector();

        Contrasena modelo = new Contrasena();
        ContrasenaVista vista = new ContrasenaVista(registro);
        ContrasenaControlador controlador = new ContrasenaControlador(modelo, vista, lector);

        if (!controlador.ejecutar(args)) {
            System.exit(1);
        }
    }
}
