
package com.mycompany.chicavanidosajava.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/chicavanidosa";

    private static final String USUARIO = "root";

    private static final String CONTRASENA =
            System.getenv("CHICAVANIDOSA_DB_PASSWORD");

    public static Connection conectar() {

        try {
            if (CONTRASENA == null || CONTRASENA.isEmpty()) {
                System.out.println(
                        "Falta configurar CHICAVANIDOSA_DB_PASSWORD");
                return null;
            }

            Connection conexion = DriverManager.getConnection(
                    URL, USUARIO, CONTRASENA);

            System.out.println(
                    "Conexion a MySQL exitosa");

            return conexion;

        } catch (SQLException e) {

            System.out.println(
                    "Error al conectar con MySQL: "
                    + e.getMessage());

            return null;
        }
    }
}
