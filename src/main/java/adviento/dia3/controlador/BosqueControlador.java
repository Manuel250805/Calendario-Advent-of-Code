package adviento.dia3.controlador;

import adviento.comun.Lector;
import adviento.dia3.constantes.BosqueConstantes;
import adviento.dia3.modelo.Bosque;
import adviento.dia3.vista.BosqueVista;

import java.io.IOException;

public class BosqueControlador {

    private final Bosque modelo;
    private final BosqueVista vista;
    private final Lector lector;

    public BosqueControlador(Bosque modelo, BosqueVista vista, Lector lector) {
        this.modelo = modelo;
        this.vista = vista;
        this.lector = lector;
    }

    public boolean ejecutar(String[] argumentos) {
        try {
            modelo.cargar(lector.leer(argumentos, BosqueConstantes.RUTA_ENTRADA));

            vista.mostrarCuadradosAlineados(modelo.cuadradosAlineados());
            vista.mostrarCuadradosRotados(modelo.cuadradosRotados());

            return true;
        } catch (IOException | RuntimeException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }
    }
}
