package adviento.dia12.constantes;

public final class TallerConstantes {

    public static final String RUTA_ENTRADA = "dia12/input.txt";

    public static final char SALA_RAIZ = 'T';
    public static final int EXPANSIONES = 8;

    public static final String PREFIJO_SALA = "Room \"";
    public static final String SUFIJO_SALA = "\":";
    public static final String[] PREFIJOS_SALA = {PREFIJO_SALA, "Sala \""};

    public static final char PARED = '#';
    public static final char VACIO = '.';

    // Orden de lados: norte, este, sur, oeste
    public static final int NORTE = 0;
    public static final int ESTE = 1;
    public static final int SUR = 2;
    public static final int OESTE = 3;
    public static final int LADOS = 4;

    public static final int[] DESPLAZAMIENTO_FILA = {-1, 0, 1, 0};
    public static final int[] DESPLAZAMIENTO_COLUMNA = {0, 1, 0, -1};

    public static final int SIN_VISITAR = -1;
    public static final long SIN_CAMINO = -1;
    public static final long INFINITO = Long.MAX_VALUE;
    public static final int CLAVE_NOMBRE = 65536;

    public static final String PARTE_1 = "Parte 1 - Pasos mínimos tras %d expansiones: %d";

    public static final String ERROR_PROCESAR = "Error al procesar el input: %s";
    public static final String ERROR_VACIO = "El input no contiene ninguna sala";
    public static final String ERROR_LINEA_INVALIDA = "Línea no válida: %s";
    public static final String ERROR_SALA_INVALIDA = "La sala '%c' no tiene una plantilla y un plano del mismo tamaño";
    public static final String ERROR_SALA_NO_CUADRADA = "La sala '%c' no es una cuadrícula cuadrada";
    public static final String ERROR_TAMANO = "Todas las salas deben tener el mismo tamaño";
    public static final String ERROR_CARACTER = "La sala '%c' contiene un carácter no válido: %c";
    public static final String ERROR_SALA_DESCONOCIDA = "La sala '%c' no está definida";
    public static final String ERROR_SIN_RAIZ = "Falta la sala raíz '%c'";
    public static final String ERROR_ABERTURAS = "La sala '%c' debe tener una única abertura en cada pared";
    public static final String ERROR_DESALINEADAS = "Las aberturas de las salas no están alineadas entre sí";
    public static final String ERROR_SIN_CAMINO = "No hay camino entre la columna izquierda y la derecha";
    public static final String ERROR_SIN_CARGAR = "Hay que cargar el esquema antes de calcular";

    private TallerConstantes() {
    }
}