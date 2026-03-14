package com.universidad.primer_parcial_progra_3.controller;

import com.universidad.primer_parcial_progra_3.model.Pedido;
import com.universidad.primer_parcial_progra_3.service.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // ENQUEUE — POST /api/pedidos/enqueue
    @PostMapping("/enqueue")
    public ResponseEntity<Map<String, Object>> enqueue(@RequestBody Map<String, Object> body) {
        try {
            String cliente = (String) body.get("cliente");
            String producto = (String) body.get("producto");
            int cantidad = (int) body.get("cantidad");

            Pedido pedido = pedidoService.agregarPedido(cliente, producto, cantidad);

            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("mensaje", "Pedido agregado a la cola correctamente");
            respuesta.put("pedido", pedido);
            respuesta.put("totalEnCola", pedidoService.totalPedidos());

            return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
        } catch (IllegalArgumentException e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    // FRONT — GET /api/pedidos/front
    @GetMapping("/front")
    public ResponseEntity<Map<String, Object>> front() {
        try {
            Pedido pedido = pedidoService.consultarFrente();

            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("mensaje", "Pedido al frente de la cola");
            respuesta.put("pedido", pedido);

            return ResponseEntity.ok(respuesta);
        } catch (IllegalStateException e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    // DEQUEUE — DELETE /api/pedidos/dequeue
    @DeleteMapping("/dequeue")
    public ResponseEntity<Map<String, Object>> dequeue() {
        try {
            Pedido pedido = pedidoService.atenderPedido();

            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("mensaje", "Pedido atendido y eliminado de la cola");
            respuesta.put("pedidoAtendido", pedido);
            respuesta.put("totalEnCola", pedidoService.totalPedidos());

            return ResponseEntity.ok(respuesta);
        } catch (IllegalStateException e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    // LISTAR — GET /api/pedidos
    @GetMapping
    public ResponseEntity<Map<String, Object>> listar() {
        List<Pedido> pedidos = pedidoService.listarPedidos();

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("pedidos", pedidos);
        respuesta.put("totalEnCola", pedidoService.totalPedidos());
        respuesta.put("colaVacia", pedidoService.estaVacia());

        return ResponseEntity.ok(respuesta);
    }
}