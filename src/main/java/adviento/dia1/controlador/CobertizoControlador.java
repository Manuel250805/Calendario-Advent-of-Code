package adviento.dia1.controlador;

import adviento.comun.Lector;
import adviento.dia1.constantes.CobertizoConstantes;
import adviento.dia1.modelo.Cobertizo;
import adviento.dia1.vista.CobertizoVista;

import java.io.IOException;

public class CobertizoControlador {

    private final Cobertizo modelo;
    private final CobertizoVista vista;
    private final Lector lector;

    public CobertizoControlador(Cobertizo modelo, CobertizoVista vista, Lector lector) {
        this.modelo = modelo;
        this.vista = vista;
        this.lector = lector;
    }

    public boolean ejecutar(String[] argumentos) {
        try {
            modelo.cargar(lector.leer(argumentos, CobertizoConstantes.RUTA_ENTRADA));

            int cantidad = CobertizoConstantes.CANTIDAD_IDENTIFICADORES;

            vista.mostrarProductoMasFrecuentes(cantidad, modelo.productoMasFrecuentes(cantidad));
            vista.mostrarProductoMenosFrecuentes(cantidad, modelo.productoMenosFrecuentes(cantidad));

            return true;
        } catch (IOException | RuntimeException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }
    }
}
