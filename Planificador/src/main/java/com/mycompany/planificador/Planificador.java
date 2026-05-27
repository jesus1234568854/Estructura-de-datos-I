package com.mycompany.planificador;

import java.util.Scanner;

public class Planificador {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Crear lista
        ListaCircular lista = new ListaCircular();

        // Insertar procesos
        lista.insertar("P1");
        lista.insertar("P2");
        lista.insertar("P3");
        lista.insertar("P4");

        // Mostrar lista original
        System.out.println("LISTA ORIGINAL:");
        lista.mostrar();

        // Simulación derecha
        lista.recorrerDerecha(8);

        // Simulación izquierda
        lista.recorrerIzquierda(8);

        // Preguntar al final si desea eliminar
        System.out.print("\n¿Desea eliminar un proceso? (si/no): ");
        String respuesta = entrada.nextLine();

        if (respuesta.equalsIgnoreCase("si")) {

            System.out.print("Ingrese el proceso a eliminar: ");
            String procesoEliminar = entrada.nextLine();

            lista.eliminar(procesoEliminar);

            System.out.println("\nLISTA ACTUALIZADA:");
            lista.mostrar();

        } else {

            System.out.println("\nPrograma finalizado.");
        }

        entrada.close();
    }
}
