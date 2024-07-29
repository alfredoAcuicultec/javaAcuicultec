package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.MainApplication;
import com.acuicultec.acuicultec.Models.Estanques;
import com.acuicultec.acuicultec.Models.EstanquesDAO;
import com.acuicultec.acuicultec.Models.Sondas;
import com.acuicultec.acuicultec.Models.SondasDAO;
import io.github.palexdev.materialfx.controls.MFXPaginatedTableView;
import io.github.palexdev.materialfx.controls.MFXTableColumn;
import io.github.palexdev.materialfx.controls.MFXTableView;
import io.github.palexdev.materialfx.controls.MFXTextField;
import io.github.palexdev.materialfx.controls.cell.MFXTableRowCell;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialog;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialogBuilder;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
import io.github.palexdev.materialfx.enums.ScrimPriority;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class SondasController implements Initializable {

    ObservableList<Sondas> obser = FXCollections.observableArrayList();
    @FXML
    private BorderPane parentSondas;

    @FXML
    private MFXTableView<Sondas> tblSondas;

    @FXML
    private MFXTextField txtBusqueda;

    public void handleBtnAgregarSonda() throws IOException {

        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("fxml/agregar_sonda.fxml"));
        Node newPane = loader.load();
        MFXGenericDialog dialogContent = MFXGenericDialogBuilder.build()
                .setContent(newPane)
                .setHeaderText("Agregar Sonda")
                .get();
        MFXStageDialog dialog = MFXGenericDialogBuilder.build(dialogContent)
                .toStageDialogBuilder()
                .initOwner(MainApplication.stage)
                .initModality(Modality.APPLICATION_MODAL)
                .setDraggable(true)
                .setTitle("Dialogo agregar sonda")
                .setScrimPriority(ScrimPriority.WINDOW)
                .setOwnerNode(parentSondas)
                .setScrimOwner(true)
                .get();
        dialog.showDialog();
    }

    private void initTable(){
        MFXTableColumn<Sondas> identificadorColumn = new MFXTableColumn<>("ID Sonda", false);
        MFXTableColumn<Sondas> macColumn = new MFXTableColumn<>("MAC", false);
        MFXTableColumn<Sondas> numeroColumn = new MFXTableColumn<>("Capcidad", false);
        MFXTableColumn<Sondas> identificaColumn = new MFXTableColumn<>("Identifica", false);
        MFXTableColumn<Sondas> accionesColumn = new MFXTableColumn<>("Acciones", false);


        identificadorColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getIdentificador));
        macColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getMac));
        numeroColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getNumero));
//        accionesColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getTipo));

        tblSondas.getTableColumns().addAll(identificadorColumn, macColumn, numeroColumn);
    }
    private void loadTableData(String cad){
        obser.clear();
        obser = SondasDAO.getInstance().getData(cad);
        tblSondas.setItems(obser);
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initTable();
        loadTableData("");
        ImageView btnBuscar = new ImageView(new Image(String.valueOf(MainApplication.class.getResource("images/search.png"))));
        btnBuscar.setCursor(Cursor.HAND);
        btnBuscar.setFitHeight(24);
        btnBuscar.setFitWidth(24);
        btnBuscar.setOnMouseClicked(e ->  loadTableData(txtBusqueda.getText()));
        VBox vbox = new VBox(btnBuscar); // Coloca el StackPane dentro de un VBox
        vbox.setAlignment(Pos.CENTER);
        vbox.setCursor(Cursor.HAND);
        vbox.setPrefHeight(40);
        vbox.setOnMouseClicked(e -> loadTableData(txtBusqueda.getText()));
        txtBusqueda.setTrailingIcon(vbox);
        txtBusqueda.setOnKeyReleased(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER) loadTableData(txtBusqueda.getText());
        });
    }
}
