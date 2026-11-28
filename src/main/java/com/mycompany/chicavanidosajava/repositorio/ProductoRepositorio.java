
package com.mycompany.chicavanidosajava.repositorio;

import com.mycompany.chicavanidosajava.conexion.ConexionBD;
import com.mycompany.chicavanidosajava.modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Repositorio de productos conectado a MySQL.
 * Permite guardar, buscar, listar, actualizar
 * y eliminar productos con sus respectivas imágenes.
 */
public class ProductoRepositorio {

    // CREATE: guardar un producto nuevo
    public boolean guardar(Producto producto) {

        String sql = "INSERT INTO productos "
                + "(referencia, nombre, talla, color, precio, stock, imagen) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement ps =
                    conexion.prepareStatement(sql)) {

                ps.setString(1, producto.getReferencia());
                ps.setString(2, producto.getNombre());
                ps.setString(3, producto.getTalla());
                ps.setString(4, producto.getColor());
                ps.setDouble(5, producto.getPrecio());
                ps.setInt(6, producto.getStock());

                // Guardar la imagen del producto
                ps.setBytes(7, producto.getImagen());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error al guardar producto: " + e.getMessage());
            return false;
        }
    }

    // READ: buscar un producto por referencia
    public Producto buscar(String referencia) {

        String sql = "SELECT * FROM productos WHERE referencia = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return null;
            }

            try (PreparedStatement ps =
                    conexion.prepareStatement(sql)) {

                ps.setString(1, referencia);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        return new Producto(
                                rs.getString("referencia"),
                                rs.getString("nombre"),
                                rs.getString("talla"),
                                rs.getString("color"),
                                rs.getDouble("precio"),
                                rs.getInt("stock"),
                                rs.getBytes("imagen")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error al buscar producto: " + e.getMessage());
        }

        return null;
    }

    // READ: listar todos los productos
    public ArrayList<Producto> listar() {

        ArrayList<Producto> productos = new ArrayList<>();

        String sql = "SELECT * FROM productos ORDER BY nombre";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return productos;
            }

            try (PreparedStatement ps =
                    conexion.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Producto producto = new Producto(
                            rs.getString("referencia"),
                            rs.getString("nombre"),
                            rs.getString("talla"),
                            rs.getString("color"),
                            rs.getDouble("precio"),
                            rs.getInt("stock"),
                            rs.getBytes("imagen")
                    );

                    productos.add(producto);
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error al listar productos: " + e.getMessage());
        }

        return productos;
    }

    // UPDATE: actualizar un producto existente
    public boolean actualizar(Producto producto) {

        String sql = "UPDATE productos SET "
                + "nombre = ?, talla = ?, color = ?, "
                + "precio = ?, stock = ?, "
                + "imagen = COALESCE(?, imagen) "
                + "WHERE referencia = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement ps =
                    conexion.prepareStatement(sql)) {

                ps.setString(1, producto.getNombre());
                ps.setString(2, producto.getTalla());
                ps.setString(3, producto.getColor());
                ps.setDouble(4, producto.getPrecio());
                ps.setInt(5, producto.getStock());

                // Actualizar o conservar la imagen existente
                ps.setBytes(6, producto.getImagen());

                ps.setString(7, producto.getReferencia());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    // DELETE: eliminar un producto
    public boolean eliminar(String referencia) {

        String sql = "DELETE FROM productos WHERE referencia = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement ps =
                    conexion.prepareStatement(sql)) {

                ps.setString(1, referencia);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }
}
