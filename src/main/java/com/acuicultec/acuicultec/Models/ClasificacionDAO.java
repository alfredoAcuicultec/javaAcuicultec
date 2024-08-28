package com.acuicultec.acuicultec.Models;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * La clase `ClasificacionDAO` implementa la interfaz `CRUD` para gestionar las operaciones de la entidad `Clasificacion` en la base de datos.
 * Esta clase sigue el patrón Singleton para asegurar que solo exista una instancia de `ClasificacionDAO`.
 */
public class ClasificacionDAO implements CRUD<Clasificacion> {

    private ClasificacionDAO(){
    }
    private static ClasificacionDAO instance;

    public static ClasificacionDAO getInstance(){
        if (instance == null)
            instance = new ClasificacionDAO();
        return instance;
    }

    /**
     * Obtiene el padre de una clasificación específica.
     *
     * @param cla     Identificador de la tabla de clasificación.
     * @param idPadre Identificador del padre.
     * @return La instancia de `Clasificacion` que representa al padre.
     */
    public Clasificacion getPadre(int cla, int idPadre){
        Clasificacion clasificacion = new Clasificacion();
        try(ResultSet rs = ConnectionBD.Consulta( "SELECT * FROM CLASIFICACION" + cla + "where idclasificacion" + cla + " = " + idPadre)){
            if(rs.next()){
                clasificacion.setIdClasificacion(rs.getInt(1));
                clasificacion.setNombre(rs.getString(2));
                clasificacion.setActivo(rs.getInt(3) == 1);
                clasificacion.setIdPadre(rs.getMetaData().getColumnCount() == 4 ? rs.getInt(4) : 0);
                clasificacion.setIdTabla(cla);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return clasificacion;
    }

    /**
     * Obtiene los hijos de una clasificación específica.
     *
     * @param cla     Identificador de la tabla de clasificación.
     * @param idPadre Identificador del padre.
     * @param padre   Instancia de `Clasificacion` que representa al padre.
     * @return Lista de instancias de `Clasificacion` que representan a los hijos.
     */
    public ArrayList<Clasificacion> getHijos(int cla, int idPadre, Clasificacion padre){
        ArrayList<Clasificacion> lista = new ArrayList<>();
        try(ResultSet rs = ConnectionBD.Consulta( "SELECT * FROM CLASIFICACION" + cla + " where idclasificacion" + (cla - 1) + " = " + idPadre)){
            while(rs.next()){
                Clasificacion clasificacion = new Clasificacion();
                clasificacion.setIdClasificacion(rs.getInt(1));
                clasificacion.setNombre(rs.getString(2));
                clasificacion.setActivo(rs.getInt(3) == 1);
                clasificacion.setIdPadre(rs.getMetaData().getColumnCount() == 4 ? rs.getInt(4) : 0);
                clasificacion.setPadre(padre);
                clasificacion.setIdTabla(cla);
                if (rs.getMetaData().getColumnCount() == 4 && cla + 1 <= 5)
                    clasificacion.setHijos(getHijos(cla + 1,rs.getInt(1), clasificacion));
                lista.add(clasificacion);
            }
            for (Clasificacion c : lista){
                ArrayList<Clasificacion> hermanos = new ArrayList<>(lista);
                hermanos.remove(c);
                c.setHermanos(hermanos);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return lista;
    }

    /**
     * Obtiene todas las clasificaciones de una tabla específica.
     *
     * @param cla Identificador de la tabla de clasificación.
     * @return Lista de instancias de `Clasificacion` que representan las clasificaciones.
     */
    public ArrayList<Clasificacion> getClasificacion(int cla){

        ArrayList<Clasificacion> lista = new ArrayList<>();
        try(ResultSet rs = ConnectionBD.Consulta( "SELECT * FROM CLASIFICACION" + cla)){
            while(rs.next()){
                Clasificacion clasificacion = new Clasificacion();
                clasificacion.setIdClasificacion(rs.getInt(1));
                clasificacion.setNombre(rs.getString(2));
                clasificacion.setActivo(rs.getInt(3) == 1);
                int idPadre = rs.getMetaData().getColumnCount() == 4 ? rs.getInt(4) : 0;
                clasificacion.setIdPadre(idPadre);
                clasificacion.setIdTabla(cla);
                if (idPadre != 0)
                    clasificacion.setPadre(getPadre(cla - 1, idPadre));
                clasificacion.setHijos(getHijos(cla + 1,rs.getInt(1), clasificacion));

                lista.add(clasificacion);
            }
            for (Clasificacion c : lista){
                ArrayList<Clasificacion> hermanos = new ArrayList<>(lista);
                hermanos.remove(c);
                c.setHermanos(hermanos);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
       return lista;
    }


    @Override
    public ObservableList<Clasificacion> getData(String cad) {
        return null;
    }

    /**
     *  Inserta una nueva clasificación en la tabla clasificacion .
     * @param data Clasificacion a insertar
     * @return retorna true si se inserta correctamente.
     */
    @Override
    public Boolean insert(Clasificacion data) {
        String sql = data.getIdPadre() == 0 ? "INSERT INTO clasificacion?(nombre, activo) values(?,?)" : "INSERT INTO clasificacion?(nombre, activo, idclasificacion?) values(?,?,?)";
//        PreparedStatement preparedStatement = null;
        try {
//            preparedStatement = ConnectionBD.getConexion().prepareStatement(sql);
//            preparedStatement.setInt(1, data.getIdTabla());
//
//            if (data.getIdPadre() != 0){
//                preparedStatement.setInt(2, data.getIdTabla() - 1);
//                preparedStatement.setString(3, data.getNombre());
//                preparedStatement.setInt(4, data.isActivo() ? 1 : 0);
//                preparedStatement.setInt(5, data.getIdPadre());
//            }else{
//                preparedStatement.setString(2, data.getNombre());
//                preparedStatement.setInt(3, data.isActivo() ? 1 : 0);
//            }
//            return preparedStatement.executeUpdate() > 0;
            Object[] info = new Object[]{
                    data.getIdTabla(),
                    data.getNombre(),
                    (data.isActivo() ? 1 : 0),
            };
            if (data.getIdPadre() != 0){
                info = new Object[]{
                        data.getIdTabla(),
                        data.getIdTabla() -1,
                        data.getNombre(),
                        (data.isActivo() ? 1 : 0),
                        data.getIdPadre()
                };
            }

            return  ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql, info, true);
        } catch (SQLException e) {
            System.out.println("Error al insertar clasificacion, " + e.getMessage());
            return false;
        }
    }

    /**
     * Actualiza la informacion de una clasificacion
     * @param data Informacion a actualizar
     * @return retorna true si se modifica correctamente
     */
    @Override
    public Boolean update(Clasificacion data) {
        String sql =  "UPDATE clasificacion? set nombre = ?, activo = ? WHERE idclasificacion? = ?";
//        PreparedStatement preparedStatement = null;
        try {
//            preparedStatement = ConnectionBD.getConexion().prepareStatement(sql);
//            preparedStatement.setInt(1, data.getIdTabla());
//            preparedStatement.setString(2, data.getNombre());
//            preparedStatement.setInt(3, data.isActivo() ? 1 : 0);
//            preparedStatement.setInt(4, data.getIdTabla());
//            preparedStatement.setInt(5, data.getIdClasificacion());
//
//            return preparedStatement.executeUpdate() > 0;
            return  ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql,
                    new Object[]{
                            data.getIdTabla(),
                            data.getNombre(),
                            data.isActivo(),
                            (data.isActivo() ? 1 : 0),
                            data.getIdTabla(),
                            data.getIdClasificacion()
                    }, true);
        } catch (SQLException e) {
            System.out.println("Error al actualizar clasificacion, " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina una clasificacion
     * @param data Clasificacion a eliminar
     * @return retorna true si se elimina correctamente.
     */
    @Override
    public Boolean delete(Clasificacion data) {
        String sql = "DELETE FROM clasificacion? where idclasificacion? = ?";
//        PreparedStatement preparedStatement = null;
        try {
//            preparedStatement = ConnectionBD.getConexion().prepareStatement(sql);
//            preparedStatement.setInt(1, data.getIdTabla());
//            preparedStatement.setInt(2, data.getIdTabla());
//            preparedStatement.setInt(3, data.getIdClasificacion());
//            return preparedStatement.executeUpdate() > 0;

            return  ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql,
                    new Object[]{
                           data.getIdTabla(),
                           data.getIdTabla(),
                            data.getIdClasificacion()
                    }, true);
        } catch (SQLException e) {
            System.out.println("Error al eliminar clasificacion, " + e.getMessage());
            return false;
        }
    }
}
