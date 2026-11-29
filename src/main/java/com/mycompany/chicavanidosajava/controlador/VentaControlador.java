
package com.mycompany.chicavanidosajava.controlador;

import com.mycompany.chicavanidosajava.modelo.Carrito;
import com.mycompany.chicavanidosajava.modelo.Usuario;
import com.mycompany.chicavanidosajava.repositorio.VentaRepositorio;
import java.sql.SQLException;
import java.util.ArrayList;
import java.time.LocalDate;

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

    // VALIDAR ADMINISTRADOR

    private void validarAdministrador(Usuario usuario) {

        if (usuario == null
                || !usuario.isActivo()
                || !"ADMIN".equals(usuario.getRol())) {

            throw new IllegalArgumentException(
                    "Acceso exclusivo para administradores");
        }
    }

    // VALIDAR FECHAS

    private void validarFechas(
            LocalDate fechaInicio,
            LocalDate fechaFin) {

        if (fechaInicio != null
                && fechaFin != null
                && fechaInicio.isAfter(fechaFin)) {

            throw new IllegalArgumentException(
                    "La fecha inicial no puede ser "
                    + "posterior a la fecha final");
        }
    }

    // OBTENER RESUMEN DE VENTAS

    public Object[] obtenerResumenVentas(
            Usuario usuario,
            LocalDate fechaInicio,
            LocalDate fechaFin) throws SQLException {

        validarAdministrador(usuario);
        validarFechas(fechaInicio, fechaFin);

        return repositorio.obtenerResumenVentas(
                fechaInicio, fechaFin);
    }

    // LISTAR TODAS LAS VENTAS

    public ArrayList<Object[]> listarVentas(
            Usuario usuario,
            LocalDate fechaInicio,
            LocalDate fechaFin) throws SQLException {

        validarAdministrador(usuario);
        validarFechas(fechaInicio, fechaFin);

        return repositorio.listarVentas(
                fechaInicio, fechaFin);
    }

    // CONSULTAR DETALLE DE VENTA ADMINISTRADOR

    public ArrayList<Object[]> listarDetalleVentaAdmin(
            Usuario usuario,
            int idVenta) throws SQLException {

        validarAdministrador(usuario);

        if (idVenta <= 0) {
            throw new IllegalArgumentException(
                    "La venta no es valida");
        }

        return repositorio.listarDetalleVentaAdmin(
                idVenta);
    }
}
