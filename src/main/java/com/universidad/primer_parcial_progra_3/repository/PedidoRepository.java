package com.universidad.primer_parcial_progra_3.repository;

import com.universidad.primer_parcial_progra_3.model.Nodo;
import com.universidad.primer_parcial_progra_3.model.Pedido;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PedidoRepository {

    private Nodo frente;
    private Nodo final_;
    private int tamanio;
    private long contadorId;

    public PedidoRepository() {
        this.frente = null;
        this.final_ = null;
        this.tamanio = 0;
        this.contadorId = 1;
    }

    // ENQUEUE — agrega un pedido al final de la cola
    public Pedido enqueue(String cliente, String producto, int cantidad) {
        Pedido pedido = new Pedido(contadorId++, cliente, producto, cantidad);
        Nodo nuevo = new Nodo(pedido);

        if (final_ == null) {
            frente = nuevo;
            final_ = nuevo;
        } else {
            final_.siguiente = nuevo;
            final_ = nuevo;
        }

        tamanio++;
        return pedido;
    }

    // DEQUEUE — elimina y retorna el pedido del frente
    public Pedido dequeue() {
        if (frente == null) return null;

        Pedido pedido = frente.pedido;
        frente = frente.siguiente;

        if (frente == null) {
            final_ = null;
        }

        tamanio--;
        return pedido;
    }

    // FRONT — consulta el pedido del frente sin eliminarlo
    public Pedido front() {
        if (frente == null) return null;
        return frente.pedido;
    }

    // Listar todos los pedidos en orden
    public List<Pedido> listar() {
        List<Pedido> lista = new ArrayList<>();
        Nodo actual = frente;
        while (actual != null) {
            lista.add(actual.pedido);
            actual = actual.siguiente;
        }
        return lista;
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    public int getTamanio() {
        return tamanio;
    }
}