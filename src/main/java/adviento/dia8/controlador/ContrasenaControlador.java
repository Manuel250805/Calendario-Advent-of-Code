package adviento.dia8.controlador;

import java.io.IOException;

import adviento.comun.Lector;
import adviento.dia8.constantes.ContrasenaConstantes;
import adviento.dia8.modelo.Contrasena;
import adviento.dia8.vista.ContrasenaVista;

public class ContrasenaControlador {

    private final Contrasena modelo;
    private final ContrasenaVista vista;
    private final Lector lector;

    public ContrasenaControlador(Contrasena modelo, ContrasenaVista vista, Lector lector) {
        this.modelo = modelo;
        this.vista = vista;
        this.lector = lector;
    }

    public boolean ejecutar(String[] argumentos) {
        try {
            modelo.cargar(lector.leer(argumentos, ContrasenaConstantes.RUTA_ENTRADA));
            vista.mostrarContrasena(modelo.generar());
            vista.mostrarContrasenaSegura(modelo.generar(ContrasenaConstantes.DESPLAZAMIENTO_PARTE_2));
            return true;
        } catch (IOException | RuntimeException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }
    }
}
