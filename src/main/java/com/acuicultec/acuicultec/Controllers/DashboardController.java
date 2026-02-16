package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import com.acuicultec.acuicultec.Classes.Constants;
import com.acuicultec.acuicultec.Classes.Shorcut;
import com.acuicultec.acuicultec.MainApplication;
//import com.sun.tools.javac.Main;
import io.github.palexdev.materialfx.controls.MFXCheckbox;
import io.github.palexdev.materialfx.controls.MFXRectangleToggleNode;
//import io.github.palexdev.materialfx.controls.MFXToggleButton;
import javafx.application.Platform;
//import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
//import javafx.scene.image.ImageView;
//import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
//import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
//import lombok.Getter;


import java.awt.*;
import java.io.File;
import java.io.IOException;
//import java.net.ConnectException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Clase controladora para la vista del panel de control.
 * Maneja la inicialización de la vista del tablero y las acciones desencadenadas por varios botones.
 * Responsable de cargar diferentes archivos FXML en el panel de contenido principal en función de los clics en los botones.
 */

public class DashboardController implements Initializable {

    @FXML
    private BorderPane pnlContenido;
    
    @FXML
    private MFXCheckbox cbOnlyLocal;

    public static MFXCheckbox cbOnlyLocalStatic;
    
    @FXML
    private void onHandleOnlyLocal(){
        Constants.setOnlyLocal(cbOnlyLocal.isSelected());
    }

    @FXML
    private void handleButtonMaximize(){
        MainApplication.stage.setMaximized(!MainApplication.stage.isMaximized());
    }

    @FXML private MFXRectangleToggleNode btnAlimentadores;
    @FXML
    private void handleExit(){
        MainApplication.stage.close();
    }
    @FXML
    private void handleButtonAlimentadoresClick() {
        loadFXML("alimentador.fxml");
    }

    @FXML
    private void onHandleAbrirTransacciones() throws IOException {
        String currentDir = System.getProperty("user.dir");
        Desktop desktop = Desktop.getDesktop();
        File dir = new File(currentDir + "/logs");
        if (dir.exists()) {
            desktop.open(dir);
        } else {
            dir.mkdirs();
            onHandleAbrirTransacciones();
            System.out.println("El directorio no existe.");
        }
    }




    @FXML
    private void onHandleAbrirConfiguracion(){
        try {
            FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("fxml/configuracion.fxml"));
            Parent dialogContent = loader.load();
            Stage dialogStage = new Stage();
            dialogStage.initModality(Modality.APPLICATION_MODAL); // Makes it a modal dialog
            dialogStage.setTitle("Configuration");
            Scene dialogScene = new Scene(dialogContent);
            dialogStage.setScene(dialogScene);
            dialogStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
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
        loadFXML("prueba4.fxml");
    }

    @SuppressWarnings("incomplete-switch")
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        MainApplication.stage.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (!event.isControlDown()) return;
            switch (event.getCode()){
                case DIGIT1 -> handleButtonAlimentadoresClick();
                case DIGIT2 -> handleButtonEstanquesClick();
                case DIGIT3 -> handleButtonSondasClick();
                case DIGIT4 -> handleButtonMonitoresClick();
                case DIGIT5 -> handleButtonClasificacionClick();
            }
        });
        new Timer().schedule(new TimerTask() {
            @Override
            public void run() {
                Platform.runLater(() -> {
                    cbOnlyLocalStatic = cbOnlyLocal;
                    ConnectionBD.getConexionCloud();
                    handleButtonAlimentadoresClick();
                });
            }
        }, 500);
    }



    /**
     * Cambiar de  panel de contenido principal a través de la carga de un archivo FXML.
     * @param fxml nombre del archivo
     */
    private void loadFXML(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("fxml/" + fxml));
            BorderPane newPane = loader.load();
            Scene scene = pnlContenido.getScene();
            if (scene != null) {
                scene.getAccelerators().clear();
            }
            pnlContenido.getChildren().clear();
            pnlContenido.setCenter(newPane);

            Object controller = loader.getController();
            if (controller instanceof Shorcut) {
                ((Shorcut) controller).setupShortcuts(pnlContenido.getScene());
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
