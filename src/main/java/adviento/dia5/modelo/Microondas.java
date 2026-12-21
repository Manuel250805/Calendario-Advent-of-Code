package adviento.dia5.modelo;

import adviento.dia5.constantes.MicroondasConstantes;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Microondas {

    private List<String> botones;

    public void cargar(List<String> lineas) {
        botones = new ArrayList<>();

        for (String linea : lineas) {
            String limpia = linea.trim();

            if (limpia.isEmpty()) {
                continue;
            }

            for (String texto : limpia.split(MicroondasConstantes.SEPARADOR_BOTONES)) {
                botones.add(quitarCorchetes(texto));
            }
        }
    }

    public int maximoPulsaciones() {
        return MicroondasConstantes.MAXIMO_PULSACIONES;
    }

    public long sumaAlcanzables() {
        comprobarCargado();

        Set<Long> alcanzados = new HashSet<>();
        Set<Long> actuales = new HashSet<>();
        actuales.add(0L);
        alcanzados.add(0L);

        for (int pulsacion = 0; pulsacion < MicroondasConstantes.MAXIMO_PULSACIONES; pulsacion++) {
            actuales = pulsarTodos(actuales);
            alcanzados.addAll(actuales);
        }

        long suma = 0;

        for (long valor : alcanzados) {
            suma += valor;
        }

        return suma;
    }

    public long sumaAlcanzablesSinLimite() {
        comprobarCargado();

        Set<Long> alcanzados = new HashSet<>();
        Set<Long> nuevos = new HashSet<>();
        alcanzados.add(0L);
        nuevos.add(0L);

        while (!nuevos.isEmpty()) {
            Set<Long> siguientes = new HashSet<>();

            for (long valor : nuevos) {
                for (String boton : botones) {
                    long resultado = pulsar(boton, valor);

                    if (resultado > MicroondasConstantes.VALOR_MAXIMO_PANTALLA) {
                        resultado = valor;
                    }

                    if (alcanzados.add(resultado)) {
                        siguientes.add(resultado);
                    }
                }
            }

            nuevos = siguientes;
        }

        long suma = 0;

        for (long valor : alcanzados) {
            suma += valor;
        }

        return suma;
    }

    private Set<Long> pulsarTodos(Set<Long> valores) {
        Set<Long> resultado = new HashSet<>();

        for (long valor : valores) {
            for (String boton : botones) {
                resultado.add(pulsar(boton, valor));
            }
        }

        return resultado;
    }

    private long pulsar(String boton, long valor) {
        if (boton.equals(MicroondasConstantes.BOTON_OCTAL)) {
            return Long.parseLong(Long.toOctalString(valor));
        }

        if (boton.equals(MicroondasConstantes.BOTON_BORRAR)) {
            return borrar(valor);
        }

        if (boton.startsWith(MicroondasConstantes.PREFIJO_MULTIPLICAR)) {
            return Math.multiplyExact(valor, numero(boton.substring(MicroondasConstantes.PREFIJO_MULTIPLICAR.length()), boton));
        }

        if (boton.startsWith(MicroondasConstantes.PREFIJO_DIVIDIR)) {
            return valor / numero(boton.substring(MicroondasConstantes.PREFIJO_DIVIDIR.length()), boton);
        }

        if (boton.contains(MicroondasConstantes.SEPARADOR_REEMPLAZO)) {
            return reemplazar(boton, valor);
        }

        if (esNumero(boton)) {
            return anadir(boton, valor);
        }

        throw new IllegalArgumentException(String.format(MicroondasConstantes.ERROR_BOTON_DESCONOCIDO, boton));
    }

    private long anadir(String boton, long valor) {
        if (valor == 0) {
            return numero(boton, boton);
        }

        return numero(Long.toString(valor) + boton, boton);
    }

    private long reemplazar(String boton, long valor) {
        int posicion = boton.indexOf(MicroondasConstantes.SEPARADOR_REEMPLAZO);
        String origen = boton.substring(0, posicion);
        String destino = boton.substring(posicion + MicroondasConstantes.SEPARADOR_REEMPLAZO.length());

        if (!esNumero(origen) || !esNumero(destino)) {
            throw new IllegalArgumentException(String.format(MicroondasConstantes.ERROR_BOTON_DESCONOCIDO, boton));
        }

        return numero(Long.toString(valor).replace(origen, destino), boton);
    }

    private long borrar(long valor) {
        String texto = Long.toString(valor);

        if (texto.length() == 1) {
            return 0;
        }

        return Long.parseLong(texto.substring(0, texto.length() - 1));
    }

    private long numero(String texto, String boton) {
        try {
            return Long.parseLong(texto);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(String.format(MicroondasConstantes.ERROR_NUMERO_INVALIDO, boton), e);
        }
    }

    private boolean esNumero(String texto) {
        if (texto.isEmpty()) {
            return false;
        }

        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    private String quitarCorchetes(String texto) {
        if (texto.startsWith(MicroondasConstantes.INICIO_BOTON) && texto.endsWith(MicroondasConstantes.FIN_BOTON)) {
            return texto.substring(MicroondasConstantes.INICIO_BOTON.length(), texto.length() - MicroondasConstantes.FIN_BOTON.length());
        }

        return texto;
    }

    private void comprobarCargado() {
        if (botones == null) {
            throw new IllegalStateException(MicroondasConstantes.ERROR_SIN_CARGAR);
        }
    }
}
