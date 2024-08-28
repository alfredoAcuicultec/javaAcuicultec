package com.acuicultec.acuicultec.Models;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import com.acuicultec.acuicultec.Classes.Constants;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;
import java.util.ArrayList;

/**
 * La clase `EstanquesDAO` implementa la interfaz `CRUD` para realizar operaciones CRUD en la base de datos
 * relacionadas con la entidad `Estanques`.
 */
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


    /**
     * Obtiene una lista observable de objetos `Estanques` basada en una cadena de consulta.
     *
     * @param cad la cadena de consulta para filtrar los datos.
     * @return una lista observable de objetos `Estanques`.
     */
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

    /**
     * Obtiene un objeto `Estanques` basado en su ID.
     *
     * @param id el ID del estanque.
     * @return el objeto `Estanques` correspondiente al ID proporcionado.
     */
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

    /**
     * Obtiene una lista de objetos `Estanques` basada en la clasificación.
     *
     * @param idTabla        el ID de la tabla de clasificación.
     * @param idClasficacion el ID de la clasificación.
     * @return una lista de objetos `Estanques` que coinciden con la clasificación.
     */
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

    /**
     * Inserta un nuevo objeto `Estanques` en la base de datos.
     *
     * @param data el objeto `Estanques` a insertar.
     * @return true si la inserción fue exitosa, false en caso contrario.
     */
    @Override
    public Boolean insert(Estanques data) {
        String sql = "INSERT INTO estanques(nombre, capacidad, estado, densidad, idclasificacion1," +
                " idclasificacion2, idclasificacion3, idclasificacion4, idclasificacion5, tipo, hectarea) values(?,?,?,?,?,?,?,?,?,?,?)";
//        PreparedStatement ps = null;
//        System.out.println(data.getIdClasificacion1() + " > " + data.getIdClasificacion2() + " > " + data.getIdClasificacion3() + " > " + data.getIdClasificacion4() );
        try{
//            ps = ConnectionBD.getConexion().prepareStatement(sql);
//            ps.setString(1, data.getNombre());
//            ps.setString(2, data.getCapacidad());
//            ps.setString(3, data.getEstado().name() );
//            ps.setString(4, data.getDensidad());
//            ps.setInt(5, data.getIdClasificacion1());
//            if (data.getIdClasificacion2() == 0)
//                ps.setNull(6, Types.INTEGER);
//            else
//                ps.setInt(6, data.getIdClasificacion2());
//            if(data.getIdClasificacion3() == 0)
//                ps.setNull(7, Types.INTEGER);
//            else
//                ps.setInt(7, data.getIdClasificacion3());
//            if(data.getIdClasificacion4() == 0)
//                ps.setNull(8, Types.INTEGER);
//            else
//                ps.setInt(8, data.getIdClasificacion4());
//            if(data.getIdClasificacion5() == 0)
//                ps.setNull(9, Types.INTEGER);
//            else
//                ps.setInt(9, data.getIdClasificacion5());
//            ps.setString(10, data.getTipo().name());
//            ps.setDouble(11, data.getHectarea());
//            return ps.executeUpdate() > 0;

            return  ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql,
                    new Object[]{
                            data.getNombre(),
                            data.getCapacidad(),
                            data.getEstado().name(),
                            data.getDensidad(),
                            data.getIdClasificacion1(),
                            (data.getIdClasificacion2() == 0  ? null : data.getIdClasificacion2()),
                            (data.getIdClasificacion3() == 0  ? null : data.getIdClasificacion3()),
                            (data.getIdClasificacion4() == 0  ? null : data.getIdClasificacion4()),
                            (data.getIdClasificacion5() == 0  ? null : data.getIdClasificacion5()),
                            data.getTipo().name(),
                            data.getHectarea()
                    }, true);
        }catch (SQLException e){
            System.out.print("Error insert Estanques, " + e.getMessage());
            return false;
        }
    }

    /**
     * Actualiza un objeto `Estanques` existente en la base de datos.
     *
     * @param data el objeto `Estanques` a actualizar.
     * @return true si la actualización fue exitosa, false en caso contrario.
     */
    @Override
    public Boolean update(Estanques data) {
        String sql = "UPDATE ESTANQUES SET nombre = ?, capacidad = ?, estado = ?, densidad = ?, idclasificacion1 = ?," +
                " idclasificacion2 = ?, idclasificacion3 = ?, idclasificacion4 = ?, idclasificacion5 = ?, tipo = ?, hectarea = ? where idestanque = ?";
//        PreparedStatement ps = null;
        try{
//            ps = ConnectionBD.getConexion().prepareStatement(sql);
//            ps.setString(1, data.getNombre());
//            ps.setString(2, data.getCapacidad());
//            ps.setString(3, data.getEstado().name() );
//            ps.setString(4, data.getDensidad());
//            ps.setInt(5, data.getIdClasificacion1());
//            if (data.getIdClasificacion2() == 0)
//                ps.setNull(6, Types.INTEGER);
//            else
//                ps.setInt(6, data.getIdClasificacion2());
//            if(data.getIdClasificacion3() == 0)
//                ps.setNull(7, Types.INTEGER);
//            else
//                ps.setInt(7, data.getIdClasificacion3());
//            if(data.getIdClasificacion4() == 0)
//                ps.setNull(8, Types.INTEGER);
//            else
//                ps.setInt(8, data.getIdClasificacion4());
//            if(data.getIdClasificacion5() == 0)
//                ps.setNull(9, Types.INTEGER);
//            else
//                ps.setInt(9, data.getIdClasificacion5());
//            ps.setString(10, data.getTipo().name());
//            ps.setDouble(11, data.getHectarea());
//            ps.setInt(12, data.getIdEstanque());
//            return ps.executeUpdate() > 0;

            return  ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql,
                    new Object[]{
                            data.getNombre(),
                            data.getCapacidad(),
                            data.getEstado().name(),
                            data.getDensidad(),
                            data.getIdClasificacion1(),
                            (data.getIdClasificacion2() == 0  ? null : data.getIdClasificacion2()),
                            (data.getIdClasificacion3() == 0  ? null : data.getIdClasificacion3()),
                            (data.getIdClasificacion4() == 0  ? null : data.getIdClasificacion4()),
                            (data.getIdClasificacion5() == 0  ? null : data.getIdClasificacion5()),
                            data.getTipo().name(),
                            data.getHectarea(),
                            data.getIdEstanque()
                    }, true);
        }catch (SQLException e){
            System.out.printf("Error update Estanques, " + e.getMessage());
            return null;
        }
    }

    /**
     * Elimina un objeto `Estanques` de la base de datos.
     *
     * @param data el objeto `Estanques` a eliminar.
     * @return true si la eliminación fue exitosa, false en caso contrario.
     */
    @Override
    public Boolean delete(Estanques data) {
        String sql = "DELETE FROM estanques where idEstanque = ?";
//        PreparedStatement ps = null;
        try{
//            ps = ConnectionBD.getConexion().prepareStatement(sql);
//            ps.setInt(1, data.getIdEstanque());
//            return ps.executeUpdate() > 0;
            return  ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql,
                    new Object[]{
                            data.getIdEstanque()
                    }, true);
        }catch (SQLException e){
            System.out.printf("Error delete Estanques, " + e.getMessage());
            return false;
        }
    }
}
