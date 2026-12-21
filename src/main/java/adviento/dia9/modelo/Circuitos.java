package adviento.dia9.modelo;

import adviento.dia9.constantes.PlacaConstantes;

class Circuitos {

    private final Tablero tablero;
    private final Candidatas candidatas;

    Circuitos(Tablero tablero, Candidatas candidatas) {
        this.tablero = tablero;
        this.candidatas = candidatas;
    }

    boolean hayCicloPrematuro() {
        Particiones particiones = new Particiones(tablero.total());
        int total = tablero.contarCasillasValidas();

        for (int r = 0; r < tablero.filas(); r++) {
            for (int c = 0; c < tablero.columnas(); c++) {
                if (tablero.obstruida(r, c)) {
                    continue;
                }

                int id = tablero.identificador(r, c);

                for (int d = 1; d <= 2; d++) {
                    int nr = r + PlacaConstantes.DESPLAZAMIENTO_FILA[d];
                    int nc = c + PlacaConstantes.DESPLAZAMIENTO_COLUMNA[d];

                    if (!enlazadas(r, c, nr, nc, d)) {
                        continue;
                    }

                    int vecino = tablero.identificador(nr, nc);

                    if (!particiones.unir(id, vecino) && particiones.tamanoDe(id) < total) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    boolean hayUnSoloCircuito() {
        Particiones particiones = new Particiones(tablero.total());
        int primera = -1;

        for (int r = 0; r < tablero.filas(); r++) {
            for (int c = 0; c < tablero.columnas(); c++) {
                if (tablero.obstruida(r, c)) {
                    continue;
                }

                int id = tablero.identificador(r, c);

                if (primera == -1) {
                    primera = id;
                }

                for (int d = 1; d <= 2; d++) {
                    int nr = r + PlacaConstantes.DESPLAZAMIENTO_FILA[d];
                    int nc = c + PlacaConstantes.DESPLAZAMIENTO_COLUMNA[d];

                    if (enlazadas(r, c, nr, nc, d)) {
                        particiones.unir(id, tablero.identificador(nr, nc));
                    }
                }
            }
        }

        if (primera == -1) {
            return false;
        }

        return todasEnLaMismaParticion(particiones, primera);
    }

    private boolean todasEnLaMismaParticion(Particiones particiones, int primera) {
        int raiz = particiones.buscar(primera);

        for (int r = 0; r < tablero.filas(); r++) {
            for (int c = 0; c < tablero.columnas(); c++) {
                if (!tablero.obstruida(r, c)
                        && particiones.buscar(tablero.identificador(r, c)) != raiz) {
                    return false;
                }
            }
        }

        return true;
    }

    private boolean enlazadas(int r, int c, int nr, int nc, int direccion) {
        if (!tablero.dentro(nr, nc) || tablero.obstruida(nr, nc)) {
            return false;
        }

        return Formas.todasConectan(candidatas.mascara(r, c), direccion)
                && Formas.todasConectan(candidatas.mascara(nr, nc), Formas.opuesta(direccion));
    }
}
