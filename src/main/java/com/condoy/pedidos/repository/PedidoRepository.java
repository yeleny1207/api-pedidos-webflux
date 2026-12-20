package com.condoy.pedidos.repository;

import com.condoy.pedidos.model.Pedido;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import com.condoy.pedidos.model.Pedido;

import java.util.List;

@Repository
public class PedidoRepository {

    private final List<Pedido> pedidos = List.of(
            new Pedido(1L, "Ana", 150.00, "APROBADO"),
            new Pedido(2L, "Carlos", 250.00, "APROBADO"),
            new Pedido(3L, "Maria", 80.00, "PENDIENTE"),
            new Pedido(4L, "Ana", 100.00, "APROBADO"),
            new Pedido(5L, "Carlos", 320.00, "APROBADO"),
            new Pedido(6L, "Luis", 60.00, "PENDIENTE")
    );

    public List<Pedido> obtenerTodos() {
        return pedidos;
    }
}