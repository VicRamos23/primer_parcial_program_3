package com.universidad.primer_parcial_progra_3.model;

public class Nodo {

    public Pedido pedido;
    public Nodo siguiente;

    public Nodo(Pedido pedido) {
        this.pedido = pedido;
        this.siguiente = null;
    }
}