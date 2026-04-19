package practica1;

public class Laboratorio {

    private String id;
    private String nombre;
    private int capacidad;
    private int ocupados;

    public Laboratorio(String id, String nombre, int capacidad) {
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.ocupados = 0;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getOcupados() {
        return ocupados;
    }

    public int getDisponibles() {
        return capacidad - ocupados;
    }

    // retorna true si habia espacio y se reservo
    public boolean reservarEquipo() {
        if (ocupados < capacidad) {
            ocupados++;
            return true;
        }
        return false;
    }

    // libera un equipo cuando se cancela una reserva
    public void liberarEquipo() {
        if (ocupados > 0) {
            ocupados--;
        }
    }

    public String info() {
        return "ID: " + id + "  Nombre: " + nombre
             + "  Capacidad: " + capacidad + "  Disponibles: " + getDisponibles();
    }
}