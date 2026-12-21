package adviento.dia8.constantes;

public final class ContrasenaConstantes {

    public static final String RUTA_ENTRADA = "dia8/input.txt";

    public static final String PREFIJO_SEMILLA = "Seed";
    public static final String PREFIJO_INICIO = "Password start";
    public static final String PREFIJO_LONGITUD = "Password length";
    public static final String SEPARADOR_CLAVE = ":";

    public static final long DESPLAZAMIENTO_PARTE_2 = 100000000000000L;
    public static final long PASO_MAXIMO = 400000000L;

    public static final String PARTE_1 = "Parte 1 - Contraseña: %s";
    public static final String PARTE_2 = "Parte 2 - Contraseña: %s";

    public static final String ERROR_PROCESAR = "Error al procesar el input: %s";
    public static final String ERROR_LINEA_INVALIDA = "Línea no válida: %s";
    public static final String ERROR_NUMERO_INVALIDO = "Número no válido en la línea: %s";
    public static final String ERROR_FALTAN_DATOS = "Faltan datos en el input (semilla, inicio o longitud)";
    public static final String ERROR_SIN_CARGAR = "Hay que cargar las instrucciones antes de calcular";

    private ContrasenaConstantes() {
    }
}
