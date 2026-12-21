package adviento.dia11.controlador;

import java.io.IOException;

import adviento.comun.Lector;
import adviento.dia11.constantes.LogisticaConstantes;
import adviento.dia11.modelo.Logistica;
import adviento.dia11.vista.LogisticaVista;

public class LogisticaControlador {

    private final Logistica modelo;
    private final LogisticaVista vista;
    private final Lector lector;

    public LogisticaControlador(Logistica modelo, LogisticaVista vista, Lector lector) {
        this.modelo = modelo;
        this.vista = vista;
        this.lector = lector;
    }

    public boolean ejecutar(String[] argumentos) {
        try {
            modelo.cargar(lector.leer(argumentos, LogisticaConstantes.RUTA_ENTRADA));
            vista.mostrarUbicacion(LogisticaConstantes.ARTICULO, modelo.ubicacion(LogisticaConstantes.ARTICULO));
            vista.mostrarCantidad(LogisticaConstantes.ARTICULO, modelo.contarUbicaciones(LogisticaConstantes.ARTICULO));

            return true;
        } catch (IOException | RuntimeException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }
    }
}