
package com.mycompany.chicavanidosajava.conexion;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {

        System.out.println("Probando conexion con MySQL...");

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion != null && !conexion.isClosed()) {
                System.out.println(
                        "PRUEBA EXITOSA: Java esta conectado a MySQL");
            } else {
                System.out.println(
                        "ERROR: No se pudo establecer la conexion");
            }

        } catch (SQLException e) {
            System.out.println(
                    "Error: " + e.getMessage());
        }
    }
}
