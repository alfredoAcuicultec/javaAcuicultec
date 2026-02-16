package com.acuicultec.acuicultec.Models;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import com.acuicultec.acuicultec.Classes.Constants;
//import io.github.palexdev.materialfx.controls.MFXTableColumn;
//import io.github.palexdev.materialfx.controls.cell.MFXTableRowCell;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
//import javafx.geometry.Pos;

import java.sql.Connection;
//import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Clase que implementa las operaciones CRUD para la entidad Monitores en la base de datos.
 * Utiliza un patrón Singleton para garantizar una única instancia de la clase.
 *
 */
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

    /**
     * Método que obtiene una lista de monitores según un criterio de búsqueda proporcionado.
     * Realiza una consulta a la base de datos para obtener los registros que coincidan con el criterio.
     *
     * @param cad Cadena de búsqueda para filtrar los monitores por ID o MAC.
     * @return Lista observable de monitores que cumplen con el criterio de búsqueda.
     */
    @Override
    public ObservableList<Monitores> getData(String cad) {
        try(ResultSet rs = ConnectionBD.Consulta("select * from monitores where idmonitor_disp like '%" + cad + "%' or mac like '%"+cad+"%'")){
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

    /**
     * Obtiene los datos de un monitor basado en su ID.
     *
     * @param id El ID del monitor a buscar en la base de datos.
     * @return El objeto Monitores con la información del monitor encontrado, o null si no se encuentra.
     */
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

    /**
     * Inserta un nuevo registro de monitor en la base de datos.
     *
     * @param data Objeto Monitores con los datos del monitor a insertar.
     * @return Verdadero si la inserción fue exitosa, falso si falló.
     */
    @Override
    public Boolean insert(Monitores data) {
        String sql = "INSERT INTO monitores(idmonitor_disp, mac, identificador, panel, bateria, estado) values(?,?,?,?,?,?)";
//        PreparedStatement ps = null;
        try {
//            ps = ConnectionBD.getConexion().prepareStatement(sql);
//            ps.setString(1, data.getIdMonitor_disp());
//            ps.setString(2, data.getMAC());
//            ps.setInt(3, data.getIdentificador());
//            ps.setString(4, data.getPanel());
//            ps.setString(5, data.getBateria());
//            ps.setString(6, data.getEstado().name());
//            return ps.executeUpdate() > 0;


            return  ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql,
                    new Object[]{
                            data.getIdMonitor_disp(),
                            data.getMAC(),
                            data.getIdentificador(),
                            data.getPanel(),
                            data.getBateria(),
                            data.getEstado().name()
                    }, true
            );
        }catch (SQLException e){
            System.out.println("Error insert monitores " + e.getMessage());
            return null;
        }

    }

    @Override
    public Boolean update(Monitores data) {
        return null;
    }

    /**
     * Actualiza un registro de monitor en la base de datos.
     *
     * @param data Objeto Monitores con los nuevos datos a actualizar.
     * @return Verdadero si la actualización fue exitosa, falso si falló.
     */
    public Boolean update(Monitores data, String newIdHex) {
        String sql = "UPDATE monitores set idmonitor_disp = ?, mac = ?, identificador = ?, panel = ?, bateria = ?, estado = ? where idmonitor_disp = ?";
//        PreparedStatement ps = null;
        try {
//            ps = ConnectionBD.getConexion().prepareStatement(sql);
//            ps.setString(1, data.getIdMonitor_disp());
//            ps.setString(2, data.getMAC());
//            ps.setInt(3, data.getIdentificador());
//            ps.setString(4, data.getPanel());
//            ps.setString(5, data.getBateria());
//            ps.setString(6, data.getEstado().name());
//            ps.setInt(7, data.getIdMonitor());
//            return ps.executeUpdate() > 0;

            return  ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql,
                    new Object[]{
                            newIdHex,
                            data.getMAC(),
                            data.getIdentificador(),
                            data.getPanel(),
                            data.getBateria(),
                            data.getEstado().name(),
                            data.getIdMonitor_disp()
                    }, true
            );

        }catch (SQLException e){
            System.out.println("Error update monitores " + e.getMessage());
            return null;
        }
    }

    /**
     * Elimina un registro de monitor en la base de datos.
     *
     * @param data Objeto Monitores con los datos del monitor a eliminar.
     * @return Verdadero si la eliminación fue exitosa, falso si falló.
     */
    @Override
    public Boolean delete(Monitores data) {
        String sql = "DELETE FROM monitores WHERE idmonitor_disp = ?";
//        PreparedStatement ps = null;
        try {
//            ps = ConnectionBD.getConexion().prepareStatement(sql);
//            ps.setInt(1, data.getIdMonitor());
//            return ps.executeUpdate() > 0;

            return  ConnectionBD.executeUpdate(new Connection[]{ConnectionBD.getConexion(), ConnectionBD.getConexionCloud()}, sql,
                    new Object[]{
                            data.getIdMonitor_disp()
                    }, true
            );
        }catch (SQLException e){
            System.out.println("Error delete monitores " + e.getMessage());
            return false;
        }
    }
}
