package com.acuicultec.acuicultec.Models;

import java.sql.Timestamp;
import javafx.beans.property.*;


/**
 * La clase `Alimentadores` representa un alimentador en el sistema.
 * Esta clase contiene propiedades y métodos para gestionar la información
 * relacionada con un alimentador, incluyendo su estado, tipo, rutina, y otros
 * atributos específicos.
 */
public class Alimentadores {

    
    public enum EstadoAlimentador {
        E, M, R, A
    }
    public enum TipoAlimentador {
        K, A
    }
    public enum TipoRutinaAlimentador {
        T, A, H
    }

    public static enum SuministroElectronicoAlimentador {
        P, A
    }

    private IntegerProperty idAlimentador = new SimpleIntegerProperty();
    private IntegerProperty idEstanque = new SimpleIntegerProperty();
    private IntegerProperty idAlimento = new SimpleIntegerProperty();
    private StringProperty idAlimentador_disp = new SimpleStringProperty();
    private StringProperty nombre = new SimpleStringProperty();
    private StringProperty capacidad = new SimpleStringProperty();
    private StringProperty bateria = new SimpleStringProperty();
    private IntegerProperty senal = new SimpleIntegerProperty();
    private StringProperty panel = new SimpleStringProperty();
    private IntegerProperty idRutina = new SimpleIntegerProperty();
    private StringProperty motor1 = new SimpleStringProperty();
    private StringProperty motor2 = new SimpleStringProperty();
    private StringProperty MAC = new SimpleStringProperty();
    private ObjectProperty<EstadoAlimentador> estado = new SimpleObjectProperty<>();
    private ObjectProperty<TipoAlimentador> tipo = new SimpleObjectProperty<>();
    private ObjectProperty<TipoRutinaAlimentador> tipo_rutina = new SimpleObjectProperty<>();
    private IntegerProperty idMonitor = new SimpleIntegerProperty();
    private StringProperty identificador = new SimpleStringProperty();
    private ObjectProperty<SuministroElectronicoAlimentador> sumunistro_electronico = new SimpleObjectProperty<>();
    private ObjectProperty<Timestamp> fecha_hora_alimentador = new SimpleObjectProperty<>();
    private ObjectProperty<Timestamp> ultima_act_hora_alimentador = new SimpleObjectProperty<>();
    private ObjectProperty<Timestamp> ultima_act_firmware_alimentador = new SimpleObjectProperty<>();
    private StringProperty firmware_alimentador = new SimpleStringProperty();
    private IntegerProperty idHidrofono = new SimpleIntegerProperty();
    private IntegerProperty idRutina_hidrofono = new SimpleIntegerProperty();
    private Estanques estanqueObject;
    private Monitores monitorObject;

    /**
     * Obtiene el objeto `Estanques` asociado con este alimentador.
     * Si el objeto aún no ha sido cargado, se obtiene de la base de datos.
     *
     * @return el objeto `Estanques` asociado.
     */
    public Estanques getEstanqueObject() {
        if (estanqueObject == null){
            estanqueObject = EstanquesDAO.getInstance().getDataById(getIdEstanque());
        }
        return estanqueObject;
    }

    /**
     * Obtiene el objeto `Monitores` asociado con este alimentador.
     * Si el objeto aún no ha sido cargado, se obtiene de la base de datos.
     *
     * @return el objeto `Monitores` asociado.
     */
    public Monitores getMonitorObject(){
        if (monitorObject == null){
            monitorObject = MonitoresDAO.getInstance().getDataById(getIdMonitor());
        }
        return monitorObject;
    }
    private StringProperty empty = new SimpleStringProperty("");

    public String getEmpty() {
        return empty.get();
    }

    public StringProperty emptyProperty() {
        return empty;
    }


    public Alimentadores() {
    }

    public int getIdAlimentador() {
        return idAlimentador.get();
    }

    public IntegerProperty idAlimentadorProperty() {
        return idAlimentador;
    }

    public void setIdAlimentador(int idAlimentador) {
        this.idAlimentador.set(idAlimentador);
    }

    public int getIdEstanque() {
        return idEstanque.get();
    }

    public IntegerProperty idEstanqueProperty() {
        return idEstanque;
    }

    public void setIdEstanque(int idEstanque) {
        this.idEstanque.set(idEstanque);
    }

    public int getIdAlimento() {
        return idAlimento.get();
    }

    public IntegerProperty idAlimentoProperty() {
        return idAlimento;
    }

    public void setIdAlimento(int idAlimento) {
        this.idAlimento.set(idAlimento);
    }

    public String getIdAlimentador_disp() {
        return idAlimentador_disp.get();
    }

    public StringProperty idAlimentador_dispProperty() {
        return idAlimentador_disp;
    }

    public void setIdAlimentador_disp(String idAlimentador_disp) {
        this.idAlimentador_disp.set(idAlimentador_disp.toUpperCase());
    }

    public String getNombre() {
        return nombre.get();
    }

    public StringProperty nombreProperty() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre.set(nombre);
    }

    public String getCapacidad() {
        return capacidad.get();
    }

    public StringProperty capacidadProperty() {
        return capacidad;
    }

    public void setCapacidad(String capacidad) {
        this.capacidad.set(capacidad);
    }

    public String getBateria() {
        return bateria.get();
    }

    public StringProperty bateriaProperty() {
        return bateria;
    }

    public void setBateria(String bateria) {
        this.bateria.set(bateria);
    }

    public int getSenal() {
        return senal.get();
    }

    public IntegerProperty senalProperty() {
        return senal;
    }

    public void setSenal(int senal) {
        this.senal.set(senal);
    }

    public String getPanel() {
        return panel.get();
    }

    public StringProperty panelProperty() {
        return panel;
    }

    public void setPanel(String panel) {
        this.panel.set(panel);
    }

    public int getIdRutina() {
        return idRutina.get();
    }

    public IntegerProperty idRutinaProperty() {
        return idRutina;
    }

    public void setIdRutina(int idRutina) {
        this.idRutina.set(idRutina);
    }

    public String getMotor1() {
        return motor1.get();
    }

    public StringProperty motor1Property() {
        return motor1;
    }

    public void setMotor1(String motor1) {
        this.motor1.set(motor1);
    }

    public String getMotor2() {
        return motor2.get();
    }

    public StringProperty motor2Property() {
        return motor2;
    }

    public void setMotor2(String motor2) {
        this.motor2.set(motor2);
    }

    public String getMAC() {
        return MAC.get();
    }

    public StringProperty MACProperty() {
        return MAC;
    }

    public void setMAC(String MAC) {
        this.MAC.set(MAC.toUpperCase());
    }

    public EstadoAlimentador getEstado() {
        return estado.get();
    }

    public ObjectProperty<EstadoAlimentador> estadoProperty() {
        return estado;
    }

    public void setEstado(EstadoAlimentador estado) {
        this.estado.set(estado);
    }

    public TipoAlimentador getTipo() {
        return tipo.get();
    }

    public ObjectProperty<TipoAlimentador> tipoProperty() {
        return tipo;
    }

    public void setTipo(TipoAlimentador tipo) {
        this.tipo.set(tipo);
    }

    public TipoRutinaAlimentador getTipo_rutina() {
        return tipo_rutina.get();
    }

    public ObjectProperty<TipoRutinaAlimentador> tipo_rutinaProperty() {
        return tipo_rutina;
    }

    public void setTipo_rutina(TipoRutinaAlimentador tipo_rutina) {
        this.tipo_rutina.set(tipo_rutina);
    }

    public int getIdMonitor() {
        return idMonitor.get();
    }

    public IntegerProperty idMonitorProperty() {
        return idMonitor;
    }

    public void setIdMonitor(int idMonitor) {
        this.idMonitor.set(idMonitor);
    }

    public String getIdentificador() {
        return identificador.get();
    }

    public StringProperty identificadorProperty() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador.set(identificador);
    }

    public SuministroElectronicoAlimentador getSumunistro_electronico() {
        return sumunistro_electronico.get();
    }

    public ObjectProperty<SuministroElectronicoAlimentador> sumunistro_electronicoProperty() {
        return sumunistro_electronico;
    }

    public void setSumunistro_electronico(SuministroElectronicoAlimentador sumunistro_electronico) {
        this.sumunistro_electronico.set(sumunistro_electronico);
    }

    public Timestamp getFecha_hora_alimentador() {
        return fecha_hora_alimentador.get();
    }

    public ObjectProperty<Timestamp> fecha_hora_alimentadorProperty() {
        return fecha_hora_alimentador;
    }

    public void setFecha_hora_alimentador(Timestamp fecha_hora_alimentador) {
        this.fecha_hora_alimentador.set(fecha_hora_alimentador);
    }

    public Timestamp getUltima_act_hora_alimentador() {
        return ultima_act_hora_alimentador.get();
    }

    public ObjectProperty<Timestamp> ultima_act_hora_alimentadorProperty() {
        return ultima_act_hora_alimentador;
    }

    public void setUltima_act_hora_alimentador(Timestamp ultima_act_hora_alimentador) {
        this.ultima_act_hora_alimentador.set(ultima_act_hora_alimentador);
    }

    public Timestamp getUltima_act_firmware_alimentador() {
        return ultima_act_firmware_alimentador.get();
    }

    public ObjectProperty<Timestamp> ultima_act_firmware_alimentadorProperty() {
        return ultima_act_firmware_alimentador;
    }

    public void setUltima_act_firmware_alimentador(Timestamp ultima_act_firmware_alimentador) {
        this.ultima_act_firmware_alimentador.set(ultima_act_firmware_alimentador);
    }

    public String getFirmware_alimentador() {
        return firmware_alimentador.get();
    }

    public StringProperty firmware_alimentadorProperty() {
        return firmware_alimentador;
    }

    public void setFirmware_alimentador(String firmware_alimentador) {
        this.firmware_alimentador.set(firmware_alimentador);
    }

    public int getIdHidrofono() {
        return idHidrofono.get();
    }

    public IntegerProperty idHidrofonoProperty() {
        return idHidrofono;
    }

    public void setIdHidrofono(int idHidrofono) {
        this.idHidrofono.set(idHidrofono);
    }

    public int getIdRutina_hidrofono() {
        return idRutina_hidrofono.get();
    }

    public IntegerProperty idRutina_hidrofonoProperty() {
        return idRutina_hidrofono;
    }

    public void setIdRutina_hidrofono(int idRutina_hidrofono) {
        this.idRutina_hidrofono.set(idRutina_hidrofono);
    }
}
//public record Alimentadores(int idAlimentador, int idEstanque, int idAlimento,
//                            String idAlimentador_disp, String nombre, String capacidad,
//                            String bateria, int senal, String panel, int idRutina,
//                            String motor1, String motor2, String MAC, String estado,
//                            String tipo, String tipo_rutina, int idMonitor, String identificador,
//                            String sumunistro_electronico, Timestamp fecha_hora_alimentador,
//                            Timestamp ultima_act_hora_alimentador,
//                            Timestamp ultima_act_firmware_alimentador,
//                            String firmware_alimentador, int idHidrogono, int idRutina_hidrofono) {
//
//}
