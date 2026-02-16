/* 
package com.acuicultec.acuicultec.Models;

import javafx.beans.property.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.LinkedList;


/**
 * La clase `Clasificacion` representa una estructura jerárquica con propiedades observables.
 * Utiliza propiedades de JavaFX para permitir la vinculación de datos y la observación de cambios.
 *
public class Clasificacion {


    private IntegerProperty idClasificacion         = new SimpleIntegerProperty();
    private StringProperty  nombre                  = new SimpleStringProperty();
    private BooleanProperty activo                  = new SimpleBooleanProperty(true);
    private IntegerProperty idPadre                   = new SimpleIntegerProperty();
    @Getter @Setter
    private Clasificacion padre;
    @Getter @Setter
    private ArrayList<Clasificacion> hijos;
    @Getter @Setter
    private ArrayList<Clasificacion> hermanos;
    @Getter @Setter
    private int idTabla;
    @Getter @Setter
    private String tree;


    public Clasificacion() {
        hijos = new ArrayList<>();
    }

    /**
     * Constructor que inicializa todas las propiedades de la clase.
     *
     * @param idClasificacion Identificador de la clasificación.
     * @param nombre Nombre de la clasificación.
     * @param activo Estado de actividad de la clasificación.
     * @param idPadre Identificador del padre de la clasificación.
     * @param padre Objeto Clasificacion que representa al padre.
     * @param hijos Lista de objetos Clasificacion que representan a los hijos.
     * @param hermanos Lista de objetos Clasificacion que representan a los hermanos.
     *
    public Clasificacion(int idClasificacion, String nombre, boolean activo, int idPadre, Clasificacion padre, ArrayList<Clasificacion> hijos, ArrayList<Clasificacion> hermanos) {
        setIdClasificacion(idClasificacion);
        setNombre(nombre);
        setActivo(activo);
        setIdPadre(idPadre);
        setPadre(padre);
        setHijos(hijos);
        setHermanos(hermanos);

    }

    /**
     * Crea una copia de la instancia actual de Clasificacion.
     *
     * @return Una nueva instancia de Clasificacion con los mismos valores.
     * @deprecated Utiliza el constructor
     *
    public Clasificacion copia(){
        return new Clasificacion(this.getIdClasificacion(), this.getNombre(), this.isActivo(), this.getIdPadre(), this.padre, this.hijos, this.hermanos);
    }

    @Override
    public String toString(){
        return nombre.get();
    }
    public int getIdPadre() {
        return idPadre.get();
    }

    public IntegerProperty idPadreProperty() {
        return idPadre;
    }

    public void setIdPadre(int idPadre) {
        this.idPadre.set(idPadre);
    }

    public int getIdClasificacion() {
        return idClasificacion.get();
    }

    public IntegerProperty idClasificacionProperty() {
        return idClasificacion;
    }

    public void setIdClasificacion(int idClasificacion) {
        this.idClasificacion.set(idClasificacion);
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

    public boolean isActivo() {
        return activo.get();
    }

    public BooleanProperty activoProperty() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo.set(activo);
    }
}
*/