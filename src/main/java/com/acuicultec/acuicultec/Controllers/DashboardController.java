package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.MainApplication;
import io.github.palexdev.materialfx.controls.MFXRectangleToggleNode;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {
    @FXML
    private BorderPane pnlContenido;


    @FXML
    private void handleExit(){
        MainApplication.stage.close();
    }
    @FXML
    private void handleButtonAlimentadoresClick() {
        loadFXML("alimentador.fxml");
    }

    @FXML
    private void handleButtonEstanquesClick(){
        loadFXML("estanques.fxml");
    }

    @FXML
    private void handleButtonSondasClick(){
        loadFXML("sondas.fxml");
    }
    @FXML
    private void handleButtonMonitoresClick(){
        loadFXML("monitores.fxml");
    }
    @FXML
    private void handleButtonClasificacionClick(){
        loadFXML("clasificacion.fxml");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }


    private void loadFXML(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("fxml/" + fxml));
            BorderPane newPane = loader.load();
            pnlContenido.getChildren().clear();
            pnlContenido.setCenter(newPane);
        } catch (IOException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
