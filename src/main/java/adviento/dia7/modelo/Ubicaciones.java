package adviento.dia7.modelo;

import java.util.List;
import java.util.Set;

import adviento.dia7.constantes.UbicacionesConstantes;

public class Ubicaciones {

    private final Interprete interprete = new Interprete();
    private Mapa mapa;

    public void cargar(List<String> lineas) {
        mapa = interprete.interpretar(lineas);
    }

    public long[] coordenadas(String nombre) {
        comprobarCargado();

        Set<String> ubicaciones = mapa.conectadasCon(nombre);
        Sistema sistema = new Sistema(mapa);

        long x = sistema.resolver(ubicaciones, true, nombre);
        long y = sistema.resolver(ubicaciones, false, nombre);

        return new long[]{x, y};
    }

    private void comprobarCargado() {
        if (mapa == null) {
            throw new IllegalStateException(UbicacionesConstantes.ERROR_SIN_CARGAR);
        }
    }
}
