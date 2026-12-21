package adviento.dia11.modelo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Tramos {

    private static final class PorInicio implements Comparator<long[]> {
        @Override
        public int compare(long[] a, long[] b) {
            return Long.compare(a[0], b[0]);
        }
    }

    List<long[]> fusionar(List<long[]> tramos) {
        tramos.sort(new PorInicio());

        List<long[]> resultado = new ArrayList<>();

        for (long[] tramo : tramos) {
            long[] ultimo = resultado.isEmpty() ? null : resultado.get(resultado.size() - 1);

            if (ultimo != null && tramo[0] <= ultimo[1] + 1) {
                ultimo[1] = Math.max(ultimo[1], tramo[1]);
            } else {
                resultado.add(new long[]{tramo[0], tramo[1]});
            }
        }

        return resultado;
    }

    long contar(List<long[]> tramos) {
        long total = 0;

        for (long[] tramo : tramos) {
            total += tramo[1] - tramo[0] + 1;
        }

        return total;
    }
}
