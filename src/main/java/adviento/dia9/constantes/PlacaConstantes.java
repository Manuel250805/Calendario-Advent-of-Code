package adviento.dia9.constantes;

public final class PlacaConstantes {

    public static final String RUTA_ENTRADA = "dia9/input.txt";

    public static final char OBSTRUCCION = '#';
    public static final char DANADA = '.';

    public static final String FORMAS = "|-F7LJ";

    public static final int NORTE = 1;
    public static final int ESTE = 2;
    public static final int SUR = 4;
    public static final int OESTE = 8;

    // Orden: norte, este, sur, oeste.
    public static final int[] BITS = {
        NORTE, ESTE, SUR, OESTE
    };

    public static final int[] DESPLAZAMIENTO_FILA = {
        -1, 0, 1, 0
    };

    public static final int[] DESPLAZAMIENTO_COLUMNA = {
        0, 1, 0, -1
    };

    // Orden de FORMAS: | - F 7 L J.
    public static final int[] CONEXIONES = {
        NORTE | SUR,
        ESTE | OESTE,
        SUR | ESTE,
        SUR | OESTE,
        NORTE | ESTE,
        NORTE | OESTE
    };

    public static final int[] TIEMPOS = {
        2, 3, 5, 7, 11, 13
    };

    public static final int FACTOR_COLUMNA = 1000;

    public static final int TODAS_LAS_FORMAS
            = (1 << FORMAS.length()) - 1;

    public static final String PARTE_2
            = "Parte 2 - Tiempo de impresión: %d microsegundos";

    public static final String ERROR_PROCESAR
            = "Error al procesar el input: %s";

    public static final String ERROR_VACIO
            = "El input está vacío";

    public static final String ERROR_LINEA_INVALIDA
            = "Línea no válida: %s";

    public static final String ERROR_SIN_CARGAR
            = "Hay que cargar la placa antes de calcular";

    public static final String ERROR_SIN_SOLUCION
            = "No se ha encontrado un circuito válido";

    private PlacaConstantes() {
    }
}
