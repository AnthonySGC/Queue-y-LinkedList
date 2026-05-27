package main;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Deque<String> tareas = new LinkedList<>();

        int opcion;

        do {
            System.out.println("\n=== GESTIÓN DE TAREAS ===");
            System.out.println("1. Agregar tarea normal");
            System.out.println("2. Agregar tarea urgente");
            System.out.println("3. Mostrar tareas");
            System.out.println("4. Procesar tarea");
            System.out.println("5. Salir");

            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese la tarea normal: ");
                    String tareaNormal = sc.nextLine();

                    tareas.offerLast("Normal: " + tareaNormal);
                    System.out.println("Tarea normal agregada al final.");
                    break;

                case 2:
                    System.out.print("Ingrese la tarea urgente: ");
                    String tareaUrgente = sc.nextLine();

                    tareas.offerFirst("Urgente: " + tareaUrgente);
                    System.out.println("Tarea urgente agregada al inicio.");
                    break;

                case 3:
                    System.out.println("\n=== ORDEN DE EJECUCIÓN ===");

                    if (tareas.isEmpty()) {
                        System.out.println("No hay tareas pendientes.");
                    } else {
                        for (String tarea : tareas) {
                            System.out.println(tarea);
                        }
                    }
                    break;

                case 4:
                    if (!tareas.isEmpty()) {
                        String tareaProcesada = tareas.pollFirst();
                        System.out.println("Procesando tarea: " + tareaProcesada);
                    } else {
                        System.out.println("No hay tareas para procesar.");
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}
