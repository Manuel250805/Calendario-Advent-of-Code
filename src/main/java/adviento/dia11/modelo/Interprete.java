package adviento.dia11.modelo;

import java.util.ArrayList;
import java.util.List;

import adviento.dia11.constantes.LogisticaConstantes;

class Interprete {

    List<Instruccion> interpretar(List<String> lineas) {
        List<Instruccion> programa = new ArrayList<>();

        for (String linea : lineas) {
            String limpia = linea.trim();

            if (!limpia.isEmpty()) {
                programa.add(instruccion(limpia));
            }
        }

        return programa;
    }

    private Instruccion instruccion(String linea) {
        if (!linea.startsWith(LogisticaConstantes.PREFIJO)) {
            throw lineaInvalida(linea);
        }

        String resto = linea.substring(LogisticaConstantes.PREFIJO.length());
        String operacion = resto;
        Condicion condicion = Condicion.NINGUNA;
        long limite = 0;

        int posicion = resto.indexOf(LogisticaConstantes.SEPARADOR_CONDICION);

        if (posicion >= 0) {
            operacion = resto.substring(0, posicion);

            String texto = resto.substring(posicion + LogisticaConstantes.SEPARADOR_CONDICION.length());

            if (texto.startsWith(LogisticaConstantes.MENOR)) {
                condicion = Condicion.MENOR;
                limite = numeroDe(texto.substring(LogisticaConstantes.MENOR.length()), linea);
            } else if (texto.startsWith(LogisticaConstantes.MAYOR)) {
                condicion = Condicion.MAYOR;
                limite = numeroDe(texto.substring(LogisticaConstantes.MAYOR.length()), linea);
            } else {
                throw lineaInvalida(linea);
            }
        }

        if (operacion.startsWith(LogisticaConstantes.SUMA)) {
            long valor = numeroDe(operacion.substring(LogisticaConstantes.SUMA.length()), linea);

            return new Instruccion(false, valor, condicion, limite);
        }

        if (operacion.endsWith(LogisticaConstantes.RESTA)) {
            String texto = operacion.substring(0, operacion.length() - LogisticaConstantes.RESTA.length());

            return new Instruccion(true, numeroDe(texto, linea), condicion, limite);
        }

        throw lineaInvalida(linea);
    }

    private IllegalArgumentException lineaInvalida(String linea) {
        return new IllegalArgumentException(String.format(LogisticaConstantes.ERROR_LINEA_INVALIDA, linea));
    }

    private long numeroDe(String texto, String linea) {
        try {
            return Long.parseLong(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(String.format(LogisticaConstantes.ERROR_NUMERO_INVALIDO, linea), e);
        }
    }
}
