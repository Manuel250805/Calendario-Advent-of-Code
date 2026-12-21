package adviento.dia9.modelo;

import adviento.dia9.constantes.PlacaConstantes;

class Resolutor {

    private final Tablero tablero;
    private final Candidatas candidatas;
    private final Deductor deductor;
    private final Circuitos circuitos;

    Resolutor(Tablero tablero, Candidatas candidatas) {
        this.tablero = tablero;
        this.candidatas = candidatas;
        this.deductor = new Deductor(tablero, candidatas);
        this.circuitos = new Circuitos(tablero, candidatas);
    }

    boolean resolver() {
        deductor.deducir();

        if (candidatas.hayContradiccion() || circuitos.hayCicloPrematuro()) {
            return false;
        }

        int id = candidatas.elegirCasilla();

        if (id == -1) {
            return circuitos.hayUnSoloCircuito();
        }

        return probarFormas(id / tablero.columnas(), id % tablero.columnas());
    }

    private boolean probarFormas(int r, int c) {
        int opciones = candidatas.mascara(r, c);
        int[][] estado = candidatas.copiar();

        for (int forma = 0; forma < PlacaConstantes.FORMAS.length(); forma++) {
            if (!Formas.contiene(opciones, forma)) {
                continue;
            }

            candidatas.fijar(r, c, 1 << forma);

            if (resolver()) {
                return true;
            }

            candidatas.restaurar(estado);
        }

        return false;
    }
}
