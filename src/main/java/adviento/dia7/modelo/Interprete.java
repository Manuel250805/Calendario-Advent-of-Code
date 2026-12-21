package adviento.dia7.modelo;

import java.util.List;

import adviento.dia7.constantes.UbicacionesConstantes;

class Interprete {

    Mapa interpretar(List<String> lineas) {
        Mapa mapa = new Mapa();

        for (String linea : lineas) {
            String limpia = linea.trim();

            if (!limpia.isEmpty()) {
                interpretarLinea(limpia, mapa);
            }
        }

        return mapa;
    }

    private void interpretarLinea(String linea, Mapa mapa) {
        int posicion = linea.indexOf(UbicacionesConstantes.SEPARADOR_NOMBRE);

        if (posicion < 0) {
            throw lineaInvalida(linea);
        }

        String nombre = linea.substring(0, posicion).trim();
        String resto = linea.substring(
                posicion + UbicacionesConstantes.SEPARADOR_NOMBRE.length()).trim();

        if (resto.startsWith(UbicacionesConstantes.PREFIJO_FIJA)) {
            mapa.conocidas.put(nombre, coordenadasDe(
                    resto.substring(UbicacionesConstantes.PREFIJO_FIJA.length()), linea));

        } else if (resto.startsWith(UbicacionesConstantes.PREFIJO_MEDIO)) {
            String[] extremos = resto.substring(
                    UbicacionesConstantes.PREFIJO_MEDIO.length())
                    .split(UbicacionesConstantes.SEPARADOR_MEDIO);

            if (extremos.length != 2) {
                throw lineaInvalida(linea);
            }

            mapa.medios.add(new Medio(nombre, extremos[0].trim(), extremos[1].trim()));

        } else if (resto.contains(UbicacionesConstantes.SEPARADOR_RELATIVA)) {
            String[] partes = resto.split(UbicacionesConstantes.SEPARADOR_RELATIVA);

            if (partes.length != 2) {
                throw lineaInvalida(linea);
            }

            mapa.relativas.add(new Relativa(nombre, partes[1].trim(), coordenadasDe(partes[0], linea)));

        } else {
            throw lineaInvalida(linea);
        }
    }

    private long[] coordenadasDe(String texto, String linea) {
        String[] partes = texto.trim().split(UbicacionesConstantes.SEPARADOR_COORDENADAS);

        if (partes.length != 2) {
            throw lineaInvalida(linea);
        }

        try {
            return new long[]{
                Long.parseLong(partes[0].trim()),
                Long.parseLong(partes[1].trim())
            };
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    String.format(UbicacionesConstantes.ERROR_NUMERO_INVALIDO, linea), e);
        }
    }

    private IllegalArgumentException lineaInvalida(String linea) {
        return new IllegalArgumentException(
                String.format(UbicacionesConstantes.ERROR_LINEA_INVALIDA, linea));
    }
}
