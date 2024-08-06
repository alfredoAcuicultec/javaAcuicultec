package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Classes.Dialog;
import com.acuicultec.acuicultec.MainApplication;
import com.acuicultec.acuicultec.Models.Alimentadores;
import com.acuicultec.acuicultec.Models.AlimentadoresDAO;
import com.acuicultec.acuicultec.Models.Estanques;
import com.acuicultec.acuicultec.Models.EstanquesDAO;
import io.github.palexdev.materialfx.controls.*;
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
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.WindowEvent;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class EstanquesController implements Initializable {

    ObservableList<Estanques> obser = FXCollections.observableArrayList();
    @FXML private BorderPane parentEstanques;
    @FXML private MFXPaginatedTableView<Estanques> tblEstanques;
    @FXML private MFXTextField txtBusqueda;
    @FXML private MFXButton btnAgregar;




    public AgregarEstanqueController handlebtnAgregarEstanque(boolean update) {
        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("fxml/agregar_estanque.fxml"));
        Node newPane = null;
        try {
            newPane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        MFXGenericDialog dialogContent = MFXGenericDialogBuilder.build()
                .setContent(newPane)
                .setHeaderText(!update ? "AGREGAR ESTANQUE" : "MODIFICAR ESTANQUE")
                .get();
        MFXStageDialog dialog = MFXGenericDialogBuilder.build(dialogContent)
                .toStageDialogBuilder()
                .initOwner(MainApplication.stage)
                .initModality(Modality.APPLICATION_MODAL)
                .setDraggable(true)
                .setTitle(!update ? "AGREGAR ESTANQUE" : "MODIFICAR ESTANQUE")
                .setScrimPriority(ScrimPriority.WINDOW)
                .setOwnerNode(parentEstanques)
                .setScrimOwner(true)
                .get();

        dialog.getScene().getWindow().addEventFilter(WindowEvent.WINDOW_HIDDEN, event -> {
            loadTableData(txtBusqueda.getText());
        });

        dialog.showDialog();

        return loader.getController();
    }

    private void initTable(){

        MFXTableColumn<Estanques> estadoColumn = new MFXTableColumn<>("Estado", false);
        MFXTableColumn<Estanques> capacidadColumn = new MFXTableColumn<>("Capacidad", false);
        MFXTableColumn<Estanques> densidadColumn = new MFXTableColumn<>("Densidad", false);
        MFXTableColumn<Estanques> tipoColumn = new MFXTableColumn<>("Tipo", false);
        MFXTableColumn<Estanques> accionesColumn = new MFXTableColumn<>("Acciones", false);
        MFXTableColumn<Estanques> dataColumn = new MFXTableColumn<>("Estanque", false);
        dataColumn.setRowCellFactory(data -> {
            MFXTableRowCell<Estanques, String> cell;
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fxml/panelInfo.fxml"));
                Node customNode = fxmlLoader.load();
                Label lblNombre = (Label) customNode.lookup("#lblNombre");
                Label lblZona = (Label) customNode.lookup("#lblMAC");

                cell = new MFXTableRowCell<>(estanque -> {
                    lblNombre.setText(estanque.getNombre());
                    String cad = "Z ";
                    if (estanque.getIdClasificacion1() != 0){
                        cad += estanque.getIdClasificacion1() + "-";
                    }
                    if (estanque.getIdClasificacion2() != 0){
                        cad += estanque.getIdClasificacion2() + "-";
                    }
                    if (estanque.getIdClasificacion3() != 0){
                        cad += estanque.getIdClasificacion3() + "-";
                    }
                    if (estanque.getIdClasificacion4() != 0){
                        cad += estanque.getIdClasificacion4() + "-";
                    }
                    if (estanque.getIdClasificacion5() != 0){
                        cad += estanque.getIdClasificacion5() + "-";
                    }
                    cad = cad.substring(0, cad.length() - 1);
                    lblZona.setText(cad);
                    return "";
                });
                cell.setGraphic(customNode);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return cell;
        });


        accionesColumn.setRowCellFactory(x -> {
            MFXTableRowCell<Estanques, String> cell;
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fxml/panelAcciones.fxml"));
                Node customNode = fxmlLoader.load();
                ImageView btnEeditar = (ImageView) customNode.lookup("#btnEditar");
                ImageView btnEliminar = (ImageView) customNode.lookup("#btnEliminar");
                cell = new MFXTableRowCell<>(estanque -> {
                    btnEeditar.setOnMouseClicked(event -> {
                        AgregarEstanqueController controlador = handlebtnAgregarEstanque(true);
                        controlador.setUpdateAlimentador(estanque);

                    });
                    btnEliminar.setOnMouseClicked(event -> {
                        Dialog.generateDialog(MainApplication.stage, parentEstanques,
                                Dialog.TypeDialog.WARNING, "¿Estas seguro que desea eliminar el alimentador?\n\n"
                                        + "Nombre: " + estanque.getNombre(), "Confirmar eliminación",
                                () -> {
                                    Boolean isOk = EstanquesDAO.getInstance().delete(estanque);
                                    if (!isOk)
                                        new Alert(Alert.AlertType.ERROR, "Error al eliminar!").showAndWait();
                                    else
                                        loadTableData(txtBusqueda.getText());
                                }
                        );
                    });
                    return "";
                });

                cell.setGraphic(customNode);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return cell;
        });



        estadoColumn.setRowCellFactory(x -> new MFXTableRowCell<>(estanq -> estanq.getEstado() != null ? estanq.getEstado().name().equals("I") ? "Inactivo" : "Activo" : ""));
        capacidadColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getCapacidad));
        densidadColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getDensidad));
        tipoColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getTipo));
//        accionesColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getTipo));

        tblEstanques.getTableColumns().addAll(dataColumn, estadoColumn, capacidadColumn, densidadColumn, tipoColumn, accionesColumn);

        tblEstanques.setTableRowFactory(tv -> {
            MFXTableRow<Estanques> row = new MFXTableRow<>(tblEstanques, tv);
            row.setPrefHeight(45);
            return row;
        });
    }
    private void loadTableData(String cad){
        obser.clear();
        obser = EstanquesDAO.getInstance().getData(cad);
//        for (Estanques x : obser){
//            System.out.println(x.getClasificacion());
//        }
        tblEstanques.setItems(obser);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        btnAgregar.setOnMouseClicked(x -> {
            handlebtnAgregarEstanque(false);
        });
        initTable();
        loadTableData("");
//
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
