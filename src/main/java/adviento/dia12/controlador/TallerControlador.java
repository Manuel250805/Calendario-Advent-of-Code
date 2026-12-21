package adviento.dia12.controlador;

import java.io.IOException;

import adviento.comun.Lector;
import adviento.dia12.constantes.TallerConstantes;
import adviento.dia12.modelo.Taller;
import adviento.dia12.vista.TallerVista;

public class TallerControlador {

    private final Taller modelo;
    private final TallerVista vista;
    private final Lector lector;

    public TallerControlador(Taller modelo, TallerVista vista, Lector lector) {
        this.modelo = modelo;
        this.vista = vista;
        this.lector = lector;
    }

    public boolean ejecutar(String[] argumentos) {
        try {
            modelo.cargar(lector.leer(argumentos, TallerConstantes.RUTA_ENTRADA));
            vista.mostrarPasos(TallerConstantes.EXPANSIONES, modelo.pasosMinimos(TallerConstantes.EXPANSIONES));

            return true;
        } catch (IOException | RuntimeException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }
    }
}