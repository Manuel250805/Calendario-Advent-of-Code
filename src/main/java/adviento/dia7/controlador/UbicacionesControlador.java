package adviento.dia7.controlador;

import java.io.IOException;

import adviento.comun.Lector;
import adviento.dia7.constantes.UbicacionesConstantes;
import adviento.dia7.modelo.Ubicaciones;
import adviento.dia7.vista.UbicacionesVista;

public class UbicacionesControlador {

    private final Ubicaciones modelo;
    private final UbicacionesVista vista;
    private final Lector lector;

    public UbicacionesControlador(Ubicaciones modelo, UbicacionesVista vista, Lector lector) {
        this.modelo = modelo;
        this.vista = vista;
        this.lector = lector;
    }

    public boolean ejecutar(String[] argumentos) {
        try {
            modelo.cargar(lector.leer(argumentos, UbicacionesConstantes.RUTA_ENTRADA));

            vista.mostrarPala(
                    UbicacionesConstantes.UBICACION_PALA,
                    modelo.coordenadas(UbicacionesConstantes.UBICACION_PALA));
            vista.mostrarBarril(
                    UbicacionesConstantes.UBICACION_BARRIL,
                    modelo.coordenadas(UbicacionesConstantes.UBICACION_BARRIL));

            return true;
        } catch (IOException | RuntimeException e) {
            vista.mostrarError(e.getMessage());
            return false;
        }
    }
}
