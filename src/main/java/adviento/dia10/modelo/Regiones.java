package adviento.dia10.modelo;

import java.math.BigInteger;
import java.util.List;

import adviento.dia10.constantes.RegionesConstantes;

public class Regiones {

    private List<char[][]> regiones;

    public void cargar(List<String> lineas) {
        regiones = new Lectura().leer(lineas);
    }

    public BigInteger producto() {
        comprobarCargado();

        Refugios refugios = new Refugios();
        BigInteger resultado = BigInteger.ONE;

        for (int i = 0; i < regiones.size(); i++) {
            long minimo = refugios.minimoInstrucciones(regiones.get(i), i + 1);

            resultado = resultado.multiply(BigInteger.valueOf(minimo));
        }

        return resultado;
    }

    public BigInteger productoDifusion() {
        comprobarCargado();

        BigInteger resultado = BigInteger.ONE;

        for (int i = 0; i < regiones.size(); i++) {
            long minimo = new Difusion(regiones.get(i)).minimoInstrucciones();

            if (minimo < 0) {
                throw new IllegalStateException(
                        String.format(RegionesConstantes.ERROR_SIN_SOLUCION_DIFUSION, i + 1));
            }

            resultado = resultado.multiply(BigInteger.valueOf(minimo));
        }

        return resultado;
    }

    private void comprobarCargado() {
        if (regiones == null) {
            throw new IllegalStateException(RegionesConstantes.ERROR_SIN_CARGAR);
        }
    }
}
