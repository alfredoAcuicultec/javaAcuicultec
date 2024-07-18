package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.MainApplication;
import com.sun.tools.javac.Main;
import io.github.palexdev.materialfx.controls.MFXButton;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {

    @FXML
    private MFXButton button;

    @FXML
    private CheckBox remember;


    @FXML
    private void handleButtonClick() {
        MainApplication.changeScene("dashboard.fxml");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}