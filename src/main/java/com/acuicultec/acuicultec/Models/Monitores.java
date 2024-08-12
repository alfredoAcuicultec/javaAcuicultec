package com.acuicultec.acuicultec.Models;

import javafx.beans.property.*;

/**
 * La clase `Monitores` representa un monitor con varias propiedades observables.
 * Utiliza propiedades de JavaFX para permitir la vinculación y la escucha de cambios en las propiedades.
 */
public class Monitores {

    /**
     * Enumeración que representa el estado del monitor.
     * E - Encendido
     * N - No responde
     */
    public enum estadoMonitor{
        E, N
    }

    private IntegerProperty idMonitor = new SimpleIntegerProperty();
    private StringProperty idMonitor_disp = new SimpleStringProperty();
    private StringProperty MAC = new SimpleStringProperty();
    private IntegerProperty identificador = new SimpleIntegerProperty();
    private StringProperty panel = new SimpleStringProperty("100");
    private StringProperty bateria = new SimpleStringProperty("100");
    private ObjectProperty<estadoMonitor> estado = new SimpleObjectProperty<>();

    public int getIdMonitor() {
        return idMonitor.get();
    }

    public IntegerProperty idMonitorProperty() {
        return idMonitor;
    }

    public void setIdMonitor(int idMonitor) {
        this.idMonitor.set(idMonitor);
    }

    public String getIdMonitor_disp() {
        return idMonitor_disp.get();
    }

    public StringProperty idMonitor_dispProperty() {
        return idMonitor_disp;
    }

    public void setIdMonitor_disp(String idMonitor_disp) {
        this.idMonitor_disp.set(idMonitor_disp.toUpperCase());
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

    public int getIdentificador() {
        return identificador.get();
    }

    public IntegerProperty identificadorProperty() {
        return identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador.set(identificador);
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

    public String getBateria() {
        return bateria.get();
    }

    public StringProperty bateriaProperty() {
        return bateria;
    }

    public void setBateria(String bateria) {
        this.bateria.set(bateria);
    }

    public estadoMonitor getEstado() {
        return estado.get();
    }

    public ObjectProperty<estadoMonitor> estadoProperty() {
        return estado;
    }

    public void setEstado(estadoMonitor estado) {
        this.estado.set(estado);
    }
}
