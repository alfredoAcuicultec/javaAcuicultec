package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.MainApplication;
import com.acuicultec.acuicultec.Models.Estanques;
import com.acuicultec.acuicultec.Models.EstanquesDAO;
import io.github.palexdev.materialfx.controls.MFXPaginatedTableView;
import io.github.palexdev.materialfx.controls.MFXTableColumn;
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

public class EstanquesController implements Initializable {

    ObservableList<Estanques> obser = FXCollections.observableArrayList();
    @FXML
    private BorderPane parentEstanques;

    @FXML
    private MFXPaginatedTableView<Estanques> tblEstanques;

    @FXML
    private MFXTextField txtBusquedaa;



    public void handlebtnAgregarEstanqueOnAction() throws IOException {

        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("fxml/agregar_estanque.fxml"));
        Node newPane = loader.load();
        MFXGenericDialog dialogContent = MFXGenericDialogBuilder.build()
                .setContent(newPane)
                .setHeaderText("Agregar Estanque")
                .get();
        MFXStageDialog dialog = MFXGenericDialogBuilder.build(dialogContent)
                .toStageDialogBuilder()
                .initOwner(MainApplication.stage)
                .initModality(Modality.APPLICATION_MODAL)
                .setDraggable(true)
                .setTitle("Dialogo agregar estanque")
                .setScrimPriority(ScrimPriority.WINDOW)
                .setOwnerNode(parentEstanques)
                .setScrimOwner(true)
                .get();
        dialog.showDialog();
    }

    private void initTable(){
        MFXTableColumn<Estanques> nombreColumn = new MFXTableColumn<>("Nombre", false);
        MFXTableColumn<Estanques> estadoColumn = new MFXTableColumn<>("Estado", false);
        MFXTableColumn<Estanques> capacidadColumn = new MFXTableColumn<>("Capcidad", false);
        MFXTableColumn<Estanques> densidadColumn = new MFXTableColumn<>("Densidad", false);
        MFXTableColumn<Estanques> tipoColumn = new MFXTableColumn<>("Tipo", false);
        MFXTableColumn<Estanques> accionesColumn = new MFXTableColumn<>("Acciones", false);


        nombreColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getNombre));
        estadoColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getEstado));
        capacidadColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getCapacidad));
        densidadColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getDensidad));
        tipoColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getTipo));
//        accionesColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getTipo));

        tblEstanques.getTableColumns().addAll(nombreColumn, estadoColumn, capacidadColumn, densidadColumn, tipoColumn);
    }
    private void loadTableData(String cad){
        obser.clear();
        obser = EstanquesDAO.getInstance().getData(cad);
        tblEstanques.setItems(obser);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initTable();
        loadTableData("");

        ImageView btnBuscar = new ImageView(new Image(String.valueOf(MainApplication.class.getResource("images/search.png"))));
        btnBuscar.setCursor(Cursor.HAND);
        btnBuscar.setFitHeight(24);

        btnBuscar.setFitWidth(24);
        btnBuscar.setOnMouseClicked(e ->  loadTableData(txtBusquedaa.getText()));
        VBox vbox = new VBox(btnBuscar); // Coloca el StackPane dentro de un VBox
        vbox.setAlignment(Pos.CENTER);
        vbox.setCursor(Cursor.HAND);
        vbox.setPrefHeight(40);
        vbox.setOnMouseClicked(e -> loadTableData(txtBusquedaa.getText()));
        txtBusquedaa.setTrailingIcon(vbox);
        txtBusquedaa.setOnKeyReleased(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER) loadTableData(txtBusquedaa.getText());
        });
    }
}
