package com.cesur.gestionalumnos.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

    private static final String connectionURL = "jdbc:postgresql://localhost:5432/gestion_alumnos";
    private static final String user = "dam";
    private static final String password = "dam123";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(connectionURL,user,password);
    }

}