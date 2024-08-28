package com.acuicultec.acuicultec.Models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Alimento {

    private IntegerProperty idAlimento = new SimpleIntegerProperty();
    private StringProperty cantidad_total = new SimpleStringProperty("0.0");
    private IntegerProperty idMarcas_alimento = new SimpleIntegerProperty();

    public int getIdAlimento() {
        return idAlimento.get();
    }

    public IntegerProperty idAlimentoProperty() {
        return idAlimento;
    }

    public void setIdAlimento(int idAlimento) {
        this.idAlimento.set(idAlimento);
    }

    public String getCantidad_total() {
        return cantidad_total.get();
    }

    public StringProperty cantidad_totalProperty() {
        return cantidad_total;
    }

    public void setCantidad_total(String cantidad_total) {
        this.cantidad_total.set(cantidad_total);
    }

    public int getIdMarcas_alimento() {
        return idMarcas_alimento.get();
    }

    public IntegerProperty idMarcas_alimentoProperty() {
        return idMarcas_alimento;
    }

    public void setIdMarcas_alimento(int idMarcas_alimento) {
        this.idMarcas_alimento.set(idMarcas_alimento);
    }
}
