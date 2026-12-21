package adviento.comun;

import java.io.IOException;
import java.util.logging.ConsoleHandler;
import java.util.logging.Logger;

public class Registro {

    private static final String CLAVE_FORMATO = "java.util.logging.SimpleFormatter.format";
    private static final String FORMATO = "%5$s%n";

    private final Logger logger;

    public Registro() throws IOException {
        System.setProperty(CLAVE_FORMATO, FORMATO);

        ConsoleHandler consola = new ConsoleHandler();
        consola.setEncoding(System.err.charset().name());

        logger = Logger.getLogger(Registro.class.getName());
        logger.setUseParentHandlers(false);
        logger.addHandler(consola);
    }

    public void info(String mensaje) {
        logger.info(mensaje);
    }

    public void error(String mensaje) {
        logger.severe(mensaje);
    }
}
