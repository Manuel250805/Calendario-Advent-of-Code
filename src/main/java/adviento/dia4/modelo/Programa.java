package adviento.dia4.modelo;

import adviento.dia4.constantes.ProgramaConstantes;

import java.util.List;

public class Programa {

    private final char comodin = ProgramaConstantes.CARACTER_COMODIN;

    private String codigo;

    public void cargar(List<String> lineas) {
        StringBuilder texto = new StringBuilder();

        for (String linea : lineas) {
            texto.append(linea.trim());
        }

        codigo = texto.toString();
    }

    public int longitudCodigo() {
        comprobarCargado();

        return codigo.length();
    }

    public int instruccionesMinimas() {
        comprobarCargado();

        for (int periodo = 1; periodo <= codigo.length(); periodo++) {
            if (esPeriodoValido(periodo)) {
                return periodo;
            }
        }

        return 0;
    }

    private boolean esPeriodoValido(int periodo) {
        char[] ciclo = new char[periodo];

        for (int i = 0; i < codigo.length(); i++) {
            char actual = codigo.charAt(i);

            if (actual == comodin) {
                continue;
            }

            int posicion = i % periodo;

            if (ciclo[posicion] == Character.MIN_VALUE) {
                ciclo[posicion] = actual;
            } else if (ciclo[posicion] != actual) {
                return false;
            }
        }

        return true;
    }

    private void comprobarCargado() {
        if (codigo == null) {
            throw new IllegalStateException(ProgramaConstantes.ERROR_SIN_CARGAR);
        }
    }
}
