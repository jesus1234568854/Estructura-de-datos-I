package com.mycompany.planificador;

public class Nodo {

    String proceso;
    Nodo sig;
    Nodo ant;

    // Constructor
    public Nodo(String proceso) {

        this.proceso = proceso;

        // Se apunta a sí mismo
        this.sig = this;
        this.ant = this;
    }
}