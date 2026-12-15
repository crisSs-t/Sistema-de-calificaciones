package com.cesur.gestionalumnos;

import java.sql.Connection;
import java.sql.SQLException;

import com.cesur.gestionalumnos.config.DatabaseConfig;

public class TestConexion {
    public static void main(String[] args) {

        try (Connection config = DatabaseConfig.getConnection()) {
            boolean con = config.isValid(5);

            if (config != null & con == true) {
                System.out.println("Connexión válida");
            } else {
                System.out.println("Conexión no valida");
            }  

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
