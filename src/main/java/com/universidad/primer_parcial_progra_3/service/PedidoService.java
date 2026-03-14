package com.universidad.primer_parcial_progra_3.service;

import com.universidad.primer_parcial_progra_3.model.Pedido;
import com.universidad.primer_parcial_progra_3.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    // Agregar un nuevo pedido a la cola
    public Pedido agregarPedido(String cliente, String producto, int cantidad) {
        if (cliente == null || cliente.isBlank()) {
            throw new IllegalArgumentException("El cliente no puede estar vacío");
        }
        if (producto == null || producto.isBlank()) {
            throw new IllegalArgumentException("El producto no puede estar vacío");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        return pedidoRepository.enqueue(cliente, producto, cantidad);
    }

    // Atender (eliminar) el pedido del frente
    public Pedido atenderPedido() {
        if (pedidoRepository.estaVacia()) {
            throw new IllegalStateException("No hay pedidos en la cola");
        }
        return pedidoRepository.dequeue();
    }

    // Consultar el pedido del frente sin eliminarlo
    public Pedido consultarFrente() {
        if (pedidoRepository.estaVacia()) {
            throw new IllegalStateException("No hay pedidos en la cola");
        }
        return pedidoRepository.front();
    }

    // Listar todos los pedidos en cola
    public List<Pedido> listarPedidos() {
        return pedidoRepository.listar();
    }

    public boolean estaVacia() {
        return pedidoRepository.estaVacia();
    }

    public int totalPedidos() {
        return pedidoRepository.getTamanio();
    }
}