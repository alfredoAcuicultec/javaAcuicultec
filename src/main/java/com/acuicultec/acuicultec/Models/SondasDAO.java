package com.acuicultec.acuicultec.Models;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
//import com.acuicultec.acuicultec.Classes.Constants;
//import io.github.palexdev.materialfx.controls.MFXTableColumn;
//import io.github.palexdev.materialfx.controls.cell.MFXTableRowCell;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
//import javafx.geometry.Pos;

import java.sql.*;
import java.util.ArrayList;

/**
 * Clase que implementa la interfaz CRUD para la gestión de datos de sondas en la base de datos.
 * Proporciona métodos para obtener datos de sondas, insertar, actualizar y eliminar registros de sondas.
 *
 */
public class SondasDAO implements CRUD<Sondas> {


    private SondasDAO(){

    }
    private static SondasDAO instance;

    public static SondasDAO getInstance(){
        if (instance == null){
            instance = new SondasDAO();
        }
        return instance;
    }


    /**
     * Obtiene una lista observable de sondas que coinciden con un identificador o dirección MAC proporcionados.
     *
     * @param cad Cadena de búsqueda para filtrar las sondas por identificador o MAC.
     * @return Lista observable de sondas que cumplen con el criterio de búsqueda.
     */
    @Override
    public ObservableList<Sondas> getData(String cad) {
        try(ResultSet rs = ConnectionBD.Consulta("select * from sondas where identificador like '%" + cad + "%' or mac like '%"+cad+"%'")){
            ArrayList<Sondas> temp = new ArrayList<>();
            while (rs.next()){
                Sondas sonda = new Sondas();
                sonda.setIdSonda(rs.getInt("idsonda"));
                sonda.setIdsonda_disp(rs.getString("idsonda_disp"));
                sonda.setMac(rs.getString("mac"));
                sonda.setNumero(rs.getString("numero"));
                sonda.setIdentificador(rs.getString("identificador"));
                sonda.setS1(rs.getInt("s1"));
                sonda.setS2(rs.getInt("s2"));
                sonda.setS3(rs.getInt("s3"));
                sonda.setS4(rs.getInt("s4"));
                sonda.setS5(rs.getInt("s5"));
                sonda.setS6(rs.getInt("s6"));
                sonda.setS7(rs.getInt("s7"));
                sonda.setS8(rs.getInt("s8"));
                sonda.setS9(rs.getInt("s9"));
                sonda.setS10(rs.getInt("s10"));
                sonda.setIdEstanque(rs.getInt("idestanque"));
                sonda.setIdMonitor(rs.getInt("idmonitor"));
                temp.add(sonda);
            }
            return FXCollections.observableArrayList(temp);
        } catch (SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Obtiene una lista de sondas asociadas a un monitor específico.
     *
     * @param id El ID del monitor para el cual se desean obtener las sondas.
     * @return Una lista de objetos Sondas que pertenecen al monitor dado.
     */
    public ArrayList<Sondas> getSondasByIdMonitor(int id) {
        try(ResultSet rs = ConnectionBD.Consulta("select * from sondas where idmonitor = "+id)){
            ArrayList<Sondas> temp = new ArrayList<>();
            while (rs.next()){
                Sondas sonda = new Sondas();
                sonda.setIdSonda(rs.getInt("idsonda"));
                sonda.setIdsonda_disp(rs.getString("idsonda_disp"));
                sonda.setMac(rs.getString("mac"));
                sonda.setNumero(rs.getString("numero"));
                sonda.setIdentificador(rs.getString("identificador"));
                sonda.setS1(rs.getInt("s1"));
                sonda.setS2(rs.getInt("s2"));
                sonda.setS3(rs.getInt("s3"));
                sonda.setS4(rs.getInt("s4"));
                sonda.setS5(rs.getInt("s5"));
                sonda.setS6(rs.getInt("s6"));
                sonda.setS7(rs.getInt("s7"));
                sonda.setS8(rs.getInt("s8"));
                sonda.setS9(rs.getInt("s9"));
                sonda.setS10(rs.getInt("s10"));
                sonda.setIdEstanque(rs.getInt("idestanque"));
                sonda.setIdMonitor(rs.getInt("idmonitor"));
                temp.add(sonda);
            }
            return temp;
        } catch (SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Obtiene los datos de una sonda basados en su ID.
     *
     * @param id El ID de la sonda a buscar en la base de datos.
     * @return La sonda encontrada con todos sus atributos o null si no se encuentra.
     */
    public Sondas getDataById(int id){
        try(ResultSet rs = ConnectionBD.Consulta("select * from sondas where idsonda = " + id)){
            Sondas monitor = new Sondas();
            if (rs.next()){
                Sondas sonda = new Sondas();
                sonda.setIdSonda(rs.getInt("idsonda"));
                sonda.setIdsonda_disp(rs.getString("idsonda_disp"));
                sonda.setMac(rs.getString("mac"));
                sonda.setNumero(rs.getString("numero"));
                sonda.setIdentificador(rs.getString("identificador"));
                sonda.setS1(rs.getInt("s1"));
                sonda.setS2(rs.getInt("s2"));
                sonda.setS3(rs.getInt("s3"));
                sonda.setS4(rs.getInt("s4"));
                sonda.setS5(rs.getInt("s5"));
                sonda.setS6(rs.getInt("s6"));
                sonda.setS7(rs.getInt("s7"));
                sonda.setS8(rs.getInt("s8"));
                sonda.setS9(rs.getInt("s9"));
                sonda.setS10(rs.getInt("s10"));
                sonda.setIdEstanque(rs.getInt("idestanque"));
                sonda.setIdMonitor(rs.getInt("idmonitor"));
            }
            return monitor;
        } catch (SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Inserta un nuevo registro de sonda en la base de datos.
     *
     * @param data Objeto de tipo Sondas que contiene los datos de la sonda a insertar.
     * @return Verdadero si la inserción fue exitosa, falso si ocurrió un error.
     */
    @Override
    public Boolean insert(Sondas data) {
        String sql = "INSERT INTO sondas(idsonda_disp, mac, numero, identificador, s1, s2, s3, s4, s5, s6, s7, s8, s9, s10, idestanque, idmonitor)" +
                " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
//        PreparedStatement ps = null;
        try {
//            ps = ConnectionBD.getConexion().prepareStatement(sql);
//            ps.setString(1, data.getIdsonda_disp());
//            ps.setString(2, data.getMac());
//            ps.setString(3, data.getNumero());
//            ps.setString(4, data.getIdentificador());
//            ps.setInt(5, data.getS1());
//            ps.setInt(6, data.getS2());
//            ps.setInt(7, data.getS3());
//            ps.setInt(8, data.getS4());
//            ps.setInt(9, data.getS5());
//            ps.setInt(10, data.getS6());
//            ps.setInt(11, data.getS7());
//            ps.setInt(12, data.getS8());
//            ps.setInt(13, data.getS9());
//            ps.setInt(14, data.getS10());
//            ps.setInt(15, data.getIdEstanque());
//            if (data.getIdMonitor() == 0)
//                ps.setNull(16, Types.INTEGER);
//            else
//                ps.setInt(16, data.getIdMonitor());
//            return ps.executeUpdate() > 0;

            return  ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql,
                    new Object[]{
                            data.getIdsonda_disp(),
                            data.getMac(),
                            data.getIdsonda_disp(),
                            data.getIdsonda_disp(),
                            data.getS1(),
                            data.getS2(),
                            data.getS3(),
                            data.getS4(),
                            data.getS5(),
                            data.getS6(),
                            data.getS7(),
                            data.getS8(),
                            data.getS9(),
                            data.getS10(),
                            data.getIdEstanque(),
                            (data.getIdMonitor() == 0 ? null : data.getIdMonitor())
                    }, true);
        }catch (SQLException e){
            System.out.println("Error insert monitores " + e.getMessage());
            return Boolean.FALSE;
        }

    }

    @Override
    public Boolean update(Sondas data) {
        return null;
    }


    /**
     * Actualiza un registro de sonda en la base de datos con la información proporcionada en el objeto 'data'.
     *
     * @param data Objeto de tipo Sondas con los datos actualizados de la sonda.
     * @return Verdadero si la actualización fue exitosa, falso si ocurrió un error.
     */

    public Boolean update(Sondas data, String newIdHex) {
        String sql = "UPDATE sondas set idsonda_disp = ?, mac = ?, numero = ?, identificador = ?, s1 = ?, s2 = ?, s3 = ?, s4 = ?, s5 = ?, s6 = ?, s7 = ?," +
                " s8 = ?, s9 = ?, s10 = ?, idestanque = ?, idmonitor = ? where idsonda_disp = ?";
//        PreparedStatement ps = null;
        try {
//            ps = ConnectionBD.getConexion().prepareStatement(sql);
//            ps.setString(1, data.getIdsonda_disp());
//            ps.setString(2, data.getMac());
//            ps.setString(3, data.getNumero());
//            ps.setString(4, data.getIdentificador());
//            ps.setInt(5, data.getS1());
//            ps.setInt(6, data.getS2());
//            ps.setInt(7, data.getS3());
//            ps.setInt(8, data.getS4());
//            ps.setInt(9, data.getS5());
//            ps.setInt(10, data.getS6());
//            ps.setInt(11, data.getS7());
//            ps.setInt(12, data.getS8());
//            ps.setInt(13, data.getS9());
//            ps.setInt(14, data.getS10());
//            ps.setInt(15, data.getIdEstanque());
//            if (data.getIdMonitor() == 0)
//                ps.setNull(16, Types.INTEGER);
//            else
//                ps.setInt(16, data.getIdMonitor());
//            ps.setInt(17, data.getIdSonda());
//            return ps.executeUpdate() > 0;

            return  ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql,
                    new Object[]{
                            newIdHex,
                            data.getMac(),
                            newIdHex,
                            data.getMac(),
                            data.getS1(),
                            data.getS2(),
                            data.getS3(),
                            data.getS4(),
                            data.getS5(),
                            data.getS6(),
                            data.getS7(),
                            data.getS8(),
                            data.getS9(),
                            data.getS10(),
                            data.getIdEstanque(),
                            (data.getIdMonitor() == 0 ? null : data.getIdMonitor()),
                            data.getIdsonda_disp()
                    }, true);
        }catch (SQLException e){
            System.out.println("Error update sondas " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un registro de sonda en la base de datos según el ID de sonda proporcionado.
     *
     * @param data Objeto de tipo Sondas que contiene el ID de la sonda a eliminar.
     * @return Verdadero si la eliminación fue exitosa, falso si ocurrió un error.
     */
    @Override
    public Boolean delete(Sondas data) {
        String sql = "DELETE FROM sondas WHERE idsonda_disp = ?";
//        PreparedStatement ps = null;
        try {
//            ps = ConnectionBD.getConexion().prepareStatement(sql);
//            ps.setInt(1, data.getIdSonda());
//            return ps.executeUpdate() > 0;
            return  ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql,
                    new Object[]{
                            data.getIdsonda_disp()
                    }, true);
        }catch (SQLException e){
            System.out.println("Error delete sonda " + e.getMessage());
            return false;
        }
    }
}
