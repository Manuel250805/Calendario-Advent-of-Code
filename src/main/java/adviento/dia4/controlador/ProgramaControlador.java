package adviento.dia4.controlador;

import adviento.comun.Lector;
import adviento.dia4.constantes.ProgramaConstantes;
import adviento.dia4.modelo.Programa;
import adviento.dia4.vista.ProgramaVista;

import java.io.IOException;

public class ProgramaControlador {

    private final Programa modelo;
    private final ProgramaVista vista;
    private final Lector lector;

    public ProgramaControlador(Programa modelo, ProgramaVista vista, Lector lector) {
        this.modelo = modelo;
        this.vista = vista;
        this.lector = lector;
    }

    public boolean ejecutar(String[] argumentos) {
        try {
            modelo.cargar(lector.leer(argumentos, ProgramaConstantes.RUTA_ENTRADA));

            vista.mostrarLongitudCodigo(modelo.longitudCodigo());
            vista.mostrarInstruccionesMinimas(modelo.instruccionesMinimas());

            return true;
        } catch (IOException | RuntimeException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }
    }
}
