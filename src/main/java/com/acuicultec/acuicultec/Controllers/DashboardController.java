package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.MainApplication;
import com.sun.tools.javac.Main;
import io.github.palexdev.materialfx.controls.MFXRectangleToggleNode;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * Clase controladora para la vista del panel de control.
 * Maneja la inicialización de la vista del tablero y las acciones desencadenadas por varios botones.
 * Responsable de cargar diferentes archivos FXML en el panel de contenido principal en función de los clics en los botones.
 */
public class DashboardController implements Initializable {
    @FXML
    private BorderPane pnlContenido;

    @FXML
    private void handleButtonMaximize(){
        MainApplication.stage.setMaximized(!MainApplication.stage.isMaximized());
    }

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

    /**
     * Cambiar de  panel de contenido principal a través de la carga de un archivo FXML.
     * @param fxml nombre del archivo
     */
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
