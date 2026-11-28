
package com.mycompany.chicavanidosajava.repositorio;

import com.mycompany.chicavanidosajava.conexion.ConexionBD;
import com.mycompany.chicavanidosajava.modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class UsuarioRepositorio {

    // Obtener conexion con MySQL
    private Connection obtenerConexion() throws SQLException {

        Connection conexion = ConexionBD.conectar();

        if (conexion == null) {
            throw new SQLException(
                    "No se pudo conectar con MySQL"
            );
        }

        return conexion;
    }

    // Registrar un usuario en MySQL
    public boolean guardar(Usuario usuario)
            throws SQLException {

        String sql = "INSERT INTO usuarios "
                + "(usuario, contrasena_hash, rol, "
                + "cliente_id, activo) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps =
                     conexion.prepareStatement(sql)) {

            ps.setString(1, usuario.getUsuario());
            ps.setString(2, usuario.getContrasenaHash());
            ps.setString(3, usuario.getRol());

            if (usuario.getClienteId() == null) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4, usuario.getClienteId());
            }

            ps.setBoolean(5, usuario.isActivo());

            return ps.executeUpdate() > 0;
        }
    }

    // Buscar un usuario por su nombre de acceso
    public Usuario buscarPorUsuario(String nombreUsuario)
            throws SQLException {

        String sql = "SELECT * FROM usuarios "
                + "WHERE usuario = ?";

        try (Connection conexion = obtenerConexion();
             PreparedStatement ps =
                     conexion.prepareStatement(sql)) {

            ps.setString(1, nombreUsuario);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Usuario usuario = new Usuario();

                    usuario.setIdUsuario(
                            rs.getInt("id_usuario"));

                    usuario.setUsuario(
                            rs.getString("usuario"));

                    usuario.setContrasenaHash(
                            rs.getString("contrasena_hash"));

                    usuario.setRol(
                            rs.getString("rol"));

                    usuario.setClienteId(
                            rs.getObject(
                                    "cliente_id",
                                    Integer.class));

                    usuario.setActivo(
                            rs.getBoolean("activo"));

                    return usuario;
                }
            }
        }

        return null;
    }
    
    public boolean actualizarContrasena(
        int idUsuario,
        String hashActual,
        String nuevoHash) throws SQLException {

    String sql = "UPDATE usuarios "
            + "SET contrasena_hash = ? "
            + "WHERE id_usuario = ? "
            + "AND contrasena_hash = ? "
            + "AND activo = TRUE";

    try (Connection conexion = obtenerConexion();
         PreparedStatement ps =
                 conexion.prepareStatement(sql)) {

        ps.setString(1, nuevoHash);
        ps.setInt(2, idUsuario);
        ps.setString(3, hashActual);

        return ps.executeUpdate() > 0;
    }
}

    // Comprobar si un nombre de usuario ya existe
    public boolean existeUsuario(String nombreUsuario)
            throws SQLException {

        return buscarPorUsuario(nombreUsuario) != null;
    }
}
