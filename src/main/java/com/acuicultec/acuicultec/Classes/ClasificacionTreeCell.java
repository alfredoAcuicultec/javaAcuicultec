package com.acuicultec.acuicultec.Classes;

import com.acuicultec.acuicultec.Models.Clasificacion;
import javafx.geometry.Point2D;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.TextFieldTreeCell;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.util.StringConverter;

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
        setText(getItem().getNombre());
        setGraphic(null);
    }

    @Override
    public void commitEdit(Clasificacion newValue) {
        super.commitEdit(newValue);
        setText(newValue.getNombre());
        setGraphic(null);
    }

}
