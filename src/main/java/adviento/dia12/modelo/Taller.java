package adviento.dia12.modelo;

import adviento.dia12.constantes.TallerConstantes;

import java.util.ArrayList;
import java.util.List;

public class Taller {

    private Buscador buscador;
    private ConstructorBloques constructor;

    public void cargar(List<String> lineas) {
        buscador = new Buscador();
        constructor = new ConstructorBloques(new Esquema(lineas), buscador);
    }

    public long pasosMinimos(int expansiones) {
        comprobarCargado();

        Union union = new Union(constructor.hijos(TallerConstantes.SALA_RAIZ, expansiones));
        int ultimaColumna = union.hijosPorLado() - 1;
        List<Integer> fuentes = new ArrayList<>();

        for (int nodo = 0; nodo < union.nodos(); nodo++) {
            if (union.ladoDe(nodo) == TallerConstantes.OESTE && union.columnaDe(nodo) == 0) {
                fuentes.add(nodo);
            }
        }

        long[] distancia = buscador.distancias(union, fuentes);
        long mejor = TallerConstantes.INFINITO;

        for (int nodo = 0; nodo < union.nodos(); nodo++) {
            boolean llegada = union.ladoDe(nodo) == TallerConstantes.ESTE && union.columnaDe(nodo) == ultimaColumna;

            if (llegada && distancia[nodo] < mejor) {
                mejor = distancia[nodo];
            }
        }

        if (mejor == TallerConstantes.INFINITO) {
            throw new IllegalStateException(TallerConstantes.ERROR_SIN_CAMINO);
        }

        return mejor;
    }

    private void comprobarCargado() {
        if (constructor == null) {
            throw new IllegalStateException(TallerConstantes.ERROR_SIN_CARGAR);
        }
    }
}
