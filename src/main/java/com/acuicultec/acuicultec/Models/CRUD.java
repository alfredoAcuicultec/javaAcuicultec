package com.acuicultec.acuicultec.Models;
//import javafx.beans.value.ObservableBooleanValue;
import javafx.collections.ObservableList;

/**
 * Interfaz CRUD para operaciones básicas de base de datos.
 *
 * @param <T> el tipo de objeto con el que se realizarán las operaciones CRUD.
 */
public interface CRUD<T> {
    /**
     * Obtiene una lista observable de datos basada en una cadena de consulta.
     *
     * @param cad la cadena de consulta para filtrar los datos.
     * @return una lista observable de objetos del tipo T.
     */
    ObservableList<T> getData(String cad);

    /**
     * Inserta un nuevo dato en la base de datos.
     *
     * @param data el objeto del tipo T a insertar.
     * @return true si la inserción fue exitosa, false en caso contrario.
     */
    Boolean insert(T data);

    /**
     * Actualiza un dato existente en la base de datos.
     *
     * @param data el objeto del tipo T a actualizar.
     * @return true si la actualización fue exitosa, false en caso contrario.
     */
    Boolean update(T data);

    /**
     * Elimina un dato de la base de datos.
     *
     * @param data el objeto del tipo T a eliminar.
     * @return true si la eliminación fue exitosa, false en caso contrario.
     */
    Boolean delete(T data);
}
