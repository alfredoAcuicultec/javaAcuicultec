package com.acuicultec.acuicultec.Models;

/**
 * La clase `Clasificacion` representa una estructura jerárquica con propiedades
 * observables.
 * Utiliza propiedades de JavaFX para permitir la vinculación de datos y la
 * observación de cambios.
 */

public class Clasificacion {
    private int idClasificacion;
    private String nombre;
    private boolean activo;
    private int idPadre;
    private int idTabla; // indica en qué tabla está (1..5)

    @Override
    public String toString() {
        return nombre == null ? "" : nombre;
    }

    // Getters y setters
    public int getIdClasificacion() {
        return idClasificacion;
    }

    public void setIdClasificacion(int idClasificacion) {
        this.idClasificacion = idClasificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getIdPadre() {
        return idPadre;
    }

    public void setIdPadre(int idPadre) {
        this.idPadre = idPadre;
    }

    public int getIdTabla() {
        return idTabla;
    }

    public void setIdTabla(int idTabla) {
        this.idTabla = idTabla;
    }
}