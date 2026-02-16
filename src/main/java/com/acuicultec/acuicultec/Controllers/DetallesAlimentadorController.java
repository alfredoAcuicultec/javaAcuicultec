package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Models.Alimentadores;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DetallesAlimentadorController {

    @FXML private Label lblIdAlimentador;
    @FXML private Label lblNombre;
    @FXML private Label lblMAC;
    @FXML private Label lblCapacidad;
    @FXML private Label lblBateria;
    @FXML private Label lblSenal;
    @FXML private Label lblPanel;
    @FXML private Label lblIdRutina;
    @FXML private Label lblIdEstanque;
    @FXML private Label lblEstanque;
    @FXML private Label lblIdAlimento;
    @FXML private Label lblMonitor;
    @FXML private Label lblIdAlimentador_disp;
    

    public void setAlimentador(Alimentadores alimentador) {
        lblIdAlimentador.setText(String.valueOf(alimentador.getIdAlimentador()));
        lblNombre.setText(alimentador.getNombre());
        lblMAC.setText(alimentador.getMAC());
        lblCapacidad.setText(alimentador.getCapacidad() + " KG");
        lblBateria.setText(alimentador.getBateria() + " %");
        lblSenal.setText(alimentador.getSenal() + " %");
        lblPanel.setText(alimentador.getPanel());
        lblIdRutina.setText(String.valueOf(alimentador.getIdRutina()));
        lblIdEstanque.setText(String.valueOf((alimentador.getIdEstanque())));
        lblEstanque.setText(alimentador.getEstanqueObject().getNombre());
        lblMonitor.setText(alimentador.getMonitorObject().getIdMonitor_disp());
        lblIdAlimento.setText(String.valueOf(alimentador.getIdAlimento()));
        lblIdAlimentador_disp.setText(alimentador.getIdAlimentador_disp());

    }
}
