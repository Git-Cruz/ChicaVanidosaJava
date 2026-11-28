
package com.mycompany.chicavanidosajava.modelo;

import java.time.LocalDateTime;
import java.math.BigDecimal;

public class Venta {

    private int idVenta;
    private int clienteId;
    private LocalDateTime fecha;
    private BigDecimal total;
    private String estado;

    public Venta(int idVenta, int clienteId,
                 LocalDateTime fecha, BigDecimal total,
                 String estado) {

        this.idVenta = idVenta;
        this.clienteId = clienteId;
        this.fecha = fecha;
        this.total = total;
        this.estado = estado;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public int getClienteId() {
        return clienteId;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public String getEstado() {
        return estado;
    }
}
