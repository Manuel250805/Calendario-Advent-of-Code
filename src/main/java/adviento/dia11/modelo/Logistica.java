package adviento.dia11.modelo;

import java.util.ArrayList;
import java.util.List;

import adviento.dia11.constantes.LogisticaConstantes;

public class Logistica {

    private final Interprete interprete = new Interprete();
    private final Tramos tramos = new Tramos();
    private List<Instruccion> programa;

    public void cargar(List<String> lineas) {
        programa = interprete.interpretar(lineas);
    }

    public long ubicacion(long articulo) {
        comprobarCargado();

        long acumulador = articulo;

        for (Instruccion instruccion : programa) {
            if (instruccion.seEjecuta(acumulador)) {
                acumulador = instruccion.aplicar(acumulador);
            }
        }

        return acumulador;
    }

    public long contarUbicaciones(long articulo) {
        comprobarCargado();

        List<long[]> conjunto = new ArrayList<>();

        conjunto.add(new long[]{articulo, articulo});

        for (int i = programa.size() - 1; i >= 0; i--) {
            List<long[]> anterior = new ArrayList<>();

            for (long[] tramo : conjunto) {
                programa.get(i).preimagen(tramo[0], tramo[1], anterior);
            }

            conjunto = tramos.fusionar(anterior);
        }

        return tramos.contar(conjunto);
    }

    private void comprobarCargado() {
        if (programa == null) {
            throw new IllegalStateException(LogisticaConstantes.ERROR_SIN_CARGAR);
        }
    }
}
