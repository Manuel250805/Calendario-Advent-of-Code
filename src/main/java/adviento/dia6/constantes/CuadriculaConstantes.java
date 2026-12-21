package adviento.dia6.constantes;

public final class CuadriculaConstantes {

    public static final String RUTA_ENTRADA = "dia6/input.txt";

    public static final String SEPARADOR_LUZ = "-";
    public static final String SEPARADOR_CONEXIONES = ",";
    public static final int CONEXIONES_ESQUINA = 2;
    public static final int DISTANCIA_SIN_VISITAR = -1;

    public static final String[] LUCES_REFERENCIA = {"1", "2", "3"};
    public static final int[][] COORDENADAS_REFERENCIA = {{47, 30}, {29, 59}, {56, 35}};
    public static final String LUZ_BUSCADA = "2026";

    public static final String PARTE_1 = "Parte 1 - Luz del centro de la cuadrícula: %s";

    public static final String PARTE_2 = "Parte 2 - Coordenadas de la luz %s: %d,%d";

    public static final String ERROR_PROCESAR = "Error al procesar el input: %s";
    public static final String ERROR_LINEA_INVALIDA = "Línea no válida: %s";
    public static final String ERROR_NO_CUADRADA = "El número de luces (%d) no forma una cuadrícula cuadrada";
    public static final String ERROR_SIN_CENTRO = "La cuadrícula (%d x %d) no tiene una luz central";
    public static final String ERROR_SIN_ESQUINAS = "No se han encontrado las esquinas de la cuadrícula";
    public static final String ERROR_SIN_ORIENTACION = "Ninguna orientación coloca las luces de referencia en sus coordenadas";
    public static final String ERROR_LUZ_DESCONOCIDA = "La luz %s no existe en el manual";
    public static final String ERROR_SIN_CARGAR = "Hay que cargar el manual antes de calcular";

    private CuadriculaConstantes() {
    }
}
