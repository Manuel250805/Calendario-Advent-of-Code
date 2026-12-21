package adviento.dia7.modelo;

class Relativa {

    final String nombre;
    final String origen;
    final long dx;
    final long dy;

    Relativa(String nombre, String origen, long[] desplazamiento) {
        this.nombre = nombre;
        this.origen = origen;
        this.dx = desplazamiento[0];
        this.dy = desplazamiento[1];
    }
}
