package adviento.dia9.modelo;

import java.util.Arrays;

class Particiones {

    private final int[] padre;
    private final int[] tamanos;

    Particiones(int total) {
        padre = new int[total];
        tamanos = new int[total];

        for (int i = 0; i < total; i++) {
            padre[i] = i;
        }

        Arrays.fill(tamanos, 1);
    }

    int buscar(int elemento) {
        if (padre[elemento] != elemento) {
            padre[elemento] = buscar(padre[elemento]);
        }

        return padre[elemento];
    }

    boolean unir(int a, int b) {
        int raizA = buscar(a);
        int raizB = buscar(b);

        if (raizA == raizB) {
            return false;
        }

        if (tamanos[raizA] < tamanos[raizB]) {
            int temporal = raizA;
            raizA = raizB;
            raizB = temporal;
        }

        padre[raizB] = raizA;
        tamanos[raizA] += tamanos[raizB];

        return true;
    }

    int tamanoDe(int elemento) {
        return tamanos[buscar(elemento)];
    }
}
