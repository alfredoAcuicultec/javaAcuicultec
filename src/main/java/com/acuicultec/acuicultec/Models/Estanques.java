package com.acuicultec.acuicultec.Models;

import javafx.beans.property.*;

public class Estanques {

    public enum EstadoEstanque {
        I, A
    }
    public enum TipoEstanque {
        T, H
    }

    private IntegerProperty idEstanque = new SimpleIntegerProperty();
    private StringProperty nombre = new SimpleStringProperty();
    private StringProperty capacidad = new SimpleStringProperty();
    private ObjectProperty<EstadoEstanque> estado = new SimpleObjectProperty<>();
    private StringProperty densidad = new SimpleStringProperty();
    private IntegerProperty idClasificacion1 = new SimpleIntegerProperty();
    private IntegerProperty idClasificacion2 = new SimpleIntegerProperty();
    private IntegerProperty idClasificacion3 = new SimpleIntegerProperty();
    private IntegerProperty idClasificacion4 = new SimpleIntegerProperty();
    private IntegerProperty idClasificacion5 = new SimpleIntegerProperty();
    private ObjectProperty<TipoEstanque> tipo = new SimpleObjectProperty<>();
    private DoubleProperty hectarea = new SimpleDoubleProperty();

    public int getIdEstanque() {
        return idEstanque.get();
    }

    public IntegerProperty idEstanqueProperty() {
        return idEstanque;
    }

    public void setIdEstanque(int idEstanque) {
        this.idEstanque.set(idEstanque);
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

    public EstadoEstanque getEstado() {
        return estado.get();
    }

    public ObjectProperty<EstadoEstanque> estadoProperty() {
        return estado;
    }

    public void setEstado(EstadoEstanque estado) {
        this.estado.set(estado);
    }

    public String getDensidad() {
        return densidad.get();
    }

    public StringProperty densidadProperty() {
        return densidad;
    }

    public void setDensidad(String densidad) {
        this.densidad.set(densidad);
    }

    public int getIdClasificacion1() {
        return idClasificacion1.get();
    }

    public IntegerProperty idClasificacion1Property() {
        return idClasificacion1;
    }

    public void setIdClasificacion1(int idClasificacion1) {
        this.idClasificacion1.set(idClasificacion1);
    }

    public int getIdClasificacion2() {
        return idClasificacion2.get();
    }

    public IntegerProperty idClasificacion2Property() {
        return idClasificacion2;
    }

    public void setIdClasificacion2(int idClasificacion2) {
        this.idClasificacion2.set(idClasificacion2);
    }

    public int getIdClasificacion3() {
        return idClasificacion3.get();
    }

    public IntegerProperty idClasificacion3Property() {
        return idClasificacion3;
    }

    public void setIdClasificacion3(int idClasificacion3) {
        this.idClasificacion3.set(idClasificacion3);
    }

    public int getIdClasificacion4() {
        return idClasificacion4.get();
    }

    public IntegerProperty idClasificacion4Property() {
        return idClasificacion4;
    }

    public void setIdClasificacion4(int idClasificacion4) {
        this.idClasificacion4.set(idClasificacion4);
    }

    public int getIdClasificacion5() {
        return idClasificacion5.get();
    }

    public IntegerProperty idClasificacion5Property() {
        return idClasificacion5;
    }

    public void setIdClasificacion5(int idClasificacion5) {
        this.idClasificacion5.set(idClasificacion5);
    }

    public TipoEstanque getTipo() {
        return tipo.get();
    }

    public ObjectProperty<TipoEstanque> tipoProperty() {
        return tipo;
    }

    public void setTipo(TipoEstanque tipo) {
        this.tipo.set(tipo);
    }

    public double getHectarea() {
        return hectarea.get();
    }

    public DoubleProperty hectareaProperty() {
        return hectarea;
    }

    public void setHectarea(double hectarea) {
        this.hectarea.set(hectarea);
    }
}
