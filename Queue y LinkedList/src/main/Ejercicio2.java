package main;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Pilas para atrás y adelante
        Deque<String> atras = new ArrayDeque<>();
        Deque<String> adelante = new ArrayDeque<>();

        String paginaActual = "Inicio";

        int opcion;

        do {

            System.out.println("\n=== NAVEGADOR WEB ===");
            System.out.println("Página actual: " + paginaActual);

            System.out.println("\n1. Visitar nueva página");
            System.out.println("2. Retroceder");
            System.out.println("3. Avanzar");
            System.out.println("4. Mostrar historial");
            System.out.println("5. Salir");

            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    // Guardar página actual en historial atrás
                    atras.addLast(paginaActual);

                    System.out.print("Ingrese la nueva página: ");
                    paginaActual = sc.nextLine();

                    // Limpiar historial adelante
                    adelante.clear();

                    System.out.println("Visitando: " + paginaActual);

                    break;

                case 2:

                    if (!atras.isEmpty()) {

                        adelante.addLast(paginaActual);

                        paginaActual = atras.removeLast();

                        System.out.println("Retrocediste a: " + paginaActual);

                    } else {

                        System.out.println("No hay páginas para retroceder.");
                    }

                    break;

                case 3:

                    if (!adelante.isEmpty()) {

                        atras.addLast(paginaActual);

                        paginaActual = adelante.removeLast();

                        System.out.println("Avanzaste a: " + paginaActual);

                    } else {

                        System.out.println("No hay páginas para avanzar.");
                    }

                    break;

                case 4:

                    System.out.println("\n=== HISTORIAL ===");

                    System.out.println("Atrás: " + atras);

                    System.out.println("Página actual: " + paginaActual);

                    System.out.println("Adelante: " + adelante);

                    break;

                case 5:

                    System.out.println("Saliendo del navegador...");

                    break;

                default:

                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}