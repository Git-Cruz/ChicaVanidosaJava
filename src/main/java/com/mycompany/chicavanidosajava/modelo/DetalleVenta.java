
package com.mycompany.chicavanidosajava.modelo;

import java.math.BigDecimal;

public class DetalleVenta {

    private int idDetalle;
    private int idVenta;
    private String referenciaProducto;
    private int cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;

    public DetalleVenta(int idDetalle, int idVenta,
                        String referenciaProducto,
                        int cantidad,
                        BigDecimal precioUnitario,
                        BigDecimal subtotal) {

        this.idDetalle = idDetalle;
        this.idVenta = idVenta;
        this.referenciaProducto = referenciaProducto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subtotal = subtotal;
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public String getReferenciaProducto() {
        return referenciaProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }
}
