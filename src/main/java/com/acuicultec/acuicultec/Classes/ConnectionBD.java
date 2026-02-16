package com.acuicultec.acuicultec.Classes;
//import com.acuicultec.acuicultec.Controllers.DashboardController;
import javafx.geometry.Pos;
//mport lombok.Getter;
//mport org.controlsfx.control.Notifications;
//mport com.acuicultec.acuicultec.Classes.Constants;
//mport java.math.BigDecimal;
import java.sql.*;
import java.util.*;

import static javax.swing.JOptionPane.showMessageDialog;
/**
 * Representa una clase para gestionar la conexión a la base de datos.
 * Proporciona métodos para establecer una conexión, recuperar la conexión y ejecutar consultas.
 */
public class ConnectionBD {


    private static Connection conexion;

    private static Connection conexionCloud;

    public static Connection getConexion(String user, String passwd){
        if (conexion == null){
            conexion = getConnection(user, passwd);
        }
        return conexion;
    }
    public static Connection getConexion(){
        if (conexion == null){
            conexion = getConnection("", "");
        }
        return conexion;
    }

    public static Connection getConexionCloud() {
        try {
            if (Constants.isOnlyLocal())
                return null;
            if (conexionCloud == null || !conexionCloud.isValid(2)){
                conexionCloud = getConnectionCloud();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        if (conexionCloud == null)
            Constants.generarNotificacion("Problema con conexion remota",
                    "No se pudo establecer conexion al servidor remoto\nPresioname si deseas hacer solo cambios en local", 5, event -> {
                        Constants.setOnlyLocal(true);
                    }).showError();
        return conexionCloud;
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
            user = user.isBlank() ? props.getProperty("database.username", "root") : user;
            passwd = passwd.isBlank() ? props.getProperty("database.password", "1234") : passwd;
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conexion = DriverManager.getConnection("jdbc:mysql://" + host + ":" + port + "/katanabd" , user, passwd);

            conexion.setAutoCommit(false);
            return conexion;
        } catch (ClassNotFoundException e) {
            System.out.println("No se pudo cargar el driver de MySQL");
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos");
        }
        return null;
    }

    private static Connection getConnectionCloud(){
        try(ResultSet rs = Consulta("SELECT * from acceso where codigobd is not null")) {
            if(!rs.next()){
                Constants.generarNotificacion("Advertencia", "Base de datos web no registrada", null,
                        5, Pos.BOTTOM_RIGHT, cadena -> System.out.println("OK")).showWarning();
                return null;
            }
            String nombre = rs.getString("codigobd");
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conexion = DriverManager.getConnection("jdbc:mysql://40.76.137.147:3306/acuicul1_sqbd_ktn_" + nombre , "SAC-ACUICULTEC", "Acuicultec03.");
            conexion.setAutoCommit(false);
            return conexion;
        } catch (ClassNotFoundException e) {
            System.out.println("No se pudo cargar el driver de MySQL");
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos, " + e.getMessage());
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

    public static boolean executeUpdate(Connection[] connections, String sql, Object[] parameters, boolean autoCommit) throws SQLException {
        if (Constants.isOnlyLocal()){
            System.out.println("Solo local");
            connections = new Connection[]{connections[0]};
        }

        if (!Arrays.stream(connections).allMatch(Objects::nonNull)) {
            Connection[] finalConnections = connections;
            Constants.generarNotificacion("Conexion a BD WEB", "No se pudo establecer conexion con la base de datos web" +
                    "\nPresioname para reintentarlo", 6, ed -> {
                finalConnections[1] = getConnectionCloud();
                try {
                    executeUpdate(finalConnections, sql, parameters, autoCommit);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            });
            return false;
        }
        int okResult = 0;
        for (int i = 0; i < connections.length; i++){
            try (PreparedStatement preparedStatement = connections[i].prepareStatement(sql)) {
                for (int j = 0; j < parameters.length; j++) {
                    preparedStatement.setObject(j + 1, parameters[j]);
                }
                if (preparedStatement.executeUpdate() > 0)
                    okResult++;

               if (connections.length == 1 && okResult == 1) { // solo local
                    String query = preparedStatement.toString();
                    String cleanedQuery = query.substring(query.indexOf(": ") + 2);
                    Log.getInstance().write(cleanedQuery);
                    System.out.println("Log actualizado");
                    if (autoCommit)
                        connections[0].commit();
                    return true;
                } else if (i == 1 && okResult == 2){
                   System.out.println("Ok, commit");
                   if (autoCommit) {
                       connections[0].commit();
                       connections[1].commit();
                   }
                   return true;

                } else if (i == 1 && okResult != 2) {
                   Constants.generarNotificacion("Conflicto", "No se pudo realizar la accion en la web y a la vez en local.\nintentelo de nuevo o hagalo manualmente..", 6).showWarning();
                   connections[0].rollback();
                   connections[1].rollback();
                   System.out.println("Transacción fallida, se realizó rollback en ambas bases de datos");
                   return false;
               }
            } catch (SQLException e) {
                try {
                    // Si ocurre una excepción, se hace rollback en ambas conexiones
                    connections[0].rollback();
                    if (connections.length == 2)
                        connections[1].rollback();
                    System.out.println("Transacción fallida, se realizó rollback en ambas bases de datos, " + e.getMessage());
                } catch (SQLException rollbackEx) {
                    System.out.println("Rollback Exception: " + e.getMessage());
                    rollbackEx.printStackTrace();
                }
                return false;
            }

        }
        return true;
    } // fin executeUpdate

}
