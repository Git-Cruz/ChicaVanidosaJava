package com.mycompany.chicavanidosajava.util;

import com.mycompany.chicavanidosajava.conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

public class CrearAdministrador {

    public static void main(String[] args) {

        String usuario = "admin";

        JPasswordField campo = new JPasswordField();

        int opcion = JOptionPane.showConfirmDialog(
                null,
                campo,
                "Ingrese la contraseña del administrador",
                JOptionPane.OK_CANCEL_OPTION);

        if (opcion != JOptionPane.OK_OPTION) {
            return;
        }

        char[] contrasena = campo.getPassword();
        campo.setText("");

        try {

            if (contrasena.length < 8) {
                JOptionPane.showMessageDialog(
                        null,
                        "La contraseña debe tener minimo 8 caracteres");
                return;
            }

            String hash =
                    SeguridadContrasena.generarHash(contrasena);

            String sql = """
                INSERT INTO usuarios
                (usuario, contrasena_hash, rol, cliente_id, activo)
                VALUES (?, ?, 'ADMIN', NULL, TRUE)
                """;

            try (Connection conexion = ConexionBD.conectar()) {

                if (conexion == null) {
                    throw new SQLException(
                            "No se pudo conectar a MySQL");
                }

                try (PreparedStatement ps =
                        conexion.prepareStatement(sql)) {

                    ps.setString(1, usuario);
                    ps.setString(2, hash);

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(
                            null,
                            "Administrador creado correctamente");
                }
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error: " + ex.getMessage());

        } finally {

            Arrays.fill(contrasena, '\0');
        }
    }
}