package adviento.dia7.modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Mapa {

    final Map<String, long[]> conocidas = new HashMap<>();
    final List<Relativa> relativas = new ArrayList<>();
    final List<Medio> medios = new ArrayList<>();

    Set<String> conectadasCon(String nombre) {
        Set<String> conectadas = new LinkedHashSet<>();
        conectadas.add(nombre);

        boolean avance = true;

        while (avance) {
            avance = false;

            for (Relativa r : relativas) {
                if (conectadas.contains(r.nombre) || conectadas.contains(r.origen)) {
                    avance |= conectadas.add(r.nombre);
                    avance |= conectadas.add(r.origen);
                }
            }

            for (Medio m : medios) {
                if (conectadas.contains(m.nombre)
                        || conectadas.contains(m.a)
                        || conectadas.contains(m.b)) {

                    avance |= conectadas.add(m.nombre);
                    avance |= conectadas.add(m.a);
                    avance |= conectadas.add(m.b);
                }
            }
        }

        return conectadas;
    }
}
