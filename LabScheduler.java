package practica1;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class LabScheduler {

    private ArrayList<Estudiante> estudiantes;
    private ArrayList<Laboratorio> laboratorios;
    private ArrayList<Reserva> reservas;
    private Queue<Estudiante> listaEspera;

    public LabScheduler() {
        estudiantes = new ArrayList<>();
        laboratorios = new ArrayList<>();
        reservas = new ArrayList<>();
        listaEspera = new LinkedList<>();
    }
    public boolean agregarEstudiante(Estudiante e) {
        for (Estudiante est : estudiantes) {
            if (est.getId().equals(e.getId())) {
                System.out.println("Ya existe un estudiante con ese ID.");
                return false;
            }
        }
        estudiantes.add(e);
        System.out.println("Estudiante registrado.");
        return true;
    }

    public void listarEstudiantes() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        for (Estudiante e : estudiantes) {
            System.out.println(e.info());
        }
    }

    public Estudiante buscarEstudiante(String id) {
        for (Estudiante e : estudiantes) {
            if (e.getId().equals(id)) {
                return e;
            }
        }
        return null;
    }
    public boolean agregarLaboratorio(Laboratorio lab) {
        for (Laboratorio l : laboratorios) {
            if (l.getId().equals(lab.getId())) {
                System.out.println("Ya existe un laboratorio con ese ID.");
                return false;
            }
        }
        laboratorios.add(lab);
        System.out.println("Laboratorio registrado.");
        return true;
    }

    public void listarLaboratorios() {
        if (laboratorios.isEmpty()) {
            System.out.println("No hay laboratorios registrados.");
            return;
        }
        for (Laboratorio l : laboratorios) {
            System.out.println(l.info());
        }
    }

    public Laboratorio buscarLaboratorio(String id) {
        for (Laboratorio l : laboratorios) {
            if (l.getId().equals(id)) {
                return l;
            }
        }
        return null;
    }

    public void hacerReserva(String idEstudiante, String idLaboratorio, String horario) {
        Estudiante est = buscarEstudiante(idEstudiante);
        if (est == null) {
            System.out.println("Estudiante no encontrado.");
            return;
        }

        Laboratorio lab = buscarLaboratorio(idLaboratorio);
        if (lab == null) {
            System.out.println("Laboratorio no encontrado.");
            return;
        }

        if (lab.reservarEquipo()) {
            Reserva r = new Reserva(est, lab, horario);
            reservas.add(r);
            System.out.println("Reserva confirmada: " + r.info());
        } else {
            listaEspera.add(est);
            System.out.println("Laboratorio lleno. Estudiante agregado a la lista de espera.");
        }
    }

    public void cancelarReserva(String idEstudiante, String idLaboratorio) {
        Reserva aEliminar = null;

        for (Reserva r : reservas) {
            if (r.getEstudiante().getId().equals(idEstudiante)
                    && r.getLaboratorio().getId().equals(idLaboratorio)) {
                aEliminar = r;
                break;
            }
        }

        if (aEliminar == null) {
            System.out.println("No se encontro esa reserva.");
            return;
        }

        reservas.remove(aEliminar);
        aEliminar.getLaboratorio().liberarEquipo();
        System.out.println("Reserva cancelada.");
        if (!listaEspera.isEmpty()) {
            Estudiante siguiente = listaEspera.poll();
            aEliminar.getLaboratorio().reservarEquipo();
            Reserva nueva = new Reserva(siguiente, aEliminar.getLaboratorio(), "por asignar");
            reservas.add(nueva);
            System.out.println("Se asigno el turno al siguiente en espera: " + siguiente.getNombre());
        }
    }

    public void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas activas.");
            return;
        }
        for (Reserva r : reservas) {
            System.out.println(r.info());
        }
    }
    public void verListaEspera() {
        if (listaEspera.isEmpty()) {
            System.out.println("La lista de espera esta vacia.");
            return;
        }
        System.out.println("-- Lista de espera --");
        for (Estudiante e : listaEspera) {
            System.out.println(e.getNombre());
        }
    }
    public void verEstadisticas() {
        System.out.println("\n-- Estadisticas del sistema --");
        System.out.println("Total estudiantes registrados: " + estudiantes.size());
        System.out.println("Total laboratorios: " + laboratorios.size());
        System.out.println("Total reservas activas: " + reservas.size());
        System.out.println("Estudiantes en lista de espera: " + listaEspera.size());

        System.out.println("\nOcupacion por laboratorio:");
        for (Laboratorio l : laboratorios) {
            System.out.println("  " + l.getNombre()
                + " -> Ocupados: " + l.getOcupados()
                + " / " + l.getCapacidad());
        }
    }
}