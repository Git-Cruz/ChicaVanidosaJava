package com.mycompany.chicavanidosajava.controlador;

import com.mycompany.chicavanidosajava.modelo.Carrito;
import com.mycompany.chicavanidosajava.repositorio.VentaRepositorio;
import java.sql.SQLException;
import java.util.ArrayList;

public class VentaControlador {

    private final VentaRepositorio repositorio =
            new VentaRepositorio();

    // CONFIRMAR COMPRA

    public int confirmarCompra(int clienteId, Carrito carrito)
            throws SQLException {

        if (clienteId <= 0) {
            throw new SQLException(
                    "El cliente no es valido");
        }

        if (carrito == null || carrito.estaVacio()) {
            throw new SQLException(
                    "El carrito esta vacio");
        }

        return repositorio.registrarVenta(
                clienteId, carrito);
    }

    // CONSULTAR HISTORIAL DE PEDIDOS

    public ArrayList<Object[]> listarVentasPorCliente(
            int clienteId) throws SQLException {

        if (clienteId <= 0) {
            throw new SQLException(
                    "El cliente no es valido");
        }

        return repositorio.listarVentasPorCliente(
                clienteId);
    }

    // CONSULTAR DETALLES DE UN PEDIDO

    public ArrayList<Object[]> listarDetallesVenta(
            int idVenta, int clienteId)
            throws SQLException {

        if (idVenta <= 0) {
            throw new SQLException(
                    "El pedido no es valido");
        }

        if (clienteId <= 0) {
            throw new SQLException(
                    "El cliente no es valido");
        }

        return repositorio.listarDetallesVenta(
                idVenta, clienteId);
    }
}