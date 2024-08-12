package com.acuicultec.acuicultec.Classes;
import java.sql.*;
import java.util.Properties;

import static javax.swing.JOptionPane.showMessageDialog;
/**
 * Representa una clase para gestionar la conexión a la base de datos.
 * Proporciona métodos para establecer una conexión, recuperar la conexión y ejecutar consultas.
 */
public class ConnectionBD {

    private static Connection conexion;

    public static Connection getConexion(){
        if (conexion == null){
            conexion = getConnection();
        }
        return conexion;
    }
    public static Connection getConexion(String user, String passwd){
        if (conexion == null){
            conexion = getConnection(user, passwd);
        }
        return conexion;
    }

    /**
     * Obtener conexion a la BD con informacion la informacion por defecto (localhost, root, 1234, 3306)
     * @return conexion a la BD
     */
    private static Connection getConnection(){

        try {
            Properties props = Constants.getProperties();
            var host = props.getProperty("database.host", "localhost");
            var user = props.getProperty("database.username", "root");
            var passwd = props.getProperty("database.password", "1234");
            var port = props.getProperty("database.port", "3306");

            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection("jdbc:mysql://" + host + ":" + port + "/katanabd" , user, passwd);

        } catch (ClassNotFoundException e) {
            System.out.println("No se pudo cargar el driver de MySQL");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos");
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Obtener la conexion a la BD con usuario y password personalizados
     * @param user usuario para iniciar sesion en la BD
     * @param passwd contraseña para iniciar sesion en la BD
     * @return conexion a la BD
     */
    private static Connection getConnection(String user, String passwd){
        try {
            Properties props = Constants.getProperties();
            var host = props.getProperty("database.host", "localhost");
            var port = props.getProperty("database.port", "3306");
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection("jdbc:mysql://" + host + ":" + port + "/katanabd" , user, passwd);
        } catch (ClassNotFoundException e) {
            System.out.println("No se pudo cargar el driver de MySQL");
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos");
        }
        return null;
    }

    /**
     * Realizar consultas que involucre la obtencion de informacion<code>ResultSet</code>
     * @param consulta cadena SQL a ejecutar
     * @return lista de registros obtenidos de la BD
     */
    public static ResultSet Consulta(String consulta) {
        ResultSet rs = null;
        try {
            PreparedStatement ps = getConexion().prepareStatement(consulta);
            rs = ps.executeQuery();
        } catch (SQLException ex) {
            showMessageDialog(null, "Error, " + ex.getMessage());
        }
        return rs;
    }


}
