package adviento.comun;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Lector {

    private static final String ERROR_SIN_INPUT = "No se encuentra el input (%s). Copia tu input.txt en la carpeta del día y ejecuta desde la raíz del proyecto.";

    public List<String> leer(String[] argumentos, String rutaPorDefecto) throws IOException {
        Path ruta = Path.of(argumentos.length > 0 ? argumentos[0] : rutaPorDefecto);

        if (!Files.exists(ruta)) {
            throw new FileNotFoundException(String.format(ERROR_SIN_INPUT, ruta));
        }

        return Files.readAllLines(ruta);
    }
}
