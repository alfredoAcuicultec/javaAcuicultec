package com.acuicultec.acuicultec.Models;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import javafx.collections.ObservableList;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ClasificacionDAO implements CRUD<Clasificacion> {

    private ClasificacionDAO(){
    }
    private static ClasificacionDAO instance;

    public static ClasificacionDAO getInstance(){
        if (instance == null)
            instance = new ClasificacionDAO();
        return instance;
    }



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
//
//    public ArrayList<Clasificacion>[] getClasificaciones(){ //ponerlo en arreglo int[]
//        ArrayList<Clasificacion>[] lista = new ArrayList[5];
//        for (int i = 4; i >= 0 ; i--) {
//            lista[i] =  getClasificacion(i + 1, true);
//        }
//
//        return lista;
//    }
//
//
//    public Clasificacion getDataByClasificacion(String cad, boolean recursive) {
//        int[] elements = Arrays.stream(cad.split("\\.")).mapToInt(Integer::parseInt).toArray();
//        Clasificacion clasificacion = new Clasificacion();
//        try(ResultSet rs = ConnectionBD.Consulta( "SELECT * FROM CLASIFICACION" + elements.length + " WHERE idclasificacion" + elements.length + " = " + elements[elements.length - 1])){
//
//            if(rs.next()){
//                clasificacion.setIdClasificacion(rs.getInt(1));
//                clasificacion.setNombre(rs.getString(2));
//                clasificacion.setActivo(rs.getInt(3) == 1);
//                clasificacion.setIdPadre(rs.getMetaData().getColumnCount() == 4 ? rs.getInt(4) : 0 );
//                if (recursive) {
//                    clasificacion.setParent(rs.getMetaData().getColumnCount() == 4 ? getDataByClasificacion(
//                            cad.substring(0, cad.length() - 2), true
//                    ) : null);
//                }
//
//            }
//        } catch (SQLException e){
//            System.out.println(e.getMessage());
//        }
//        return clasificacion;
//    }
//    public Clasificacion getDataByClasificacion(int numClasi, int id, boolean recursive) {
//        Clasificacion clasificacion = new Clasificacion();
//        try(ResultSet rs = ConnectionBD.Consulta( "SELECT * FROM CLASIFICACION" + numClasi + " WHERE idclasificacion" + numClasi + " = " + id )){
//            if(rs.next()){
//                clasificacion.setIdClasificacion(rs.getInt(1));
//                clasificacion.setNombre(rs.getString(2));
//                clasificacion.setActivo(rs.getInt(3) == 1);
//                clasificacion.setIdPadre(rs.getMetaData().getColumnCount() == 4 ? rs.getInt(4) : 0 );
//                if (recursive && rs.getMetaData().getColumnCount() == 4) {
//                    clasificacion.setParent(getDataByClasificacion(numClasi - 1,
//                            rs.getInt(4), true
//                    ));
//                }
//
//            }
//        } catch (SQLException e){
//            System.out.println(e.getMessage());
//        }
//        return clasificacion;
//    }
//    public ArrayList<Clasificacion> getDataByParentClasificacion(int numClasi, int id, boolean recursive) {
//        ArrayList<Clasificacion> lista = new ArrayList<>();
//        if ((numClasi -1) <= 0) return lista;
//        try(ResultSet rs = ConnectionBD.Consulta( "SELECT * FROM CLASIFICACION" + numClasi + " WHERE idclasificacion" + (numClasi - 1) + " = " + id )){
//            while(rs.next()){
//                Clasificacion clasificacion = new Clasificacion();
//                clasificacion.setIdClasificacion(rs.getInt(1));
//                clasificacion.setNombre(rs.getString(2));
//                clasificacion.setActivo(rs.getInt(3) == 1);
//                clasificacion.setIdPadre(rs.getMetaData().getColumnCount() == 4 ? rs.getInt(4) : 0 );
//                if (recursive) {
//                    clasificacion.setHijo(getDataByParentClasificacion(numClasi + 1,
//                            rs.getInt(1), true
//                    ));
//                }
//                lista.add(clasificacion);
//            }
//        } catch (SQLException e){
//            System.out.println(e.getMessage());
//        }
//        return lista;
//    }

    public void insert(String cad){
        int[] elements = Arrays.stream(cad.split("\\.")).mapToInt(Integer::parseInt).toArray();

    }


    @Override
    public ObservableList<Clasificacion> getData(String cad) {
        return null;
    }

    @Override
    public Boolean insert(Clasificacion data) {
        String sql = data.getIdPadre() == 0 ? "INSERT INTO clasificacion?(nombre, activo) values(?,?)" : "INSERT INTO clasificacion?(nombre, activo, idclasificacion?) values(?,?,?)";
        PreparedStatement preparedStatement = null;
        try {
            preparedStatement = ConnectionBD.getConexion().prepareStatement(sql);
            preparedStatement.setInt(1, data.getIdTabla());

            if (data.getIdPadre() != 0){
                preparedStatement.setInt(2, data.getIdTabla() - 1);
                preparedStatement.setString(3, data.getNombre());
                preparedStatement.setInt(4, data.isActivo() ? 1 : 0);
                preparedStatement.setInt(5, data.getIdPadre());
            }else{
                preparedStatement.setString(2, data.getNombre());
                preparedStatement.setInt(3, data.isActivo() ? 1 : 0);
            }
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar clasificacion, " + e.getMessage());
            return false;
        }
    }

    @Override
    public Boolean update(Clasificacion data) {
        String sql =  "UPDATE clasificacion? set nombre = ?, activo = ? WHERE idclasificacion? = ?";
        PreparedStatement preparedStatement = null;
        try {
            preparedStatement = ConnectionBD.getConexion().prepareStatement(sql);
            preparedStatement.setInt(1, data.getIdTabla());
            preparedStatement.setString(2, data.getNombre());
            preparedStatement.setInt(3, data.isActivo() ? 1 : 0);
            preparedStatement.setInt(4, data.getIdTabla());
            preparedStatement.setInt(5, data.getIdClasificacion());

            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar clasificacion, " + e.getMessage());
            return false;
        }
    }

    @Override
    public Boolean delete(Clasificacion data) {
        String sql = "DELETE FROM clasificacion? where idclasificacion? = ?";
        PreparedStatement preparedStatement = null;
        try {
            preparedStatement = ConnectionBD.getConexion().prepareStatement(sql);
            preparedStatement.setInt(1, data.getIdTabla());
            preparedStatement.setInt(2, data.getIdTabla());
            preparedStatement.setInt(3, data.getIdClasificacion());
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar clasificacion, " + e.getMessage());
            return false;
        }
    }
}
