package com.condoy.pedidos.model;

public class Pedido {
    private Long id;
    private String cliente;
    private double total;
    private String estado;

    public Pedido(Long id, String cliente, double total, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.total = total;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public double getTotal() {
        return total;
    }


    public String getEstado() {
        return estado;
    }
}
