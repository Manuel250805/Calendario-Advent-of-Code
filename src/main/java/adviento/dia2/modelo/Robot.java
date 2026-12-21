package adviento.dia2.modelo;

import adviento.dia2.constantes.RobotConstantes;

import java.util.List;

public class Robot {

    private final String colores = RobotConstantes.PATRON_COLORES;

    private String programa;

    public void cargar(List<String> lineas) {
        if (lineas.isEmpty()) {
            throw new IllegalArgumentException(RobotConstantes.ERROR_FICHERO_VACIO);
        }

        programa = lineas.get(0).trim();
    }

    public int distanciaRecorrida() {
        comprobarCargado();

        int posicion = 0;
        int distanciaTotal = 0;

        for (int i = 0; i < programa.length(); i++) {
            int color = indiceDe(programa.charAt(i));
            int distancia = distancia(posicion, color);

            posicion = avanzar(posicion, distancia);
            distanciaTotal += distancia;
        }

        return distanciaTotal;
    }

    public int distanciaReorganizada() {
        comprobarCargado();

        int[] pendientes = contarColores();
        int posicion = 0;
        int distanciaTotal = 0;

        for (int i = 0; i < programa.length(); i++) {
            int color = colorMasLejano(pendientes, posicion);
            int distancia = distancia(posicion, color);

            pendientes[color]--;
            posicion = avanzar(posicion, distancia);
            distanciaTotal += distancia;
        }

        return distanciaTotal;
    }

    private int[] contarColores() {
        int[] cantidades = new int[colores.length()];

        for (int i = 0; i < programa.length(); i++) {
            cantidades[indiceDe(programa.charAt(i))]++;
        }

        return cantidades;
    }

    private int colorMasLejano(int[] pendientes, int posicion) {
        int mejorColor = -1;
        int mejorDistancia = 0;

        for (int color = 0; color < pendientes.length; color++) {
            if (pendientes[color] == 0) {
                continue;
            }

            int distancia = distancia(posicion, color);

            if (distancia > mejorDistancia) {
                mejorDistancia = distancia;
                mejorColor = color;
            }
        }

        return mejorColor;
    }

    private int indiceDe(char color) {
        int indice = colores.indexOf(color);

        if (indice < 0) {
            throw new IllegalArgumentException(String.format(RobotConstantes.ERROR_COLOR_DESCONOCIDO, color));
        }

        return indice;
    }

    private int distancia(int posicion, int color) {
        int distancia = (color - posicion + colores.length()) % colores.length();

        if (distancia == 0) {
            return colores.length();
        }

        return distancia;
    }

    private int avanzar(int posicion, int pasos) {
        return (posicion + pasos) % colores.length();
    }

    private void comprobarCargado() {
        if (programa == null) {
            throw new IllegalStateException(RobotConstantes.ERROR_SIN_CARGAR);
        }
    }
}
