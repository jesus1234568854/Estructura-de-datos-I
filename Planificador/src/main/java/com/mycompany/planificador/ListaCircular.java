package com.mycompany.planificador;

public class ListaCircular {

    Nodo cabeza;

    // Insertar proceso
    public void insertar(String proceso) {

        Nodo nuevo = new Nodo(proceso);

        // Lista vacía
        if (cabeza == null) {

            cabeza = nuevo;

        } else {

            Nodo ultimo = cabeza.ant;

            // Conexiones
            ultimo.sig = nuevo;
            nuevo.ant = ultimo;

            nuevo.sig = cabeza;
            cabeza.ant = nuevo;
        }
    }

    // Eliminar proceso
    public void eliminar(String proceso) {

        // Verificar lista vacía
        if (cabeza == null) {

            System.out.println("La lista está vacía");
            return;
        }

        Nodo actual = cabeza;

        do {

            // Buscar proceso
            if (actual.proceso.equalsIgnoreCase(proceso)) {

                // Caso: un solo nodo
                if (actual.sig == actual) {

                    cabeza = null;

                } else {

                    // Reconectar nodos
                    actual.ant.sig = actual.sig;
                    actual.sig.ant = actual.ant;

                    // Si se elimina la cabeza
                    if (actual == cabeza) {
                        cabeza = actual.sig;
                    }
                }

                System.out.println("Proceso eliminado: " + proceso);
                return;
            }

            actual = actual.sig;

        } while (actual != cabeza);

        System.out.println("Proceso no encontrado");
    }

    // Mostrar lista
    public void mostrar() {

        if (cabeza == null) {

            System.out.println("Lista vacía");
            return;
        }

        Nodo actual = cabeza;

        do {

            System.out.print(actual.proceso + " -> ");
            actual = actual.sig;

        } while (actual != cabeza);

        System.out.println("(cabeza)");
    }

    // Recorrer derecha
    public void recorrerDerecha(int pasos) {

        if (cabeza == null) return;

        Nodo actual = cabeza;

        System.out.println("\n▶ Planificador hacia la DERECHA:");

        for (int i = 0; i < pasos; i++) {

            System.out.println("Ejecutando: " + actual.proceso);
            actual = actual.sig;
        }
    }

    // Recorrer izquierda
    public void recorrerIzquierda(int pasos) {

        if (cabeza == null) return;

        Nodo actual = cabeza;

        System.out.println("\n◀ Planificador hacia la IZQUIERDA:");

        for (int i = 0; i < pasos; i++) {

            System.out.println("Ejecutando: " + actual.proceso);
            actual = actual.ant;
        }
    }
}