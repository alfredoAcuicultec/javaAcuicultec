package com.acuicultec.acuicultec.Classes;

import com.acuicultec.acuicultec.Models.Clasificacion;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.TextFieldTreeCell;

/**
 * Implementación personalizada de TreeCell para objetos de Clasificación que permite editar el nombre del objeto en un TextField dentro del TreeCell.
 * Sobrescribe los métodos startEdit, cancelEdit y commitEdit para manejar la funcionalidad de edición.
 */
public class ClasificacionTreeCell extends TextFieldTreeCell<Clasificacion> {

    public ClasificacionTreeCell() {
        super();
    }

    @Override
    public void startEdit() {
        super.startEdit();
        if (getItem() != null) {
            Clasificacion temp = getItem();
//            Clasificacion copia = temp.copia();

            TextField textField = new TextField(temp.getNombre());
            setGraphic(textField);
            textField.requestFocus();
            textField.positionCaret(temp.getNombre().length());
            textField.setOnAction(event -> {
                temp.setNombre(textField.getText());
                commitEdit(temp);
            });

        }
    }

    @Override
    public void cancelEdit() {
        super.cancelEdit();
        setText((getItem() != null ? getItem().getNombre() : ""));
        setGraphic(null);
    }

    @Override
    public void commitEdit(Clasificacion newValue) {
        super.commitEdit(newValue);
        setText(newValue.getNombre());
        setGraphic(null);
    }

}
