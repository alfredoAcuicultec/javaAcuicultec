package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Models.Estanques;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DetallesEstanqueController {

    @FXML private Label lblIdAlimentador;
    @FXML private Label lblNombre;
    @FXML private Label lblClasificacion;
    @FXML private Label lblCapacidad;
    @FXML private Label lblEstado;
    @FXML private Label lblDensidad;
    @FXML private Label lblIdClasificacion1;
    @FXML private Label lblIdClasificacion2;
    @FXML private Label lblIdClasificacion3;
    @FXML private Label lblIdClasificacion4;
    @FXML private Label lblIdClasificacion5;
    @FXML private Label lblIdRutina;
    @FXML private Label lblIdEstanque;

    public void setEstanque(Estanques estanques) {
        lblIdAlimentador.setText(String.valueOf(estanques.getIdEstanque()));
        lblNombre.setText(estanques.getNombre());
        lblClasificacion.setText(estanques.getClasificacion());
        lblCapacidad.setText(estanques.getCapacidad() + " KG");
        lblEstado.setText(estanques.getEstado() + " %");
        lblDensidad.setText(estanques.getDensidad() + " %");
        lblIdClasificacion1.setText(String.valueOf(estanques.getIdClasificacion1()));
        lblIdClasificacion2.setText(String.valueOf(estanques.getIdClasificacion2()));
        lblIdClasificacion3.setText(String.valueOf(estanques.getIdClasificacion3()));
        lblIdClasificacion4.setText(String.valueOf(estanques.getIdClasificacion4()));
        lblIdClasificacion5.setText(String.valueOf(estanques.getIdClasificacion5()));
        lblIdRutina.setText(String.valueOf(estanques.getTipo()));
        lblIdEstanque.setText(String.valueOf((estanques.getHectarea())));
    }
}