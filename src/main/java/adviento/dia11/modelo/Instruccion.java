package adviento.dia11.modelo;

import java.util.List;

import adviento.dia11.constantes.LogisticaConstantes;

class Instruccion {

    private final boolean restaDesdeValor;
    private final long valor;
    private final Condicion condicion;
    private final long limite;
    private final long siMinimo;
    private final long siMaximo;
    private final long noMinimo;
    private final long noMaximo;

    Instruccion(boolean restaDesdeValor, long valor, Condicion condicion, long limite) {
        this.restaDesdeValor = restaDesdeValor;
        this.valor = valor;
        this.condicion = condicion;
        this.limite = limite;

        long infinito = LogisticaConstantes.INFINITO;

        switch (condicion) {
            case MENOR:
                siMinimo = -infinito;
                siMaximo = limite - 1;
                noMinimo = limite;
                noMaximo = infinito;
                break;
            case MAYOR:
                siMinimo = limite + 1;
                siMaximo = infinito;
                noMinimo = -infinito;
                noMaximo = limite;
                break;
            default:
                siMinimo = -infinito;
                siMaximo = infinito;
                noMinimo = 1;
                noMaximo = 0;
                break;
        }
    }

    boolean seEjecuta(long acumulador) {
        switch (condicion) {
            case MENOR:
                return acumulador < limite;
            case MAYOR:
                return acumulador > limite;
            default:
                return true;
        }
    }

    long aplicar(long acumulador) {
        return restaDesdeValor ? valor - acumulador : acumulador + valor;
    }

    void preimagen(long bajo, long alto, List<long[]> salida) {
        long desde = restaDesdeValor ? valor - alto : bajo - valor;
        long hasta = restaDesdeValor ? valor - bajo : alto - valor;

        anadir(salida, Math.max(desde, siMinimo), Math.min(hasta, siMaximo));
        anadir(salida, Math.max(bajo, noMinimo), Math.min(alto, noMaximo));
    }

    private void anadir(List<long[]> salida, long desde, long hasta) {
        if (desde <= hasta) {
            salida.add(new long[]{desde, hasta});
        }
    }
}
