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

        // Preguntar qué proceso desea eliminar
        System.out.print("\n¿Qué proceso desea eliminar? o presione enter si no desea eliminar nada: ");
        String procesoEliminar = entrada.nextLine();

        // Eliminar proceso
        lista.eliminar(procesoEliminar);

        // Mostrar lista actualizada
        System.out.println("\nLISTA ACTUALIZADA:");
        lista.mostrar();

        // Simulación derecha
        lista.recorrerDerecha(8);

        // Simulación izquierda
        lista.recorrerIzquierda(8);

        entrada.close();
    }
}