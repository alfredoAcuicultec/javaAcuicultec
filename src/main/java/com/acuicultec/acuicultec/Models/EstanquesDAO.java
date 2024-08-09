package com.acuicultec.acuicultec.Models;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import com.acuicultec.acuicultec.Classes.Constants;
import javafx.beans.value.ObservableObjectValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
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
        try(ResultSet rs = ConnectionBD.Consulta("select * from estanques where nombre like '%"+cad+"%'")){
            ArrayList<Estanques> temp = new ArrayList<>();
            while(rs.next()){
                Estanques estanque = new Estanques();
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
                temp.add(estanque);
            }
            return FXCollections.observableArrayList(temp);
        }catch (SQLException e){
            System.out.printf("Error GetData Estanques, " + e.getMessage());
            return null;
        }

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
            System.out.println(e.getMessage());
            return null;
        }
    }
    public ArrayList<Estanques> getEstanquesByClasficacion(int idTabla, int idClasficacion){
        try(ResultSet rs = ConnectionBD.Consulta("select * from estanques where idclasificacion" + idTabla +" = "+idClasficacion)){
            ArrayList<Estanques> lista = new ArrayList<>();

            while(rs.next()){
                Estanques estanque = new Estanques();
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
                lista.add(estanque);
            }
            return lista;
        }catch (SQLException e){
            System.out.println(e.getMessage());
            return null;
        }
    }




    @Override
    public Boolean insert(Estanques data) {
        String sql = "INSERT INTO ESTANQUES(nombre, capacidad, estado, densidad, idclasificacion1," +
                " idclasificacion2, idclasificacion3, idclasificacion4, idclasificacion5, tipo, hectarea) values(?,?,?,?,?,?,?,?,?,?,?)";
        PreparedStatement ps = null;
        System.out.println(data.getIdClasificacion1() + " > " + data.getIdClasificacion2() + " > " + data.getIdClasificacion3() + " > " + data.getIdClasificacion4() );
        try{
            ps = ConnectionBD.getConexion().prepareStatement(sql);
            ps.setString(1, data.getNombre());
            ps.setString(2, data.getCapacidad());
            ps.setString(3, data.getEstado().name() );
            ps.setString(4, data.getDensidad());
            ps.setInt(5, data.getIdClasificacion1());
            if (data.getIdClasificacion2() == 0)
                ps.setNull(6, Types.INTEGER);
            else
                ps.setInt(6, data.getIdClasificacion2());
            if(data.getIdClasificacion3() == 0)
                ps.setNull(7, Types.INTEGER);
            else
                ps.setInt(7, data.getIdClasificacion3());
            if(data.getIdClasificacion4() == 0)
                ps.setNull(8, Types.INTEGER);
            else
                ps.setInt(8, data.getIdClasificacion4());
            if(data.getIdClasificacion5() == 0)
                ps.setNull(9, Types.INTEGER);
            else
                ps.setInt(9, data.getIdClasificacion5());
            ps.setString(10, data.getTipo().name());
            ps.setDouble(11, data.getHectarea());
            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.printf("Error insert Estanques, " + e.getMessage());
            return false;
        }
    }

    @Override
    public Boolean update(Estanques data) {
        String sql = "UPDATE ESTANQUES SET nombre = ?, capacidad = ?, estado = ?, densidad = ?, idclasificacion1 = ?," +
                " idclasificacion2 = ?, idclasificacion3 = ?, idclasificacion4 = ?, idclasificacion5 = ?, tipo = ?, hectarea = ? where idestanque = ?";
        PreparedStatement ps = null;
        try{
            ps = ConnectionBD.getConexion().prepareStatement(sql);
            ps.setString(1, data.getNombre());
            ps.setString(2, data.getCapacidad());
            ps.setString(3, data.getEstado().name() );
            ps.setString(4, data.getDensidad());
            ps.setInt(5, data.getIdClasificacion1());
            if (data.getIdClasificacion2() == 0)
                ps.setNull(6, Types.INTEGER);
            else
                ps.setInt(6, data.getIdClasificacion2());
            if(data.getIdClasificacion3() == 0)
                ps.setNull(7, Types.INTEGER);
            else
                ps.setInt(7, data.getIdClasificacion3());
            if(data.getIdClasificacion4() == 0)
                ps.setNull(8, Types.INTEGER);
            else
                ps.setInt(8, data.getIdClasificacion4());
            if(data.getIdClasificacion5() == 0)
                ps.setNull(9, Types.INTEGER);
            else
                ps.setInt(9, data.getIdClasificacion5());
            ps.setString(10, data.getTipo().name());
            ps.setDouble(11, data.getHectarea());
            ps.setInt(12, data.getIdEstanque());
            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.printf("Error update Estanques, " + e.getMessage());
            return null;
        }
    }

    @Override
    public Boolean delete(Estanques data) {
        String sql = "DELETE FROM estanques where idEstanque = ?";
        PreparedStatement ps = null;
        try{
            ps = ConnectionBD.getConexion().prepareStatement(sql);
            ps.setInt(1, data.getIdEstanque());
            return ps.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.printf("Error delete Estanques, " + e.getMessage());
            return false;
        }
    }
}
