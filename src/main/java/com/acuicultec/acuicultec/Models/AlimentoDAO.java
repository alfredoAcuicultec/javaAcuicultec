package com.acuicultec.acuicultec.Models;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AlimentoDAO implements CRUD<Alimento>{

    private AlimentoDAO(){

    }

    private static AlimentoDAO instance;

    public static AlimentoDAO getInstance(){
        if (instance == null)
            instance = new AlimentoDAO();
        return instance;
    }


    @Override
    public ObservableList<Alimento> getData(String cad) {
        return null;
    }

    public Alimento getLastAlimento() {
        try(ResultSet rs = ConnectionBD.Consulta("SELECT * FROM alimento ORDER BY idAlimento DESC LIMIT 1")) {
           Alimento alimento = new Alimento();
           if (rs.next()){
              alimento.setIdAlimento(rs.getInt("idAlimento"));
              alimento.setCantidad_total(rs.getString("cantidad_total"));
              alimento.setIdMarcas_alimento(rs.getInt("idmarcas_alimento"));
           }
           return alimento;
        }catch (SQLException e){
            System.out.println("Error getLastAlimento alimento " + e.getMessage());
            return null;
        }
    }


    @Override
    public Boolean insert(Alimento data) {
        String sql = "INSERT INTO alimento(cantidad_total, idmarcas_alimento) values(?,?)";
        try {
            return ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql,
                    new Object[]{
                            data.getCantidad_total(),
                            (data.getIdMarcas_alimento() == 0 ? null : data.getIdMarcas_alimento())
                    }, true
            );
        }catch (SQLException e){
            System.out.println("Error insert alimento " + e.getMessage());
            return null;
        }
    }

    @Override
    public Boolean update(Alimento data) {
        return null;
    }

    @Override
    public Boolean delete(Alimento data) {
        String sql = "DELETE FROM alimento WHERE idalimento = ?";
        try {
            System.out.println("ID ALIMENTO = " + data.getIdAlimento());
            return ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql,
                    new Object[]{
                            data.getIdAlimento(),
                    }, true
            );
        }catch (SQLException e){
            System.out.println("Error delete alimento " + e.getMessage());
            return null;
        }
    }
}
