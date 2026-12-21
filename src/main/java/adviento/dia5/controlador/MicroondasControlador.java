package adviento.dia5.controlador;

import adviento.comun.Lector;
import adviento.dia5.constantes.MicroondasConstantes;
import adviento.dia5.modelo.Microondas;
import adviento.dia5.vista.MicroondasVista;

import java.io.IOException;

public class MicroondasControlador {

    private final Microondas modelo;
    private final MicroondasVista vista;
    private final Lector lector;

    public MicroondasControlador(Microondas modelo, MicroondasVista vista, Lector lector) {
        this.modelo = modelo;
        this.vista = vista;
        this.lector = lector;
    }

    public boolean ejecutar(String[] argumentos) {
        try {
            modelo.cargar(lector.leer(argumentos, MicroondasConstantes.RUTA_ENTRADA));

            vista.mostrarSuma(modelo.maximoPulsaciones(), modelo.sumaAlcanzables());
            vista.mostrarSumaSinLimite(modelo.sumaAlcanzablesSinLimite());

            return true;
        } catch (IOException | RuntimeException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }
    }
}
