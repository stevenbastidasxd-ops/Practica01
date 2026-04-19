package practica1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LabScheduler sistema = new LabScheduler();
        sistema.agregarLaboratorio(new Laboratorio("LIHM", "LIHM", 3));
        sistema.agregarLaboratorio(new Laboratorio("LN1", "LN1", 2));
        sistema.agregarLaboratorio(new Laboratorio("LN2", "LN2", 2));

        String opcion = "";

        do {
            System.out.println("\n=== LabScheduler ===");
            System.out.println("ESTUDIANTES:");
            System.out.println("  [1] Registrar estudiante");
            System.out.println("  [2] Listar estudiantes");
            System.out.println("LABORATORIOS:");
            System.out.println("  [3] Registrar laboratorio");
            System.out.println("  [4] Listar laboratorios");
            System.out.println("RESERVAS:");
            System.out.println("  [5] Hacer reserva");
            System.out.println("  [6] Cancelar reserva");
            System.out.println("  [7] Listar reservas");
            System.out.println("  [8] Ver lista de espera");
            System.out.println("SISTEMA:");
            System.out.println("  [9] Ver estadisticas");
            System.out.println("  [0] Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextLine();

            switch (opcion) {

            case "1":
                System.out.print("ID estudiante: ");
                String idEst = sc.nextLine();
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();
                System.out.print("Carrera: ");
                String carrera = sc.nextLine();
                System.out.print("Nivel: ");
                int nivel = Integer.parseInt(sc.nextLine());
                sistema.agregarEstudiante(new Estudiante(idEst, nombre, carrera, nivel));
                break;

            case "2":
                System.out.println("\n-- Estudiantes --");
                sistema.listarEstudiantes();
                break;

            case "3":
                System.out.print("ID laboratorio: ");
                String idLab = sc.nextLine();
                System.out.print("Nombre: ");
                String nomLab = sc.nextLine();
                System.out.print("Capacidad de equipos: ");
                int cap = Integer.parseInt(sc.nextLine());
                sistema.agregarLaboratorio(new Laboratorio(idLab, nomLab, cap));
                break;

            case "4":
                System.out.println("\n-- Laboratorios --");
                sistema.listarLaboratorios();
                break;

            case "5":
                System.out.print("ID estudiante: ");
                String idE = sc.nextLine();
                System.out.print("ID laboratorio (LIHM / LN1 / LN2): ");
                String idL = sc.nextLine();
                System.out.print("Horario (ej: 08:00-10:00): ");
                String horario = sc.nextLine();
                sistema.hacerReserva(idE, idL, horario);
                break;
            case "6":
                System.out.print("ID estudiante: ");
                String idEC = sc.nextLine();
                System.out.print("ID laboratorio (LIHM / LN1 / LN2): ");
                String idLC = sc.nextLine();
                sistema.cancelarReserva(idEC, idLC);
                break;

            case "7":
                System.out.println("\n-- Reservas activas --");
                sistema.listarReservas();
                break;

            case "8":
                sistema.verListaEspera();
                break;

            case "9":
                sistema.verEstadisticas();
                break;

            case "0":
                System.out.println("Cerrando sistema...");
                break;

            default:
                System.out.println("Opcion no valida.");
            }

        } while (!opcion.equals("0"));

        sc.close();
    }
}