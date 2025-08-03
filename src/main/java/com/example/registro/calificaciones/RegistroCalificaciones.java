package com.example.registro.calificaciones;

import com.example.registro.dao.CalificacionDAO;
import com.example.registro.dao.EstudianteDAO;
import com.example.registro.model.Calificacion;
import com.example.registro.model.Estudiante;
import java.util.Scanner;

public class RegistroCalificaciones {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EstudianteDAO estudianteDAO = new EstudianteDAO();
        CalificacionDAO calificacionDAO = new CalificacionDAO();

        int opcion;

        do {
            System.out.println("\n===== MENU DE REGISTRO =====");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Registrar calificacion");
            System.out.println("3. Mostrar calificaciones (solo desde MongoDB)");
            System.out.println("4. Salir");
            System.out.print("Elija una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("ID del estudiante: ");
                    String id = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = scanner.nextLine();

                    Estudiante est = new Estudiante(id, nombre, apellido);
                    estudianteDAO.insertar(est);
                    break;

                case 2:
                    System.out.print("ID del estudiante: ");
                    String idEst = scanner.nextLine();
                    System.out.print("Materia: ");
                    String materia = scanner.nextLine();
                    System.out.print("Nota: ");
                    double nota = scanner.nextDouble();
                    scanner.nextLine(); // limpiar buffer

                    Calificacion cal = new Calificacion(idEst, materia, nota);
                    calificacionDAO.insertar(cal);
                    break;

                case 3:
                    System.out.println("🔎 Consulta desde MongoDB aún no implementada.");
                    break;

                case 4:
                    System.out.println("👋 Saliendo del sistema.");
                    break;

                default:
                    System.out.println("❌ Opción no válida.");
            }

        } while (opcion != 4);

        scanner.close();
    }
}

