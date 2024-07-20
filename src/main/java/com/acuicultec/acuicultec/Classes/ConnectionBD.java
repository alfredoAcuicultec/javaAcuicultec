package com.acuicultec.acuicultec.Classes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionBD {


    static String jdbcUrl = "jdbc:mysql://localhost:3306/katanabd";
    static String usuario = "root";
    static String passwd = "1234";

    public static Connection getConnection(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(jdbcUrl, usuario, passwd);

        } catch (ClassNotFoundException e) {
            System.out.println("No se pudo cargar el driver de MySQL");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos");
            e.printStackTrace();
        }
        return null;
    }


}
