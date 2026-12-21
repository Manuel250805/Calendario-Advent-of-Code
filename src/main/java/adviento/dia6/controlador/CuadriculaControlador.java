package adviento.dia6.controlador;

import adviento.comun.Lector;
import adviento.dia6.constantes.CuadriculaConstantes;
import adviento.dia6.modelo.Cuadricula;
import adviento.dia6.vista.CuadriculaVista;

import java.io.IOException;

public class CuadriculaControlador {

    private final Cuadricula modelo;
    private final CuadriculaVista vista;
    private final Lector lector;

    public CuadriculaControlador(Cuadricula modelo, CuadriculaVista vista, Lector lector) {
        this.modelo = modelo;
        this.vista = vista;
        this.lector = lector;
    }

    public boolean ejecutar(String[] argumentos) {
        try {
            modelo.cargar(lector.leer(argumentos, CuadriculaConstantes.RUTA_ENTRADA));

            vista.mostrarLuzCentral(modelo.luzCentral());
            vista.mostrarPosicion(CuadriculaConstantes.LUZ_BUSCADA, modelo.posicion(CuadriculaConstantes.LUZ_BUSCADA));

            return true;
        } catch (IOException | RuntimeException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }
    }
}
