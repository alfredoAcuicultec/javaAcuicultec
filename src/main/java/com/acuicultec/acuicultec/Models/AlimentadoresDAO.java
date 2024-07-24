package com.acuicultec.acuicultec.Models;

import com.acuicultec.acuicultec.Classes.ConnectionBD;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.acuicultec.acuicultec.Classes.Constants;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class AlimentadoresDAO implements CRUD<Alimentadores> {
    
    private AlimentadoresDAO(){
        
    }
    private static AlimentadoresDAO instance;
    
    public static AlimentadoresDAO getInstance(){
        if (instance == null) {
            instance = new AlimentadoresDAO();
        }
        return instance;
    }


    @Override
    public ObservableList<Alimentadores> getData(String cad) {
        try (ResultSet rs = ConnectionBD.Consulta("select * from alimentadores") ) {
            ArrayList<Alimentadores> temp = new ArrayList<>();
            while(rs.next()){
                Alimentadores alimentador = new Alimentadores();
                alimentador.setIdAlimentador(rs.getInt(1));
                alimentador.setIdEstanque(rs.getInt("idestanque"));
                alimentador.setIdAlimentador_disp(rs.getString("idalimentador_disp"));
                alimentador.setNombre(rs.getString("nombre"));
                alimentador.setCapacidad(rs.getString("capacidad"));
                alimentador.setBateria(rs.getString("bateria"));
                alimentador.setSenal(rs.getInt("senal"));
                alimentador.setPanel(rs.getString("panel"));
                alimentador.setIdRutina(rs.getInt("idrutina"));
                alimentador.setMotor1(rs.getString("motor1"));
                alimentador.setMotor2(rs.getString("motor2"));
                alimentador.setMAC(rs.getString("mac"));
                alimentador.setEstado(Alimentadores.EstadoAlimentador.valueOf(rs.getString("estado")));
                alimentador.setTipo(Alimentadores.TipoAlimentador.valueOf(rs.getString("tipo")));
                alimentador.setTipo_rutina(Alimentadores.TipoRutinaAlimentador.valueOf(rs.getString("tipo_rutina")));
                alimentador.setIdMonitor(rs.getInt("idmonitor"));
                alimentador.setIdentificador(rs.getString("identificador"));
                alimentador.setSumunistro_electronico(Constants.fromString(Alimentadores.SuministroElectronicoAlimentador.class,rs.getString("suministro_electrico")));
                alimentador.setFecha_hora_alimentador(rs.getTimestamp("fecha_hora_alimentador"));
                alimentador.setUltima_act_hora_alimentador(rs.getTimestamp("ultima_act_hora_alimentador"));
                alimentador.setUltima_act_firmware_alimentador(rs.getTimestamp("ultima_act_firmware_alimentador"));
                alimentador.setFirmware_alimentador(rs.getString("idhidrofono"));
                alimentador.setIdHidrogono(rs.getInt("idhidrofono"));
                alimentador.setIdRutina_hidrofono(rs.getInt("idrutina_hidrofono"));
                temp.add(alimentador);
            }
            return FXCollections.observableArrayList(temp);
        } catch (SQLException ex) {
            Logger.getLogger(AlimentadoresDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    @Override
    public Boolean insert(Alimentadores data) {
        return null;
    }

    @Override
    public Boolean update(Alimentadores data) {
        return null;
    }

    @Override
    public Boolean delete(Alimentadores data) {
        return null;
    }
}
