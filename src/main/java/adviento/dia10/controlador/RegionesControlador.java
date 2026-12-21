package adviento.dia10.controlador;

import java.io.IOException;

import adviento.comun.Lector;
import adviento.dia10.constantes.RegionesConstantes;
import adviento.dia10.modelo.Regiones;
import adviento.dia10.vista.RegionesVista;

public class RegionesControlador {

    private final Regiones modelo;
    private final RegionesVista vista;
    private final Lector lector;

    public RegionesControlador(Regiones modelo, RegionesVista vista, Lector lector) {
        this.modelo = modelo;
        this.vista = vista;
        this.lector = lector;
    }

    public boolean ejecutar(String[] argumentos) {
        try {
            modelo.cargar(lector.leer(argumentos, RegionesConstantes.RUTA_ENTRADA));
            vista.mostrarProducto(modelo.producto());
            vista.mostrarProductoDifusion(modelo.productoDifusion());

            return true;
        } catch (IOException | RuntimeException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }
    }
}
