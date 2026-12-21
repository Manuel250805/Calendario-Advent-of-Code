package adviento.dia5.constantes;

public final class MicroondasConstantes {

    public static final String RUTA_ENTRADA = "dia5/input.txt";
    public static final int MAXIMO_PULSACIONES = 3;
    public static final long VALOR_MAXIMO_PANTALLA = 9999;

    public static final String SEPARADOR_BOTONES = "\\s+";
    public static final String INICIO_BOTON = "[";
    public static final String FIN_BOTON = "]";
    public static final String PREFIJO_MULTIPLICAR = "*";
    public static final String PREFIJO_DIVIDIR = "/";
    public static final String SEPARADOR_REEMPLAZO = "->";
    public static final String BOTON_OCTAL = "oct";
    public static final String BOTON_BORRAR = "bksp";

    public static final String PARTE_1 = "Parte 1 - Suma de los números alcanzables con %d pulsaciones: %d";

    public static final String PARTE_2 = "Parte 2 - Suma de los números alcanzables con cualquier número de pulsaciones: %d";

    public static final String ERROR_PROCESAR = "Error al procesar el input: %s";
    public static final String ERROR_BOTON_DESCONOCIDO = "Botón desconocido: [%s]";
    public static final String ERROR_NUMERO_INVALIDO = "Número no válido en el botón [%s]";
    public static final String ERROR_SIN_CARGAR = "Hay que cargar los botones antes de calcular";

    private MicroondasConstantes() {
    }
}
