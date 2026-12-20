
package com.condoy.pedidos.service;

import com.condoy.pedidos.model.Pedido;
import com.condoy.pedidos.repository.PedidoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PedidoServiceTest {

    private PedidoService service;

    @BeforeEach
    void setUp() {
        service = new PedidoService(new PedidoRepository());
    }

    // PRUEBA 1: Obtención de todos los pedidos
    @Test
    void obtenerTodosLosPedidos() {

        // Arrange
        int cantidadEsperada = 6;

        // Act
        Flux<Pedido> resultado = service.obtenerTodos();

        // Assert
        StepVerifier.create(resultado)
                .expectNextCount(cantidadEsperada)
                .verifyComplete();
    }

    // PRUEBA 2: Obtención de pedidos aprobados
    @Test
    void obtenerPedidosAprobados() {

        // Arrange
        int cantidadEsperada = 4;

        // Act
        Mono<List<Pedido>> resultado =
                service.obtenerAprobados().collectList();

        // Assert
        StepVerifier.create(resultado)
                .assertNext(pedidos -> {
                    assertEquals(cantidadEsperada, pedidos.size());
                    pedidos.forEach(pedido ->
                            assertEquals("APROBADO", pedido.getEstado()));
                })
                .verifyComplete();
    }

    // PRUEBA 3: Consulta de un pedido existente
    @Test
    void obtenerPedidoExistente() {

        // Arrange
        Long id = 1L;

        // Act
        Mono<Pedido> resultado = service.obtenerPorId(id);

        // Assert
        StepVerifier.create(resultado)
                .expectNextMatches(pedido ->
                        pedido.getId().equals(id))
                .verifyComplete();
    }

    // PRUEBA 4: Consulta de un identificador inexistente
    @Test
    void obtenerPedidoInexistente() {

        // Arrange
        Long id = 99L;

        System.out.println("\n=== CONSULTA DE PEDIDO ===");
        System.out.println("Identificador solicitado: " + id);

        // Act
        Mono<Pedido> resultado = service.obtenerPorId(id)
                .doOnSuccess(pedido -> {
                    if (pedido == null) {
                        System.out.println("Pedido no encontrado.");
                        System.out.println(
                                "El flujo Mono finalizo sin emitir elementos.");
                    }
                });

        // Assert
        StepVerifier.create(resultado)
                .verifyComplete();
    }

    // PRUEBA 5: Filtrado de pedidos aprobados >= 100
    @Test
    void filtrarPedidosAprobadosMayorIgual100() {

        // Arrange
        PedidoRepository repositorioPrueba = new PedidoRepository() {
            @Override
            public List<Pedido> obtenerTodos() {
                return List.of(
                        new Pedido(1L, "Ana", 150.00, "APROBADO"),
                        new Pedido(2L, "Carlos", 90.00, "APROBADO"),
                        new Pedido(3L, "Maria", 200.00, "PENDIENTE"),
                        new Pedido(4L, "Luis", 100.00, "APROBADO")
                );
            }
        };

        PedidoService servicioPrueba =
                new PedidoService(repositorioPrueba);

        System.out.println("\n=== PEDIDOS ANTES DEL FILTRADO ===");

        repositorioPrueba.obtenerTodos().forEach(pedido ->
                System.out.println(
                        "Cliente: " + pedido.getCliente()
                                + " | Total: " + pedido.getTotal()
                                + " | Estado: " + pedido.getEstado()
                ));

        // Act
        System.out.println("\n=== PEDIDOS DESPUES DEL FILTRADO ===");

        Flux<Pedido> resultado = servicioPrueba.obtenerAprobados()
                .doOnNext(pedido ->
                        System.out.println(
                                "Cliente: " + pedido.getCliente()
                                        + " | Total: " + pedido.getTotal()
                                        + " | Estado: " + pedido.getEstado()
                        ));

        // Assert
        StepVerifier.create(resultado)
                .expectNextMatches(pedido ->
                        pedido.getId().equals(1L)
                                && pedido.getTotal() >= 100
                                && "APROBADO".equals(pedido.getEstado()))
                .expectNextMatches(pedido ->
                        pedido.getId().equals(4L)
                                && pedido.getTotal() >= 100
                                && "APROBADO".equals(pedido.getEstado()))
                .verifyComplete();
    }

    // PRUEBA 6: Exclusión de pedidos pendientes
    @Test
    void excluirPedidosPendientes() {

        // Arrange
        PedidoRepository repositorioPrueba = new PedidoRepository() {
            @Override
            public List<Pedido> obtenerTodos() {
                return List.of(
                        new Pedido(1L, "Ana", 150.00, "APROBADO"),
                        new Pedido(2L, "Maria", 200.00, "PENDIENTE")
                );
            }
        };

        PedidoService servicioPrueba =
                new PedidoService(repositorioPrueba);

        System.out.println("\n=== PEDIDOS ANTES DEL FILTRADO ===");

        repositorioPrueba.obtenerTodos().forEach(pedido ->
                System.out.println(
                        "Cliente: " + pedido.getCliente()
                                + " | Total: " + pedido.getTotal()
                                + " | Estado: " + pedido.getEstado()
                ));

        // Act
        Mono<List<Pedido>> resultado =
                servicioPrueba.obtenerAprobados().collectList();

        // Assert
        StepVerifier.create(resultado)
                .assertNext(pedidos -> {

                    System.out.println(
                            "\n=== PEDIDOS DESPUES DEL FILTRADO ===");

                    pedidos.forEach(pedido ->
                            System.out.println(
                                    "Cliente: " + pedido.getCliente()
                                            + " | Total: " + pedido.getTotal()
                                            + " | Estado: " + pedido.getEstado()
                            ));

                    long pendientes = pedidos.stream()
                            .filter(pedido ->
                                    "PENDIENTE".equals(pedido.getEstado()))
                            .count();

                    System.out.println(
                            "Cantidad de pedidos pendientes encontrados: "
                                    + pendientes);

                    assertEquals(1, pedidos.size());
                    assertEquals(1L, pedidos.get(0).getId());

                    assertFalse(pedidos.stream().anyMatch(pedido ->
                            "PENDIENTE".equals(pedido.getEstado())));
                })
                .verifyComplete();
    }

    // PRUEBA 7: Ordenamiento y eliminación de nombres duplicados
    @Test
    void ordenarYEliminarClientesDuplicados() {

        // Arrange
        PedidoRepository repositorioPrueba = new PedidoRepository() {
            @Override
            public List<Pedido> obtenerTodos() {
                return List.of(
                        new Pedido(1L, "Carlos", 150.00, "APROBADO"),
                        new Pedido(2L, "Ana", 250.00, "APROBADO"),
                        new Pedido(3L, "Carlos", 100.00, "APROBADO"),
                        new Pedido(4L, "Ana", 320.00, "APROBADO")
                );
            }
        };

        PedidoService servicioPrueba =
                new PedidoService(repositorioPrueba);

        List<String> nombresIniciales = repositorioPrueba.obtenerTodos()
                .stream()
                .map(Pedido::getCliente)
                .toList();

        System.out.println(
                "\n=== NOMBRES ANTES DEL PROCESAMIENTO ===");
        System.out.println(nombresIniciales);

        // Act
        List<String> resultado =
                servicioPrueba.obtenerClientesAprobados();

        System.out.println(
                "\n=== NOMBRES DESPUES DEL PROCESAMIENTO ===");
        System.out.println(resultado);

        System.out.println(
                "Cantidad inicial: " + nombresIniciales.size());
        System.out.println(
                "Cantidad final: " + resultado.size());

        // Assert
        assertEquals(List.of("ANA", "CARLOS"), resultado);
    }
}
