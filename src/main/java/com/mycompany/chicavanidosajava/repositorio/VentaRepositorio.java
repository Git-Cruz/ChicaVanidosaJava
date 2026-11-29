package com.mycompany.chicavanidosajava.repositorio;

import com.mycompany.chicavanidosajava.conexion.ConexionBD;
import com.mycompany.chicavanidosajava.modelo.Carrito;
import com.mycompany.chicavanidosajava.modelo.ItemCarrito;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.time.LocalDate;
import java.sql.Date;

public class VentaRepositorio {

    public int registrarVenta(int clienteId, Carrito carrito)
            throws SQLException {

        if (clienteId <= 0) {
            throw new SQLException("Cliente invalido");
        }

        if (carrito == null || carrito.estaVacio()) {
            throw new SQLException("El carrito esta vacio");
        }

        String sqlVenta = """
            INSERT INTO ventas (cliente_id, total, estado)
            VALUES (?, ?, 'CONFIRMADA')
            """;

        String sqlProducto = """
            SELECT precio, stock
            FROM productos
            WHERE referencia = ?
            FOR UPDATE
            """;

        String sqlDetalle = """
            INSERT INTO detalle_venta
            (id_venta, referencia_producto, cantidad,
             precio_unitario, subtotal)
            VALUES (?, ?, ?, ?, ?)
            """;

        String sqlStock = """
            UPDATE productos
            SET stock = stock - ?
            WHERE referencia = ? AND stock >= ?
            """;

        String sqlTotal = """
            UPDATE ventas
            SET total = ?
            WHERE id_venta = ?
            """;

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException(
                        "No se pudo conectar a MySQL");
            }

            conexion.setAutoCommit(false);

            try {

                int idVenta;

                BigDecimal total = BigDecimal.ZERO;

                // 1. Registrar la venta
                try (PreparedStatement ps
                        = conexion.prepareStatement(
                                sqlVenta,
                                Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, clienteId);
                    ps.setBigDecimal(2, BigDecimal.ZERO);

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                    "No se genero el ID de venta");
                        }

                        idVenta = rs.getInt(1);
                    }
                }

                // 2. Procesar los productos del carrito
                for (ItemCarrito item : carrito.getItems()) {

                    String referencia
                            = item.getProducto().getReferencia();

                    int cantidad = item.getCantidad();

                    if (cantidad <= 0) {
                        throw new SQLException(
                                "Cantidad invalida");
                    }

                    BigDecimal precio;
                    int stock;

                    // Consultar precio y stock actual
                    try (PreparedStatement ps
                            = conexion.prepareStatement(sqlProducto)) {

                        ps.setString(1, referencia);

                        try (ResultSet rs = ps.executeQuery()) {

                            if (!rs.next()) {
                                throw new SQLException(
                                        "Producto no encontrado: "
                                        + referencia);
                            }

                            precio = rs.getBigDecimal("precio");
                            stock = rs.getInt("stock");
                        }
                    }

                    if (cantidad > stock) {
                        throw new SQLException(
                                "Stock insuficiente para: "
                                + referencia);
                    }

                    BigDecimal precioCarrito
                            = BigDecimal.valueOf(
                                    item.getProducto().getPrecio());

                    if (precio.compareTo(precioCarrito) != 0) {
                        throw new SQLException(
                                "El precio del producto "
                                + referencia
                                + " ha cambiado. "
                                + "Actualice su carrito.");
                    }

                    BigDecimal subtotal = precio.multiply(
                            BigDecimal.valueOf(cantidad));

                    total = total.add(subtotal);

                    // 3. Registrar detalle de la venta
                    try (PreparedStatement ps
                            = conexion.prepareStatement(sqlDetalle)) {

                        ps.setInt(1, idVenta);
                        ps.setString(2, referencia);
                        ps.setInt(3, cantidad);
                        ps.setBigDecimal(4, precio);
                        ps.setBigDecimal(5, subtotal);

                        ps.executeUpdate();
                    }

                    // 4. Descontar stock
                    try (PreparedStatement ps
                            = conexion.prepareStatement(sqlStock)) {

                        ps.setInt(1, cantidad);
                        ps.setString(2, referencia);
                        ps.setInt(3, cantidad);

                        if (ps.executeUpdate() != 1) {

                            throw new SQLException(
                                    "No se pudo actualizar el stock");
                        }
                    }
                }

                // 5. Actualizar total de la venta
                try (PreparedStatement ps
                        = conexion.prepareStatement(sqlTotal)) {

                    ps.setBigDecimal(1, total);
                    ps.setInt(2, idVenta);

                    ps.executeUpdate();
                }

                // 6. Confirmar toda la operacion
                conexion.commit();

                return idVenta;

            } catch (SQLException | RuntimeException ex) {

                try {
                    conexion.rollback();
                } catch (SQLException errorRollback) {
                    ex.addSuppressed(errorRollback);
                }

                throw ex;
            }
        }
    }

    public ArrayList<Object[]> listarVentasPorCliente(
            int clienteId) throws SQLException {

        ArrayList<Object[]> ventas = new ArrayList<>();

        String sql = """
        SELECT id_venta, fecha, total, estado
        FROM ventas
        WHERE cliente_id = ?
        ORDER BY fecha DESC, id_venta DESC
        """;

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException(
                        "No se pudo conectar a MySQL");
            }

            try (PreparedStatement ps
                    = conexion.prepareStatement(sql)) {

                ps.setInt(1, clienteId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        ventas.add(new Object[]{
                            rs.getInt("id_venta"),
                            rs.getTimestamp("fecha"),
                            rs.getBigDecimal("total"),
                            rs.getString("estado")
                        });
                    }
                }
            }
        }

        return ventas;
    }

    public ArrayList<Object[]> listarDetallesVenta(
            int idVenta, int clienteId) throws SQLException {

        ArrayList<Object[]> detalles = new ArrayList<>();

        String sql = """
        SELECT d.referencia_producto,
               d.cantidad,
               d.precio_unitario,
               d.subtotal
        FROM detalle_venta d
        INNER JOIN ventas v
            ON d.id_venta = v.id_venta
        WHERE d.id_venta = ?
          AND v.cliente_id = ?
        ORDER BY d.id_detalle
        """;

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException(
                        "No se pudo conectar a MySQL");
            }

            try (PreparedStatement ps
                    = conexion.prepareStatement(sql)) {

                ps.setInt(1, idVenta);
                ps.setInt(2, clienteId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        detalles.add(new Object[]{
                            rs.getString("referencia_producto"),
                            rs.getInt("cantidad"),
                            rs.getBigDecimal("precio_unitario"),
                            rs.getBigDecimal("subtotal")
                        });
                    }
                }
            }
        }

        return detalles;
    }

    public Object[] obtenerResumenVentas(
            LocalDate fechaInicio,
            LocalDate fechaFin) throws SQLException {

        String sql = """
        SELECT
            COALESCE(SUM(v.total), 0) AS ingresos,
            COUNT(*) AS total_ventas,
            COALESCE(SUM(
                (SELECT COALESCE(SUM(d.cantidad), 0)
                 FROM detalle_venta d
                 WHERE d.id_venta = v.id_venta)
            ), 0) AS total_productos,
            COUNT(DISTINCT v.cliente_id) AS total_clientes
        FROM ventas v
        WHERE v.estado = 'CONFIRMADA'
        """;

        if (fechaInicio != null) {
            sql += " AND v.fecha >= ?";
        }

        if (fechaFin != null) {
            sql += " AND v.fecha < ?";
        }

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException(
                        "No se pudo conectar a MySQL");
            }

            try (PreparedStatement ps
                    = conexion.prepareStatement(sql)) {

                int parametro = 1;

                if (fechaInicio != null) {
                    ps.setDate(parametro++,
                            Date.valueOf(fechaInicio));
                }

                if (fechaFin != null) {
                    ps.setDate(parametro,
                            Date.valueOf(fechaFin.plusDays(1)));
                }

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        return new Object[]{
                            rs.getBigDecimal("ingresos"),
                            rs.getLong("total_ventas"),
                            rs.getLong("total_productos"),
                            rs.getLong("total_clientes")
                        };
                    }
                }
            }
        }

        return new Object[]{
            BigDecimal.ZERO, 0L, 0L, 0L
        };
    }

    public ArrayList<Object[]> listarVentas(
            LocalDate fechaInicio,
            LocalDate fechaFin) throws SQLException {

        ArrayList<Object[]> ventas = new ArrayList<>();

        String sql = """
        SELECT v.id_venta,
               v.fecha,
               CONCAT(c.nombre, ' ', c.apellido) AS cliente,
               v.total,
               v.estado
        FROM ventas v
        INNER JOIN clientes c
            ON v.cliente_id = c.id
        WHERE 1 = 1
        """;

        if (fechaInicio != null) {
            sql += " AND v.fecha >= ?";
        }

        if (fechaFin != null) {
            sql += " AND v.fecha < ?";
        }

        sql += " ORDER BY v.fecha DESC, v.id_venta DESC";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException(
                        "No se pudo conectar a MySQL");
            }

            try (PreparedStatement ps
                    = conexion.prepareStatement(sql)) {

                int parametro = 1;

                if (fechaInicio != null) {
                    ps.setDate(parametro++,
                            Date.valueOf(fechaInicio));
                }

                if (fechaFin != null) {
                    ps.setDate(parametro,
                            Date.valueOf(fechaFin.plusDays(1)));
                }

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        ventas.add(new Object[]{
                            rs.getInt("id_venta"),
                            rs.getTimestamp("fecha"),
                            rs.getString("cliente"),
                            rs.getBigDecimal("total"),
                            rs.getString("estado")
                        });
                    }
                }
            }
        }

        return ventas;
    }

    public ArrayList<Object[]> listarDetalleVentaAdmin(
            int idVenta) throws SQLException {

        if (idVenta <= 0) {
            throw new SQLException("Venta invalida");
        }

        ArrayList<Object[]> detalles = new ArrayList<>();

        String sql = """
        SELECT referencia_producto,
               cantidad,
               precio_unitario,
               subtotal
        FROM detalle_venta
        WHERE id_venta = ?
        ORDER BY id_detalle
        """;

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException(
                        "No se pudo conectar a MySQL");
            }

            try (PreparedStatement ps
                    = conexion.prepareStatement(sql)) {

                ps.setInt(1, idVenta);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        detalles.add(new Object[]{
                            rs.getString("referencia_producto"),
                            rs.getInt("cantidad"),
                            rs.getBigDecimal("precio_unitario"),
                            rs.getBigDecimal("subtotal")
                        });
                    }
                }
            }
        }

        return detalles;
    }
}
