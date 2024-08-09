package com.acuicultec.acuicultec.Models;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import com.acuicultec.acuicultec.Classes.Constants;
import io.github.palexdev.materialfx.controls.MFXTableColumn;
import io.github.palexdev.materialfx.controls.cell.MFXTableRowCell;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;

import java.sql.*;
import java.util.ArrayList;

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
    @Override
    public Boolean insert(Sondas data) {
        String sql = "INSERT INTO sondas(idsonda_disp, mac, numero, identificador, s1, s2, s3, s4, s5, s6, s7, s8, s9, s10, idestanque, idmonitor)" +
                " values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        PreparedStatement ps = null;
        try {
            ps = ConnectionBD.getConexion().prepareStatement(sql);
            ps.setString(1, data.getIdsonda_disp());
            ps.setString(2, data.getMac());
            ps.setString(3, data.getNumero());
            ps.setString(4, data.getIdentificador());
            ps.setInt(5, data.getS1());
            ps.setInt(6, data.getS2());
            ps.setInt(7, data.getS3());
            ps.setInt(8, data.getS4());
            ps.setInt(9, data.getS5());
            ps.setInt(10, data.getS6());
            ps.setInt(11, data.getS7());
            ps.setInt(12, data.getS8());
            ps.setInt(13, data.getS9());
            ps.setInt(14, data.getS10());
            ps.setInt(15, data.getIdEstanque());
            if (data.getIdMonitor() == 0)
                ps.setNull(16, Types.INTEGER);
            else
                ps.setInt(16, data.getIdMonitor());
            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println("Error insert monitores " + e.getMessage());
            return Boolean.FALSE;
        }

    }

    @Override
    public Boolean update(Sondas data) {
        String sql = "UPDATE sondas set idsonda_disp = ?, mac = ?, numero = ?, identificador = ?, s1 = ?, s2 = ?, s3 = ?, s4 = ?, s5 = ?, s6 = ?, s7 = ?," +
                " s8 = ?, s9 = ?, s10 = ?, idestanque = ?, idmonitor = ? where idsonda = ?";
        PreparedStatement ps = null;
        try {
            ps = ConnectionBD.getConexion().prepareStatement(sql);
            ps.setString(1, data.getIdsonda_disp());
            ps.setString(2, data.getMac());
            ps.setString(3, data.getNumero());
            ps.setString(4, data.getIdentificador());
            ps.setInt(5, data.getS1());
            ps.setInt(6, data.getS2());
            ps.setInt(7, data.getS3());
            ps.setInt(8, data.getS4());
            ps.setInt(9, data.getS5());
            ps.setInt(10, data.getS6());
            ps.setInt(11, data.getS7());
            ps.setInt(12, data.getS8());
            ps.setInt(13, data.getS9());
            ps.setInt(14, data.getS10());
            ps.setInt(15, data.getIdEstanque());
            if (data.getIdMonitor() == 0)
                ps.setNull(16, Types.INTEGER);
            else
                ps.setInt(16, data.getIdMonitor());
            ps.setInt(17, data.getIdSonda());
            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println("Error update sondas " + e.getMessage());
            return false;
        }
    }

    @Override
    public Boolean delete(Sondas data) {
        String sql = "DELETE FROM sondas WHERE idsonda = ?";
        PreparedStatement ps = null;
        try {
            ps = ConnectionBD.getConexion().prepareStatement(sql);
            ps.setInt(1, data.getIdSonda());
            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println("Error delete sonda " + e.getMessage());
            return false;
        }
    }
}
