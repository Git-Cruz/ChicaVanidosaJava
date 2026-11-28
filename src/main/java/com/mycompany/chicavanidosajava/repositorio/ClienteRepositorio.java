
package com.mycompany.chicavanidosajava.repositorio;

import com.mycompany.chicavanidosajava.conexion.ConexionBD;
import com.mycompany.chicavanidosajava.modelo.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteRepositorio {

    // CREATE: guardar un cliente
    public boolean guardar(Cliente cliente) {

        String sql = "INSERT INTO clientes "
                + "(id, nombre, apellido, telefono, correo, direccion) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement ps =
                    conexion.prepareStatement(sql)) {

                ps.setInt(1, cliente.getId());
                ps.setString(2, cliente.getNombre());
                ps.setString(3, cliente.getApellido());
                ps.setString(4, cliente.getTelefono());
                ps.setString(5, cliente.getCorreo());
                ps.setString(6, cliente.getDireccion());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error al guardar cliente: " + e.getMessage());
            return false;
        }
    }

    // READ: buscar un cliente por ID
    public Cliente buscar(int id) {

        String sql = "SELECT * FROM clientes WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return null;
            }

            try (PreparedStatement ps =
                    conexion.prepareStatement(sql)) {

                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        return new Cliente(
                                rs.getInt("id"),
                                rs.getString("nombre"),
                                rs.getString("apellido"),
                                rs.getString("telefono"),
                                rs.getString("correo"),
                                rs.getString("direccion")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error al buscar cliente: " + e.getMessage());
        }

        return null;
    }

    // READ: listar todos los clientes
    public ArrayList<Cliente> listar() {

        ArrayList<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM clientes ORDER BY id";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return clientes;
            }

            try (PreparedStatement ps =
                    conexion.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Cliente cliente = new Cliente(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("telefono"),
                            rs.getString("correo"),
                            rs.getString("direccion")
                    );

                    clientes.add(cliente);
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error al listar clientes: " + e.getMessage());
        }

        return clientes;
    }

    // UPDATE: actualizar un cliente
    public boolean actualizar(Cliente cliente) {

        String sql = "UPDATE clientes SET "
                + "nombre = ?, apellido = ?, telefono = ?, "
                + "correo = ?, direccion = ? WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement ps =
                    conexion.prepareStatement(sql)) {

                ps.setString(1, cliente.getNombre());
                ps.setString(2, cliente.getApellido());
                ps.setString(3, cliente.getTelefono());
                ps.setString(4, cliente.getCorreo());
                ps.setString(5, cliente.getDireccion());
                ps.setInt(6, cliente.getId());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error al actualizar cliente: " + e.getMessage());
            return false;
        }
    }

    // DELETE: eliminar un cliente
    public boolean eliminar(int id) {

        String sql = "DELETE FROM clientes WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement ps =
                    conexion.prepareStatement(sql)) {

                ps.setInt(1, id);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error al eliminar cliente: " + e.getMessage());
            return false;
        }
    }
}
