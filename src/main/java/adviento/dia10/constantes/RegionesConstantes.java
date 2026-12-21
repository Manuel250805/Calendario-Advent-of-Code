package adviento.dia10.constantes;

public final class RegionesConstantes {

    public static final String RUTA_ENTRADA = "dia10/input.txt";

    public static final char CRISTAL = '#';
    public static final char CAMINO = '.';
    public static final char ROBOT = '@';
    public static final char REFUGIO = 'S';

    public static final int[] DESPLAZAMIENTO_FILA = {-1, 0, 1, 0};
    public static final int[] DESPLAZAMIENTO_COLUMNA = {0, 1, 0, -1};

    public static final long SIN_CAMINO = 1_000_000_000L;
    public static final long INFINITO = Long.MAX_VALUE / 4;

    public static final String PARTE_1 = "Parte 1 - Producto de las instrucciones mínimas: %s";

    public static final String ERROR_PROCESAR = "Error al procesar el input: %s";
    public static final String ERROR_VACIO = "El input está vacío";
    public static final String ERROR_CARACTER_INVALIDO = "Carácter no válido '%s' en la línea: %s";
    public static final String ERROR_SIN_CARGAR = "Hay que cargar las regiones antes de calcular";
    public static final String ERROR_FALTAN_REFUGIOS = "La región %d tiene más robots (%d) que refugios (%d)";
    public static final String ERROR_SIN_SOLUCION = "En la región %d algún robot no puede llegar a un refugio";
    public static final String PARTE_2 = "Parte 2 - Producto de las instrucciones mínimas (difusión): %s";

    public static final String ERROR_SIN_SOLUCION_DIFUSION = "En la región %d los robots no pueden acabar todos en refugios";
    public static final int MAX_ESTADOS_AUTOMATA = 5_000_000;
    public static final long MAX_ESTADOS_PAR = 4_000_000L;
    public static final String ERROR_REGION_GRANDE = "La región es demasiado grande para resolverla en modo difusión";

    private RegionesConstantes() {
    }
}
