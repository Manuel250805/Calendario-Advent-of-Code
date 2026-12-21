package adviento.dia8.modelo;

import java.util.List;

import adviento.dia8.constantes.ContrasenaConstantes;

public class Contrasena {

    private String semilla;
    private long inicio;
    private int longitud;

    public void cargar(List<String> lineas) {
        semilla = null;
        inicio = 0;
        longitud = 0;

        for (String linea : lineas) {
            String limpia = linea.trim();

            if (limpia.isEmpty()) {
                continue;
            }

            interpretar(limpia);
        }

        if (semilla == null || inicio <= 0 || longitud <= 0) {
            throw new IllegalArgumentException(ContrasenaConstantes.ERROR_FALTAN_DATOS);
        }
    }

    public String generar() {
        return generar(0L);
    }

    public String generar(long desplazamiento) {
        comprobarCargado();

        StringBuilder resultado = new StringBuilder();
        long primera = inicio + desplazamiento - 1;

        for (int i = 0; i < longitud; i++) {
            resultado.append(letraEn(primera + i));
        }

        return resultado.toString();
    }

    private char letraEn(long posicion) {
        long actual = posicion;
        long n = semilla.length();

        while (actual >= n) {
            long paso = pasoDe(actual, n);
            long dentro = actual - (n + (paso - 1) * paso / 2);

            actual = 2 * paso - 2 - dentro;
        }

        return semilla.charAt((int) actual);
    }

    private long pasoDe(long posicion, long n) {
        long bajo = 1;
        long alto = ContrasenaConstantes.PASO_MAXIMO;

        while (bajo < alto) {
            long medio = (bajo + alto) / 2;

            if (n + medio * (medio + 1) / 2 > posicion) {
                alto = medio;
            } else {
                bajo = medio + 1;
            }
        }

        return bajo;
    }

    private void interpretar(String linea) {
        int posicion = linea.indexOf(ContrasenaConstantes.SEPARADOR_CLAVE);

        if (posicion < 0) {
            throw new IllegalArgumentException(String.format(ContrasenaConstantes.ERROR_LINEA_INVALIDA, linea));
        }

        String clave = linea.substring(0, posicion).trim();
        String valor = linea.substring(posicion + 1).trim();

        if (clave.equalsIgnoreCase(ContrasenaConstantes.PREFIJO_SEMILLA)) {
            semilla = valor;
        } else if (clave.equalsIgnoreCase(ContrasenaConstantes.PREFIJO_INICIO)) {
            inicio = numeroDe(valor, linea);
        } else if (clave.equalsIgnoreCase(ContrasenaConstantes.PREFIJO_LONGITUD)) {
            longitud = (int) numeroDe(valor, linea);
        } else {
            throw new IllegalArgumentException(String.format(ContrasenaConstantes.ERROR_LINEA_INVALIDA, linea));
        }
    }

    private long numeroDe(String texto, String linea) {
        try {
            return Long.parseLong(texto);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(String.format(ContrasenaConstantes.ERROR_NUMERO_INVALIDO, linea), e);
        }
    }

    private void comprobarCargado() {
        if (semilla == null) {
            throw new IllegalStateException(ContrasenaConstantes.ERROR_SIN_CARGAR);
        }
    }
}
