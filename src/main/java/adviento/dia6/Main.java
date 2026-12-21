package adviento.dia6;

import adviento.comun.Lector;
import adviento.comun.Registro;
import adviento.dia6.controlador.CuadriculaControlador;
import adviento.dia6.modelo.Cuadricula;
import adviento.dia6.vista.CuadriculaVista;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        Cuadricula modelo = new Cuadricula();
        CuadriculaVista vista = new CuadriculaVista(new Registro());
        CuadriculaControlador controlador = new CuadriculaControlador(modelo, vista, new Lector());

        if (!controlador.ejecutar(args)) {
            System.exit(1);
        }
    }
}
