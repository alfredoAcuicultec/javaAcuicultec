package com.acuicultec.acuicultec.Models;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import com.acuicultec.acuicultec.Classes.Constants;
import javafx.beans.value.ObservableObjectValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EstanquesDAO implements CRUD<Estanques> {

    private EstanquesDAO(){

    }
    private static EstanquesDAO instance;

    public static EstanquesDAO getInstance(){
        if (instance == null) {
            instance = new EstanquesDAO();
        }
        return instance;
    }


    @Override
    public ObservableList<Estanques> getData(String cad) {
        return null;
    }

    public Estanques getDataById(int id){
        try(ResultSet rs = ConnectionBD.Consulta("select * from estanques where idestanque = " + id)){
            Estanques estanque = new Estanques();
            if(rs.next()){
                estanque.setIdEstanque(rs.getInt("idestanque"));
                estanque.setNombre(rs.getString("nombre"));
                estanque.setCapacidad(rs.getString("capacidad"));
                estanque.setEstado(Constants.fromString(Estanques.EstadoEstanque.class, rs.getString("estado")));
                estanque.setDensidad(rs.getString("densidad"));
                estanque.setIdClasificacion1(rs.getInt("idclasificacion1"));
                estanque.setIdClasificacion2(rs.getInt("idclasificacion2"));
                estanque.setIdClasificacion3(rs.getInt("idclasificacion3"));
                estanque.setIdClasificacion4(rs.getInt("idclasificacion4"));
                estanque.setIdClasificacion5(rs.getInt("idclasificacion5"));
                estanque.setTipo(Constants.fromString(Estanques.TipoEstanque.class, rs.getString("tipo")));
                estanque.setHectarea(rs.getDouble("hectarea"));
            }
            return estanque;
        }catch (SQLException e){
            System.out.printf(e.getMessage());
            return null;
        }
    }

    @Override
    public Boolean insert(Estanques data) {
        return null;
    }

    @Override
    public Boolean update(Estanques data) {
        return null;
    }

    @Override
    public Boolean delete(Estanques data) {
        return null;
    }
}
