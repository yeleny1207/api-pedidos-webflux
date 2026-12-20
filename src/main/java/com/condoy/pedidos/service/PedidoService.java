package com.condoy.pedidos.service;

import com.condoy.pedidos.model.Pedido;
import com.condoy.pedidos.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.Duration;

@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    private final Predicate<Pedido> filtroAprobados =
            pedido -> "APROBADO".equals(pedido.getEstado())
                    && pedido.getTotal() >= 100;

    private final Function<Pedido, String> clienteMayusculas =
            pedido -> pedido.getCliente().toUpperCase();

    private final Consumer<Pedido> mostrarResumen =
            pedido -> System.out.println(
                    "Cliente: " + pedido.getCliente()
                            + " | Total: " + pedido.getTotal());

    private final Supplier<String> mensajeEstado =
            () -> "Procesamiento de pedidos completado";

    public List<String> obtenerClientesAprobados() {
        List<String> clientes = repository.obtenerTodos()
                .stream()
                .filter(filtroAprobados)
                .peek(mostrarResumen)
                .map(clienteMayusculas)
                .distinct()
                .sorted()
                .toList();

        System.out.println(mensajeEstado.get());

        return clientes;
    }

    public Flux<Pedido> obtenerTodos() {
        return Flux.fromIterable(repository.obtenerTodos());
    }

    public Flux<Pedido> obtenerAprobados() {
        return obtenerTodos()
                .filter(filtroAprobados);
    }

    public Mono<Pedido> obtenerPorId(Long id) {
        return obtenerTodos()
                .filter(pedido -> pedido.getId().equals(id))
                .next();
    }

    public Flux<Pedido> obtenerEventos() {
        return obtenerTodos()
                .delayElements(Duration.ofSeconds(1));
    }
}