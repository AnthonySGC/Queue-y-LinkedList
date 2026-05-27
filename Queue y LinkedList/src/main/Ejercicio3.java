package main;

import java.util.PriorityQueue;

class Paciente implements Comparable<Paciente> {

    private String nombre;
    private int prioridad;

    public Paciente(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrioridad() {
        return prioridad;
    }

    @Override
    public int compareTo(Paciente otro) {
        return Integer.compare(this.prioridad, otro.prioridad);
    }

    @Override
    public String toString() {
        return nombre + " - Prioridad " + prioridad;
    }
}

public class Ejercicio3 {

    public static void main(String[] args) {

        PriorityQueue<Paciente> colaPacientes = new PriorityQueue<>();

        colaPacientes.offer(new Paciente("Carlos", 3));
        colaPacientes.offer(new Paciente("María", 1));
        colaPacientes.offer(new Paciente("José", 2));
        colaPacientes.offer(new Paciente("Ana", 1));
        colaPacientes.offer(new Paciente("Luis", 3));
        colaPacientes.offer(new Paciente("Sofía", 2));

        System.out.println("=== ORDEN DE ATENCIÓN ===");

        while (!colaPacientes.isEmpty()) {
            Paciente paciente = colaPacientes.poll();
            System.out.println("Atendiendo a: " + paciente);
        }
    }
}