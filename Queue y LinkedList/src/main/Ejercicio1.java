package main;
import java.util.LinkedList;
import java.util.Queue;

public class Ejercicio1 {

    public static void main(String[] args) {

        Queue<String> colaClientes = new LinkedList<>();

        colaClientes.offer("Carlos");
        colaClientes.offer("María");
        colaClientes.offer("José");
        colaClientes.offer("Ana");
        colaClientes.offer("Luis");
        colaClientes.offer("Sofía");
        colaClientes.offer("Pedro");
        colaClientes.offer("Elena");

        System.out.println("=== SISTEMA DE TURNOS DEL BANCO ===\n");

        while (!colaClientes.isEmpty()) {

            System.out.println("Cliente en espera: " + colaClientes.peek());

            String atendido = colaClientes.poll();
            System.out.println("Cliente atendido: " + atendido);

            System.out.println("Clientes restantes: " + colaClientes.size());

            System.out.println("----------------------------");
        }

        System.out.println("La cola de clientes está vacía.");
    }
}
