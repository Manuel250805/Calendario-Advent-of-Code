package adviento.dia7;

import adviento.comun.Lector;
import adviento.comun.Registro;
import adviento.dia7.controlador.UbicacionesControlador;
import adviento.dia7.modelo.Ubicaciones;
import adviento.dia7.vista.UbicacionesVista;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        Ubicaciones modelo = new Ubicaciones();
        UbicacionesVista vista = new UbicacionesVista(new Registro());
        UbicacionesControlador controlador = new UbicacionesControlador(modelo, vista, new Lector());

        if (!controlador.ejecutar(args)) {
            System.exit(1);
        }
    }
}
