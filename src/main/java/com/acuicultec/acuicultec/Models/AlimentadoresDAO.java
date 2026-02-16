package com.acuicultec.acuicultec.Models;

import com.acuicultec.acuicultec.Classes.ConnectionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

//import com.acuicultec.acuicultec.Classes.Constants;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import static com.acuicultec.acuicultec.Classes.Constants.*;

/**
 * La clase `AlimentadoresDAO` implementa la interfaz `CRUD` para gestionar
 * las operaciones de base de datos relacionadas con la entidad `Alimentadores`.
 * Esta clase sigue el patrón Singleton para asegurar que solo exista una
 * instancia
 * de `AlimentadoresDAO` en todo el sistema.
 */
public class AlimentadoresDAO implements CRUD<Alimentadores> {

    private AlimentadoresDAO() {

    }

    private static AlimentadoresDAO instance;

    public static AlimentadoresDAO getInstance() {
        if (instance == null) {
            instance = new AlimentadoresDAO();
        }
        return instance;
    }

    /**
     * Obtiene una lista observable de objetos `Alimentadores` que coinciden con
     * el criterio de búsqueda proporcionado.
     *
     * @param cad el criterio de búsqueda.
     * @return una lista observable de objetos `Alimentadores`.
     */
    @Override
    public ObservableList<Alimentadores> getData(String cad) {
        try (ResultSet rs = ConnectionBD.Consulta("SELECT * FROM alimentadores WHERE nombre LIKE '%" + cad
                + "%' OR mac LIKE '%" + cad + "%' or idalimentador_disp LIKE '%" + cad + "%'")) {
            ArrayList<Alimentadores> temp = new ArrayList<>();
            while (rs.next()) {
                Alimentadores alimentador = new Alimentadores();
                alimentador.setIdAlimentador(rs.getInt(1));
                alimentador.setIdEstanque(rs.getInt("idestanque"));
                alimentador.setIdAlimentador_disp(rs.getString("idalimentador_disp"));
                alimentador.setIdAlimento(rs.getInt("idalimento"));
                alimentador.setNombre(rs.getString("nombre"));
                alimentador.setCapacidad(rs.getString("capacidad"));
                alimentador.setBateria(rs.getString("bateria"));
                alimentador.setSenal(rs.getInt("senal"));
                alimentador.setPanel(rs.getString("panel"));
                alimentador.setIdRutina(rs.getInt("idrutina"));
                alimentador.setMotor1(rs.getString("motor1"));
                alimentador.setMotor2(rs.getString("motor2"));
                alimentador.setMAC(rs.getString("mac"));
                alimentador.setEstado(fromString(Alimentadores.EstadoAlimentador.class, rs.getString("estado")));
                alimentador.setTipo(fromString(Alimentadores.TipoAlimentador.class, rs.getString("tipo")));
                alimentador.setTipo_rutina(
                        fromString(Alimentadores.TipoRutinaAlimentador.class, rs.getString("tipo_rutina")));
                alimentador.setIdMonitor(rs.getInt("idmonitor"));
                alimentador.setIdentificador(rs.getString("identificador"));
                alimentador.setSumunistro_electronico(fromString(Alimentadores.SuministroElectronicoAlimentador.class,
                        rs.getString("suministro_electrico")));
                alimentador.setFecha_hora_alimentador(rs.getTimestamp("fecha_hora_alimentador"));
                alimentador.setUltima_act_hora_alimentador(rs.getTimestamp("ultima_act_hora_alimentador"));
                alimentador.setUltima_act_firmware_alimentador(rs.getTimestamp("ultima_act_firmware_alimentador"));
                alimentador.setFirmware_alimentador(rs.getString("idhidrofono"));
                alimentador.setIdHidrofono(rs.getInt("idhidrofono"));
                alimentador.setIdRutina_hidrofono(rs.getInt("idrutina_hidrofono"));
                temp.add(alimentador);
            }
            return FXCollections.observableArrayList(temp);
        } catch (SQLException ex) {
            Logger.getLogger(AlimentadoresDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    /**
     * Obtiene una lista de objetos `Alimentadores` que están asociados con un
     * monitor específico.
     *
     * @param id el ID del monitor.
     * @return una lista de objetos `Alimentadores` asociados con el monitor.
     */
    public ArrayList<Alimentadores> getAlimentadoresByIdMonitor(int id) {
        try (ResultSet rs = ConnectionBD.Consulta("SELECT * FROM alimentadores WHERE idmonitor=" + id)) {
            ArrayList<Alimentadores> temp = new ArrayList<>();
            while (rs.next()) {
                Alimentadores alimentador = new Alimentadores();
                alimentador.setIdAlimentador(rs.getInt(1));
                alimentador.setIdEstanque(rs.getInt("idestanque"));
                alimentador.setIdAlimentador_disp(rs.getString("idalimentador_disp"));
                alimentador.setIdAlimento(rs.getInt("idalimento"));
                alimentador.setNombre(rs.getString("nombre"));
                alimentador.setCapacidad(rs.getString("capacidad"));
                alimentador.setBateria(rs.getString("bateria"));
                alimentador.setSenal(rs.getInt("senal"));
                alimentador.setPanel(rs.getString("panel"));
                alimentador.setIdRutina(rs.getInt("idrutina"));
                alimentador.setMotor1(rs.getString("motor1"));
                alimentador.setMotor2(rs.getString("motor2"));
                alimentador.setMAC(rs.getString("mac"));
                alimentador.setEstado(fromString(Alimentadores.EstadoAlimentador.class, rs.getString("estado")));
                alimentador.setTipo(fromString(Alimentadores.TipoAlimentador.class, rs.getString("tipo")));
                alimentador.setTipo_rutina(
                        fromString(Alimentadores.TipoRutinaAlimentador.class, rs.getString("tipo_rutina")));
                alimentador.setIdMonitor(rs.getInt("idmonitor"));
                alimentador.setIdentificador(rs.getString("identificador"));
                alimentador.setSumunistro_electronico(fromString(Alimentadores.SuministroElectronicoAlimentador.class,
                        rs.getString("suministro_electrico")));
                alimentador.setFecha_hora_alimentador(rs.getTimestamp("fecha_hora_alimentador"));
                alimentador.setUltima_act_hora_alimentador(rs.getTimestamp("ultima_act_hora_alimentador"));
                alimentador.setUltima_act_firmware_alimentador(rs.getTimestamp("ultima_act_firmware_alimentador"));
                alimentador.setFirmware_alimentador(rs.getString("idhidrofono"));
                alimentador.setIdHidrofono(rs.getInt("idhidrofono"));
                alimentador.setIdRutina_hidrofono(rs.getInt("idrutina_hidrofono"));
                temp.add(alimentador);
            }
            return temp;
        } catch (SQLException ex) {
            Logger.getLogger(AlimentadoresDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    /**
     * Inserta un nuevo objeto `Alimentadores` en la base de datos.
     *
     * @param data el objeto `Alimentadores` a insertar.
     * @return `true` si la inserción fue exitosa, `false` en caso contrario.
     */
    @Override
    public Boolean insert(Alimentadores data) {
        String sql = "INSERT INTO `alimentadores` (`idestanque`, `idalimento`, `idalimentador_disp`, `nombre`, `capacidad`, `bateria`, `senal`, `panel`, `idrutina`, `motor1`, `motor2`, `mac`, `estado`, `tipo`, `tipo_rutina`, `idmonitor`, `identificador`, `suministro_electrico`, `fecha_hora_alimentador`, `ultima_act_hora_alimentador`, `ultima_act_firmware_alimentador`, `firmware_alimentador`, `idhidrofono`, `idrutina_hidrofono`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        // PreparedStatement preparedStatement = null;
        System.out.println("1 .Param 3 (idalimentador_disp): " + data.getIdAlimentador_disp());
        try {
            /*if (!AlimentoDAO.getInstance().insert(new Alimento())) {
                Constants.generarNotificacion("Alimento", "No se pudo registrar el alimento", 3).showError();
                data.setIdAlimento(AlimentoDAO.getInstance().getLastAlimento().getIdAlimento());
                System.out.println("Valores que se intentan insertar en alimentadores:");
                System.out.println("idestanque = " + data.getIdEstanque());
                System.out.println("idalimento = " + data.getIdAlimento());
                System.out.println("idalimentador_disp = " + data.getIdAlimentador_disp());
                System.out.println("nombre = " + data.getNombre());
                System.out.println("capacidad = " + data.getCapacidad());
                System.out.println("bateria = " + data.getBateria());
                System.out.println("senal = " + data.getSenal());
                System.out.println("panel = " + data.getPanel());
                System.out.println("idrutina = " + null); // porque lo pasas como null
                System.out.println("motor1 = " + data.getMotor1());
                System.out.println("motor2 = " + data.getMotor2());
                System.out.println("mac = " + data.getMAC());
                System.out.println("estado = " + (data.getEstado() != null ? data.getEstado().name() : null));
                System.out.println("tipo = " + (data.getTipo() != null ? data.getTipo().name() : null));
                System.out
                        .println("tipo_rutina = "
                                + (data.getTipo_rutina() != null ? data.getTipo_rutina().name() : null));
                System.out.println("idmonitor = " + data.getIdMonitor());
                System.out.println("identificador = " + data.getIdentificador());
                System.out.println("suministro_electrico = "
                        + (data.getSumunistro_electronico() != null ? data.getSumunistro_electronico().name() : null));
                System.out.println("fecha_hora_alimentador = " + data.getFecha_hora_alimentador());
                System.out.println("ultima_act_hora_alimentador = " + data.getUltima_act_hora_alimentador());
                System.out.println("ultima_act_firmware_alimentador = " + data.getUltima_act_firmware_alimentador());
                System.out.println("firmware_alimentador = " + data.getFirmware_alimentador());
                System.out.println("idhidrofono = " + null);
                System.out.println("idrutina_hidrofono = " + null);
            }*/
            System.out.println("2 . Param 3 (idalimentador_disp): " + data.getIdAlimentador_disp());
            return ConnectionBD.executeUpdate(
                    new Connection[] { ConnectionBD.getConexion(), ConnectionBD.getConexionCloud() }, sql,
                    new Object[] {
                            data.getIdEstanque(),
                            data.getIdAlimento(),
                            data.getIdAlimentador_disp(),
                            data.getNombre(),
                            data.getCapacidad(),
                            data.getBateria(),
                            data.getSenal(),
                            data.getPanel(),
                            null,
                            data.getMotor1(),
                            data.getMotor2(),
                            data.getMAC(),
                            (data.getEstado() != null) ? data.getEstado().name() : null,
                            (data.getTipo() != null) ? data.getTipo().name() : null,
                            (data.getTipo_rutina() != null) ? data.getTipo_rutina().name() : null,
                            data.getIdMonitor(), 
                            data.getIdentificador(),
                            (data.getSumunistro_electronico() != null) ? data.getSumunistro_electronico().name() : null,
                            data.getFecha_hora_alimentador(),
                            data.getUltima_act_hora_alimentador(),
                            data.getUltima_act_firmware_alimentador(),
                            data.getFirmware_alimentador(),
                            null,
                            null
                    }, true);

            // return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insert alimentador, " + e.getMessage());
            return Boolean.FALSE;

        }
    }

    @Override
    public Boolean update(Alimentadores data) {
        return null;
    }

    /**
     * Actualiza un objeto `Alimentadores` existente en la base de datos.
     *
     * @param data el objeto `Alimentadores` a actualizar.
     * @return `true` si la actualización fue exitosa, `false` en caso contrario.
     */
    public Boolean update(Alimentadores data, String newIdHex) {
        String sql = "UPDATE alimentadores  set `idestanque` = ?, `idalimento` = ?, `idalimentador_disp` = ?," +
                "  `nombre` = ?,  `capacidad` = ?,  `bateria` = ?,  `senal` = ?,  `panel` = ?, " +
                "  `idrutina` = ?,  `motor1` = ?,  `motor2` = ?,  `mac` = ?,  `estado` = ?,  `tipo` = ?, " +
                "  `tipo_rutina` = ?, `idmonitor` = ?,  `identificador` = ?,  `suministro_electrico` = ?,  `fecha_hora_alimentador` = ?,"
                +
                "  `ultima_act_hora_alimentador` = ?,  `ultima_act_firmware_alimentador` = ?,  `firmware_alimentador` = ?,  `idhidrofono` = ?, "
                +
                "  `idrutina_hidrofono` = ? where idAlimentador_disp = ?";
        // PreparedStatement preparedStatement = null;
        try {
            return ConnectionBD.executeUpdate(
                    new Connection[] { ConnectionBD.getConexion(), ConnectionBD.getConexionCloud() }, sql,
                    new Object[] {
                            data.getIdEstanque(),
                            data.getIdAlimento(),
                            newIdHex,
                            data.getNombre(),
                            data.getCapacidad(),
                            data.getBateria(),
                            data.getSenal(),
                            data.getPanel(),
                            null,
                            data.getMotor1(),
                            data.getMotor2(),
                            data.getMAC(),
                            (data.getEstado() != null) ? data.getEstado().name() : null,
                            (data.getTipo() != null) ? data.getTipo().name() : null,
                            (data.getTipo_rutina() != null) ? data.getTipo_rutina().name() : null,
                            data.getIdMonitor(), data.getIdentificador(),
                            data.getSumunistro_electronico().name(),
                            data.getFecha_hora_alimentador(),
                            data.getUltima_act_hora_alimentador(),
                            data.getUltima_act_firmware_alimentador(),
                            data.getFirmware_alimentador(),
                            null,
                            null,
                            data.getIdAlimentador_disp()
                    }, true);

            // return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar alimentador, " + e.getMessage());
            return Boolean.FALSE;

        }
    }

    /**
     * Elimina un objeto `Alimentadores` de la base de datos.
     * 
     * @param data el objeto `Alimentadores` a eliminar.
     * @return `true` si la eliminación fue exitosa, `false` en caso contrario.
     */
    @Override
    public Boolean delete(Alimentadores data) {
        String sql = "DELETE FROM alimentadores where idalimentador_disp = ?";
        // PreparedStatement preparedStatement = null;
        try {
            // preparedStatement = ConnectionBD.getConexion().prepareStatement(sql);
            // preparedStatement.setInt(1, data.getIdAlimentador());
            // return preparedStatement.executeUpdate() > 0;

            return ConnectionBD.executeUpdate(
                    new Connection[] { ConnectionBD.getConexion(), ConnectionBD.getConexionCloud() }, sql,
                    new Object[] { data.getIdAlimentador_disp() }, false);
        } catch (SQLException e) {
            System.out.println("Error al eliminar alimentador, " + e.getMessage());
            return Boolean.FALSE;

        }
    }
}
