package adviento.dia10.modelo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

import adviento.dia10.constantes.RegionesConstantes;

class Busqueda {

    private static final class Pendiente implements Comparable<Pendiente> {
        private final long prioridad;
        private final long pasos;
        private final long clave;

        Pendiente(long prioridad, long pasos, long clave) {
            this.prioridad = prioridad;
            this.pasos = pasos;
            this.clave = clave;
        }

        @Override
        public int compareTo(Pendiente otro) {
            if (prioridad != otro.prioridad) {
                return Long.compare(prioridad, otro.prioridad);
            }

            return Long.compare(otro.pasos, pasos);
        }
    }

    private final List<Automata> automatas;
    private final int[][][] pares;
    private final long[] multiplicador;

    Busqueda(List<Automata> automatas) {
        this.automatas = automatas;

        int k = automatas.size();

        this.multiplicador = calcularMultiplicadores(k);
        this.pares = calcularPares(k);
    }

    long minimoInstrucciones() {
        int k = automatas.size();
        int[] estado = new int[k];

        if (cota(estado) < 0) {
            return -1;
        }

        PriorityQueue<Pendiente> cola = new PriorityQueue<>();
        Map<Long, Integer> mejor = new HashMap<>();

        mejor.put(0L, 0);
        cola.add(new Pendiente(cota(estado), 0, 0));

        while (!cola.isEmpty()) {
            Pendiente actual = cola.poll();
            int pasos = (int) actual.pasos;

            if (mejor.get(actual.clave) < pasos) {
                continue;
            }

            decodificar(actual.clave, estado);

            if (todosEnMeta(estado)) {
                return pasos;
            }

            expandir(estado, pasos, cola, mejor);
        }

        return -1;
    }

    private void expandir(int[] estado, int pasos, PriorityQueue<Pendiente> cola, Map<Long, Integer> mejor) {
        int k = estado.length;

        for (int d = 0; d < RegionesConstantes.DESPLAZAMIENTO_FILA.length; d++) {
            int[] nuevo = new int[k];
            long claveNueva = 0;

            for (int i = 0; i < k; i++) {
                nuevo[i] = automatas.get(i).siguiente(estado[i], d);
                claveNueva += nuevo[i] * multiplicador[i];
            }

            int cota = cota(nuevo);
            Integer previo = mejor.get(claveNueva);

            if (cota >= 0 && (previo == null || previo > pasos + 1)) {
                mejor.put(claveNueva, pasos + 1);
                cola.add(new Pendiente(pasos + 1 + cota, pasos + 1, claveNueva));
            }
        }
    }

    private long[] calcularMultiplicadores(int k) {
        long[] resultado = new long[k];
        long acumulado = 1;

        try {
            for (int i = 0; i < k; i++) {
                resultado[i] = acumulado;
                acumulado = Math.multiplyExact(acumulado, (long) automatas.get(i).tamano());
            }
        } catch (ArithmeticException e) {
            throw new IllegalStateException(RegionesConstantes.ERROR_REGION_GRANDE, e);
        }

        return resultado;
    }

    private int[][][] calcularPares(int k) {
        int[][][] tablas = new int[k][k][];
        TablaPares tablaPares = new TablaPares();

        for (int i = 0; i < k; i++) {
            for (int j = i + 1; j < k; j++) {
                long tamano = (long) automatas.get(i).tamano() * automatas.get(j).tamano();

                if (tamano <= RegionesConstantes.MAX_ESTADOS_PAR) {
                    tablas[i][j] = tablaPares.distancias(automatas.get(i), automatas.get(j));
                }
            }
        }

        return tablas;
    }

    private void decodificar(long clave, int[] estado) {
        for (int i = 0; i < estado.length; i++) {
            estado[i] = (int) ((clave / multiplicador[i]) % automatas.get(i).tamano());
        }
    }

    private boolean todosEnMeta(int[] estado) {
        for (int i = 0; i < estado.length; i++) {
            if (!automatas.get(i).esMeta(estado[i])) {
                return false;
            }
        }

        return true;
    }

    private int cota(int[] estado) {
        int maximo = 0;

        for (int i = 0; i < estado.length; i++) {
            int distancia = automatas.get(i).distancia(estado[i]);

            if (distancia < 0) {
                return -1;
            }

            maximo = Math.max(maximo, distancia);

            for (int j = i + 1; j < estado.length; j++) {
                if (pares[i][j] != null) {
                    int conjunta = pares[i][j][estado[i] * automatas.get(j).tamano() + estado[j]];

                    if (conjunta < 0) {
                        return -1;
                    }

                    maximo = Math.max(maximo, conjunta);
                }
            }
        }

        return maximo;
    }
}
