package com.acuicultec.acuicultec.Models;
import javafx.beans.value.ObservableBooleanValue;
import javafx.collections.ObservableList;

public interface CRUD<T> {
    ObservableList<T> getData(String cad);

    Boolean insert(T data);
    Boolean update(T data);
    Boolean delete(T data);
}
