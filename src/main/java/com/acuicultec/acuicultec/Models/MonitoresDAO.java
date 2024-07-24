package com.acuicultec.acuicultec.Models;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import com.acuicultec.acuicultec.Classes.Constants;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MonitoresDAO implements CRUD<Monitores> {


    private MonitoresDAO(){

    }
    private static MonitoresDAO instance;

    public static MonitoresDAO getInstance(){
        if (instance == null){
            instance = new MonitoresDAO();
        }
        return instance;
    }

    @Override
    public ObservableList<Monitores> getData(String cad) {
        try(ResultSet rs = ConnectionBD.Consulta("select * from monitores")){
            ArrayList<Monitores> temp = new ArrayList<>();
            while (rs.next()){
                Monitores monitor = new Monitores();
                monitor.setIdMonitor(rs.getInt("idmonitor"));
                monitor.setIdMonitor_disp(rs.getString("idmonitor_disp"));
                monitor.setMAC(rs.getString("mac"));
                monitor.setIdentificador(rs.getInt("identificador"));
                monitor.setPanel(rs.getString("panel"));
                monitor.setBateria(rs.getString("bateria"));
                monitor.setEstado(Constants.fromString(Monitores.estadoMonitor.class, rs.getString("estado")));
                temp.add(monitor);
            }
            return FXCollections.observableArrayList(temp);
        } catch (SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public Monitores getDataById(int id){
        try(ResultSet rs = ConnectionBD.Consulta("select * from monitores where idmonitor = " + id)){
            Monitores monitor = new Monitores();
            if (rs.next()){
                monitor.setIdMonitor(rs.getInt("idmonitor"));
                monitor.setIdMonitor_disp(rs.getString("idmonitor_disp"));
                monitor.setMAC(rs.getString("mac"));
                monitor.setIdentificador(rs.getInt("identificador"));
                monitor.setPanel(rs.getString("panel"));
                monitor.setBateria(rs.getString("bateria"));
                monitor.setEstado(Constants.fromString(Monitores.estadoMonitor.class, rs.getString("estado")));
            }
            return monitor;
        } catch (SQLException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    @Override
    public Boolean insert(Monitores data) {
        return null;
    }

    @Override
    public Boolean update(Monitores data) {
        return null;
    }

    @Override
    public Boolean delete(Monitores data) {
        return null;
    }
}
