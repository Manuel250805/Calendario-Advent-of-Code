package adviento.dia1.modelo;

import adviento.dia1.constantes.CobertizoConstantes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Cobertizo {

    private Map<Integer, Integer> frecuencias = new HashMap<>();

    public void cargar(List<String> lineas) {
        frecuencias = new HashMap<>();

        for (String linea : lineas) {
            String limpia = linea.trim();

            if (!limpia.isEmpty()) {
                int numero = convertir(limpia);
                frecuencias.put(numero, frecuencias.getOrDefault(numero, 0) + 1);
            }
        }
    }

    public int veces(int numero) {
        return frecuencias.getOrDefault(numero, 0);
    }

    public long productoMasFrecuentes(int cantidad) {
        return multiplicar(masFrecuentes(cantidad));
    }

    public long productoMenosFrecuentes(int cantidad) {
        return multiplicar(menosFrecuentes(cantidad));
    }

    public List<Integer> masFrecuentes(int cantidad) {
        return seleccionar(cantidad, true);
    }

    public List<Integer> menosFrecuentes(int cantidad) {
        return seleccionar(cantidad, false);
    }

    private long multiplicar(List<Integer> numeros) {
        long producto = 1;

        for (int numero : numeros) {
            producto *= numero;
        }

        return producto;
    }

    private int convertir(String texto) {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(String.format(CobertizoConstantes.ERROR_NUMERO_INVALIDO, texto), e);
        }
    }

    private List<Integer> seleccionar(int cantidad, boolean masFrecuentes) {
        Map<Integer, Integer> pendientes = new HashMap<>(frecuencias);
        List<Integer> resultado = new ArrayList<>();

        while (resultado.size() < cantidad && !pendientes.isEmpty()) {
            int elegido = buscar(pendientes, masFrecuentes);
            resultado.add(elegido);
            pendientes.remove(elegido);
        }

        return resultado;
    }

    private int buscar(Map<Integer, Integer> pendientes, boolean masFrecuentes) {
        boolean primero = true;
        int mejorNumero = 0;
        int mejorFrecuencia = 0;

        for (Map.Entry<Integer, Integer> entrada : pendientes.entrySet()) {
            int numero = entrada.getKey();
            int frecuencia = entrada.getValue();

            if (primero || esMejor(numero, frecuencia, mejorNumero, mejorFrecuencia, masFrecuentes)) {
                mejorNumero = numero;
                mejorFrecuencia = frecuencia;
                primero = false;
            }
        }

        return mejorNumero;
    }

    private boolean esMejor(int numero, int frecuencia, int mejorNumero, int mejorFrecuencia, boolean masFrecuentes) {
        if (frecuencia == mejorFrecuencia) {
            return numero < mejorNumero;
        }

        if (masFrecuentes) {
            return frecuencia > mejorFrecuencia;
        }

        return frecuencia < mejorFrecuencia;
    }
}
