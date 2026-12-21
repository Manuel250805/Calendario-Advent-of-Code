package adviento.dia9.modelo;

import java.util.ArrayDeque;
import java.util.Deque;

import adviento.dia9.constantes.PlacaConstantes;

class Deductor {

    private final Tablero tablero;
    private final Candidatas candidatas;

    Deductor(Tablero tablero, Candidatas candidatas) {
        this.tablero = tablero;
        this.candidatas = candidatas;
    }

    void deducir() {
        Deque<Integer> cola = new ArrayDeque<>();
        boolean[] enCola = new boolean[tablero.total()];

        for (int r = 0; r < tablero.filas(); r++) {
            for (int c = 0; c < tablero.columnas(); c++) {
                if (tablero.danada(r, c)) {
                    int id = tablero.identificador(r, c);

                    cola.add(id);
                    enCola[id] = true;
                }
            }
        }

        while (!cola.isEmpty()) {
            int id = cola.poll();

            enCola[id] = false;

            int r = id / tablero.columnas();
            int c = id % tablero.columnas();
            int nueva = filtrar(r, c);

            if (nueva == candidatas.mascara(r, c)) {
                continue;
            }

            candidatas.fijar(r, c, nueva);
            encolarVecinas(r, c, cola, enCola);
        }
    }

    private void encolarVecinas(int r, int c, Deque<Integer> cola, boolean[] enCola) {
        for (int d = 0; d < PlacaConstantes.BITS.length; d++) {
            int nr = r + PlacaConstantes.DESPLAZAMIENTO_FILA[d];
            int nc = c + PlacaConstantes.DESPLAZAMIENTO_COLUMNA[d];

            if (tablero.dentro(nr, nc) && tablero.danada(nr, nc)) {
                int vecino = tablero.identificador(nr, nc);

                if (!enCola[vecino]) {
                    cola.add(vecino);
                    enCola[vecino] = true;
                }
            }
        }
    }

    private int filtrar(int r, int c) {
        int nueva = 0;

        for (int forma = 0; forma < PlacaConstantes.FORMAS.length(); forma++) {
            boolean posible = Formas.contiene(candidatas.mascara(r, c), forma);

            if (posible && compatible(r, c, PlacaConstantes.CONEXIONES[forma])) {
                nueva |= 1 << forma;
            }
        }

        return nueva;
    }

    private boolean compatible(int r, int c, int conexion) {
        for (int d = 0; d < PlacaConstantes.BITS.length; d++) {
            int nr = r + PlacaConstantes.DESPLAZAMIENTO_FILA[d];
            int nc = c + PlacaConstantes.DESPLAZAMIENTO_COLUMNA[d];
            int opuesta = Formas.opuesta(d);
            boolean conecta = (conexion & PlacaConstantes.BITS[d]) != 0;

            boolean valido = conecta
                    ? puedeConectar(nr, nc, opuesta)
                    : puedeNoConectar(nr, nc, opuesta);

            if (!valido) {
                return false;
            }
        }

        return true;
    }

    private boolean puedeConectar(int r, int c, int direccion) {
        if (!tablero.dentro(r, c) || tablero.obstruida(r, c)) {
            return false;
        }

        return Formas.algunaConecta(candidatas.mascara(r, c), direccion);
    }

    private boolean puedeNoConectar(int r, int c, int direccion) {
        if (!tablero.dentro(r, c) || tablero.obstruida(r, c)) {
            return true;
        }

        return Formas.algunaNoConecta(candidatas.mascara(r, c), direccion);
    }
}
