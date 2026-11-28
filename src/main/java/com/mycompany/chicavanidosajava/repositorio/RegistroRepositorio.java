
package com.mycompany.chicavanidosajava.repositorio;

import com.mycompany.chicavanidosajava.conexion.ConexionBD;
import com.mycompany.chicavanidosajava.modelo.Cliente;
import com.mycompany.chicavanidosajava.modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RegistroRepositorio {

    public boolean registrar(Cliente cliente, Usuario usuario)
            throws SQLException {

        String sqlCliente = "INSERT INTO clientes "
                + "(id, nombre, apellido, telefono, correo, direccion) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        String sqlUsuario = "INSERT INTO usuarios "
                + "(usuario, contrasena_hash, rol, cliente_id, activo) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                throw new SQLException(
                        "No se pudo conectar con MySQL"
                );
            }

            // Iniciar transaccion
            conexion.setAutoCommit(false);

            try {

                // Guardar datos personales del cliente
                try (PreparedStatement psCliente =
                        conexion.prepareStatement(sqlCliente)) {

                    psCliente.setInt(1, cliente.getId());
                    psCliente.setString(2, cliente.getNombre());
                    psCliente.setString(3, cliente.getApellido());
                    psCliente.setString(4, cliente.getTelefono());
                    psCliente.setString(5, cliente.getCorreo());
                    psCliente.setString(6, cliente.getDireccion());

                    if (psCliente.executeUpdate() != 1) {
                        throw new SQLException(
                                "No se pudo guardar el cliente"
                        );
                    }
                }

                // Guardar cuenta del usuario
                try (PreparedStatement psUsuario =
                        conexion.prepareStatement(sqlUsuario)) {

                    psUsuario.setString(1, usuario.getUsuario());
                    psUsuario.setString(2, usuario.getContrasenaHash());
                    psUsuario.setString(3, "CLIENTE");
                    psUsuario.setInt(4, cliente.getId());
                    psUsuario.setBoolean(5, true);

                    if (psUsuario.executeUpdate() != 1) {
                        throw new SQLException(
                                "No se pudo guardar el usuario"
                        );
                    }
                }

                // Confirmar ambos registros
                conexion.commit();

                return true;

            } catch (SQLException | RuntimeException e) {

                // Cancelar toda la operacion
                conexion.rollback();

                throw e;
            }
        }
    }
}
