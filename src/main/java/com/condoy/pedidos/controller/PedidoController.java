package com.condoy.pedidos.controller;

import com.condoy.pedidos.model.Pedido;
import com.condoy.pedidos.service.PedidoService;
import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Pedido> obtenerTodos() {
        return service.obtenerTodos();
    }

    @GetMapping("/aprobados")
    public Flux<Pedido> obtenerAprobados() {
        return service.obtenerAprobados();
    }

    @GetMapping("/{id}")
    public Mono<Pedido> obtenerPorId(@PathVariable("id") Long id) {
        return service.obtenerPorId(id)
                .switchIfEmpty(Mono.error(
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Pedido no encontrado")));
    }

    @GetMapping(value = "/eventos",
            produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Pedido> obtenerEventos() {
        return service.obtenerEventos();
    }
}