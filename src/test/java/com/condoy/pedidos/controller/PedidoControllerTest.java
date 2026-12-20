
package com.condoy.pedidos.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class PedidoControllerTest {

    @LocalServerPort
    private int port;

    private WebTestClient webTestClient;

    @BeforeEach
    void setUp() {
        webTestClient = WebTestClient.bindToServer()
                .baseUrl("http://localhost:" + port)
                .build();
    }

    // PRUEBA 1: Consulta de pedidos aprobados - HTTP 200
    @Test
    void consultarPedidosAprobados() {

        // Arrange
        String endpoint = "/api/pedidos/aprobados";

        System.out.println("\n=== CONSULTA DE PEDIDOS APROBADOS ===");
        System.out.println("GET " + endpoint);

        // Act y Assert
        webTestClient.get()
                .uri(endpoint)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(4)
                .consumeWith(respuesta -> {
                    System.out.println("Estado HTTP: "
                            + respuesta.getStatus());

                    System.out.println("Respuesta obtenida: "
                            + new String(respuesta.getResponseBody(),
                            java.nio.charset.StandardCharsets.UTF_8));
                });
    }
    // PRUEBA 2: Consulta de pedido inexistente - HTTP 404
    @Test
    void consultarPedidoInexistente() {

        // Arrange
        Long id = 99L;
        String endpoint = "/api/pedidos/" + id;

        System.out.println("\n=== CONSULTA DE PEDIDO INEXISTENTE ===");
        System.out.println("GET " + endpoint);

        // Act y Assert
        webTestClient.get()
                .uri(endpoint)
                .exchange()
                .expectStatus().isNotFound()
                .expectBody()
                .consumeWith(respuesta -> {
                    System.out.println("Estado HTTP: "
                            + respuesta.getStatus());

                    System.out.println("Respuesta obtenida: "
                            + new String(respuesta.getResponseBody(),
                            java.nio.charset.StandardCharsets.UTF_8));
                });
    }
}
