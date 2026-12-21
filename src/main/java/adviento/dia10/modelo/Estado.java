package adviento.dia10.modelo;

import java.util.Arrays;

class Estado {

    private final int[] posiciones;
    private final int hash;

    Estado(int[] posiciones) {
        this.posiciones = posiciones;
        this.hash = Arrays.hashCode(posiciones);
    }

    @Override
    public int hashCode() {
        return hash;
    }

    @Override
    public boolean equals(Object otro) {
        return otro instanceof Estado && Arrays.equals(posiciones, ((Estado) otro).posiciones);
    }
}
