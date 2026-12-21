package adviento.dia9.controlador;

import java.io.IOException;

import adviento.comun.Lector;
import adviento.dia9.constantes.PlacaConstantes;
import adviento.dia9.modelo.PlacaBase;
import adviento.dia9.vista.PlacaVista;

public class PlacaControlador {

    private final PlacaBase modelo;
    private final PlacaVista vista;
    private final Lector lector;

    public PlacaControlador(PlacaBase modelo, PlacaVista vista, Lector lector) {
        this.modelo = modelo;
        this.vista = vista;
        this.lector = lector;
    }

    public boolean ejecutar(String[] argumentos) {
        try {
            modelo.cargar(lector.leer(argumentos, PlacaConstantes.RUTA_ENTRADA));
            vista.mostrarTiempo(modelo.tiempoImpresion());

            return true;
        } catch (IOException | RuntimeException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }
    }
}
