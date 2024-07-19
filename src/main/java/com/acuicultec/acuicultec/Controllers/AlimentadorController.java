package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.MainApplication;
import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.controls.MFXTextField;
import io.github.palexdev.materialfx.dialogs.MFXDialogs;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialog;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialogBuilder;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
import io.github.palexdev.materialfx.enums.ScrimPriority;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AlimentadorController implements Initializable {


    @FXML
    private GridPane parentDialogAlimentador;

    @FXML
    private BorderPane parentAlimentador;

    @FXML
    private MFXTextField txtBusqueda;

    @FXML
    private MFXButton btnAgregar;

    public void handlebtnAgregarOnAction() throws IOException {

        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("fxml/agregar_alimentador.fxml"));
        Node newPane = loader.load();
        MFXGenericDialog dialogContent = MFXGenericDialogBuilder.build()
                .setContent(newPane)
                .setHeaderText("Agregar Alimentador")
                .get();
        MFXStageDialog dialog = MFXGenericDialogBuilder.build(dialogContent)
                .toStageDialogBuilder()
                .initOwner(MainApplication.stage)
                .initModality(Modality.APPLICATION_MODAL)
                .setDraggable(true)
                .setTitle("Dialogo agregar alimentador")
                .setScrimPriority(ScrimPriority.WINDOW)
                .setOwnerNode(parentAlimentador)
                .setScrimOwner(true)
                .get();
        dialog.showDialog();
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
