package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import com.acuicultec.acuicultec.Classes.Constants;
import com.acuicultec.acuicultec.MainApplication;
import com.acuicultec.acuicultec.Models.Alimentadores;
import com.acuicultec.acuicultec.Models.AlimentadoresDAO;
import com.acuicultec.acuicultec.Models.Estanques;
import io.github.palexdev.materialfx.controls.*;
import io.github.palexdev.materialfx.controls.cell.MFXTableRowCell;
import io.github.palexdev.materialfx.dialogs.MFXDialogs;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialog;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialogBuilder;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
import io.github.palexdev.materialfx.enums.ScrimPriority;
import io.github.palexdev.materialfx.filter.BooleanFilter;
import io.github.palexdev.materialfx.filter.EnumFilter;
import io.github.palexdev.materialfx.filter.IntegerFilter;
import io.github.palexdev.materialfx.filter.StringFilter;
import io.github.palexdev.materialfx.utils.others.observables.When;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;

import javafx.stage.Modality;


import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class AlimentadorController implements Initializable {

    ObservableList<Alimentadores> obser = FXCollections.observableArrayList();

    @FXML
    private BorderPane parentAlimentador;
    @FXML
    private MFXTextField txtBusqueda;

    @FXML
    private MFXButton btnAgregar;

    @FXML
    private Label lblCantidad;

    @FXML
    private MFXTableView<Alimentadores> tblAlimentador;

    @FXML
    public void handlebtnAgregarAlimentadorOnAction() throws IOException {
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

    private void loadDataTable(String cad){
        obser.clear();
        obser = AlimentadoresDAO.getInstance().getData(cad);

        tblAlimentador.setItems(obser);

        int cant = obser.stream().mapToInt(Alimentadores::getSenal).sum();
        lblCantidad.setText(cant + " alimentadores activos");

    }

    private void initTable(){
        MFXTableColumn<Alimentadores> monitorColumn = new MFXTableColumn<>("Monitor", false);
        MFXTableColumn<Alimentadores> estanqueColumn = new MFXTableColumn<>("Estanque", false);
        MFXTableColumn<Alimentadores> suministroColumn = new MFXTableColumn<>("Suministro", false);
        MFXTableColumn<Alimentadores> capacidadColumn = new MFXTableColumn<>("Capacidad", false);
        MFXTableColumn<Alimentadores> accionesColumn = new MFXTableColumn<>("Acciones", false);
        MFXTableColumn<Alimentadores> actionColumn = new MFXTableColumn<>("Alimentador", false);
        actionColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Alimentadores::getNombre) {{
            setAlignment(Pos.CENTER);
//            System.out.println(x.getIdAlimentador());
        }});


        accionesColumn.setRowCellFactory(alimentador -> {
            MFXTableRowCell<Alimentadores, String> cell = new MFXTableRowCell<>(Alimentadores::getEmpty);
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fxml/panelAcciones.fxml"));
                fxmlLoader.setController(new Object() {
                    @FXML private ImageView btnEliminar;
                    @FXML private ImageView btnEditar;
                    @FXML
                    private void initialize() {
                        btnEliminar.setOnMouseClicked(c -> {
                            System.out.println("Eliminar, " + alimentador.getIdAlimentador());
                        });
                        btnEditar.setOnMouseClicked(c -> {
                            System.out.println("Editar");
                        });
                    }
                });
                Node customNode = fxmlLoader.load();
                cell.setGraphic(customNode);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return cell;
        });

//        actionColumn.setRowCellFactory(data -> {
//            MFXTableRowCell<Alimentadores, String> cell = new MFXTableRowCell<>(Alimentadores::getMAC);
//            try {
//                FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fxml/panelInfo.fxml"));
//
//
//                Node customNode = fxmlLoader.load();
//
//                Label lblNombre = (Label) customNode.lookup("#lblNombre");
//                Label lblMAC = (Label) customNode.lookup("#lblMAC");
//
////                miBoton.setOnAction(e -> {
////                    // Lógica del botón aquí
////                });
////                System.out.println(alimentador.getIdAlimentador());
//                lblNombre.setText(Alimentadores::getNombre);
//                lblMAC.setText(data.getMAC());
//
////                fxmlLoader.setController(new Object() {
////                    @FXML
////                    private Label lblNombre;
////                    @FXML
////                    private Label lblMAC;
////
////                    @FXML
////                    public void initialize(URL url, ResourceBundle resourceBundle) {
////                        System.out.println(alimentador.getIdAlimentador());
////                        lblNombre.setText(alimentador.getNombre());
////                        String cadenaModificada = alimentador.getMAC().replaceAll("(.{2})", "$1:");
////                        cadenaModificada = cadenaModificada.endsWith(":") ? cadenaModificada.substring(0, cadenaModificada.length() - 1) : cadenaModificada;
////                        lblMAC.setText(cadenaModificada);
////                    }
////                });
//
//                cell.setGraphic(customNode);
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            }
//            return cell;
//        });

        monitorColumn.setRowCellFactory(x -> {
            MFXTableRowCell<Alimentadores, String> cell = new MFXTableRowCell<>(alimentador -> alimentador.getMonitorObject().getIdMonitor_disp());
            return cell;
        });
        estanqueColumn.setRowCellFactory(x -> {
            MFXTableRowCell<Alimentadores, String> cell = new MFXTableRowCell<>(alimentador -> alimentador.getEstanqueObject().getNombre());
            return cell;
        });

        suministroColumn.setRowCellFactory(x -> {
            MFXTableRowCell<Alimentadores, String> cell = new MFXTableRowCell<>(alimentador -> alimentador.getSumunistro_electronico() == null ? "" : alimentador.getSumunistro_electronico().name());
            return cell;
        });
        capacidadColumn.setRowCellFactory(x -> {
            MFXTableRowCell<Alimentadores, String> cell = new MFXTableRowCell<>(alimentador -> alimentador.getCapacidad() + " KG");
            return cell;
        });

        tblAlimentador.getTableColumns().addAll(actionColumn, estanqueColumn, monitorColumn, suministroColumn, capacidadColumn, accionesColumn);


//        tblAlimentador.getFilters().addAll(
//                new StringFilter<>("Alimentador", Alimentadores::getNombre),
//                new StringFilter<>("MAC", Alimentadores::getMAC),
//                new IntegerFilter<>("Capacidad", x -> Integer.parseInt(x.getCapacidad())),
//                new BooleanFilter<>("Activo", x -> x.getSenal() == 1)
//        );

//        tblAlimentador.autosizeColumnsOnInitialization();
//        When.onChanged(tblAlimentador.currentPageProperty())
//                .then((oldValue, newValue) -> tblAlimentador.autosizeColumns())
//                .listen();

        tblAlimentador.setTableRowFactory(tv -> {
            MFXTableRow<Alimentadores> row = new MFXTableRow<>(tblAlimentador, tv);
            row.setPrefHeight(45);
            return row;
        });
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initTable();

        ImageView btnBuscar = new ImageView(new Image(String.valueOf(MainApplication.class.getResource("images/search.png"))));
        btnBuscar.setCursor(Cursor.HAND);
        btnBuscar.setFitHeight(24);
        btnBuscar.setFitWidth(24);
        btnBuscar.setOnMouseClicked(e ->  loadDataTable(txtBusqueda.getText()));
        VBox vbox = new VBox(btnBuscar); // Coloca el StackPane dentro de un VBox
        vbox.setAlignment(Pos.CENTER);
        vbox.setCursor(Cursor.HAND);
        vbox.setPrefHeight(40);
        vbox.setOnMouseClicked(e -> loadDataTable(txtBusqueda.getText()));
        txtBusqueda.setTrailingIcon(vbox);
        txtBusqueda.setOnKeyReleased(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER) loadDataTable(txtBusqueda.getText());
        });
        loadDataTable("");
//        txtBusqueda.textProperty().addListener((observable, oldValue, newValue) -> {
//
//        });

    }

}






