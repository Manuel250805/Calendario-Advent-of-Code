package adviento.dia11.constantes;

public final class LogisticaConstantes {

    public static final String RUTA_ENTRADA = "dia11/input.txt";
    public static final long ARTICULO = 2026;

    public static final String PREFIJO = "acc = ";
    public static final String SEPARADOR_CONDICION = " if ";
    public static final String SUMA = "acc + ";
    public static final String RESTA = " - acc";
    public static final String MENOR = "acc < ";
    public static final String MAYOR = "acc > ";

    public static final String PARTE_1 = "Parte 1 - Ubicación del artículo %d: %d";

    public static final String ERROR_PROCESAR = "Error al procesar el input: %s";
    public static final String ERROR_LINEA_INVALIDA = "Línea no válida: %s";
    public static final String ERROR_NUMERO_INVALIDO = "Número no válido en la línea: %s";
    public static final String ERROR_SIN_CARGAR = "Hay que cargar el programa antes de ejecutarlo";
    public static final long INFINITO = Long.MAX_VALUE / 4;

    public static final String PARTE_2 = "Parte 2 - Ubicaciones que producen el artículo %d: %d";
    private LogisticaConstantes() {
    }
}