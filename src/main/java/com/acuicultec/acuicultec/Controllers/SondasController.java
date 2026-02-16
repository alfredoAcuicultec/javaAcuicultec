package com.acuicultec.acuicultec.Controllers;


import com.acuicultec.acuicultec.Classes.Constants;
import com.acuicultec.acuicultec.Classes.Dialog;
import com.acuicultec.acuicultec.Classes.Shorcut;
import com.acuicultec.acuicultec.MainApplication;
import com.acuicultec.acuicultec.Models.*;
import io.github.palexdev.materialfx.controls.*;
import io.github.palexdev.materialfx.controls.cell.MFXTableRowCell;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialog;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialogBuilder;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
import io.github.palexdev.materialfx.enums.ScrimPriority;
import io.github.palexdev.materialfx.utils.others.observables.When;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
//import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.WindowEvent;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controlador para la gestión de sondas, inicializa la tabla de sondas y carga los datos.
 * Permite agregar o modificar una sonda a través de un diálogo personalizado.
 */
public class SondasController implements Initializable, Shorcut {

    ObservableList<Sondas> obser = FXCollections.observableArrayList();
    @FXML
    private BorderPane parentSondas;
    @FXML
    private MFXTableView<Sondas> tblSondas;
    @FXML
    private MFXTextField txtBusqueda;
    @FXML private Label lblCantidad;
    @FXML private MFXButton btnAgregarSonda;

    /**
     * Maneja el evento del botón para agregar o modificar una sonda.
     * @param update Indica si se está actualizando una sonda existente.
     * @return El controlador de la vista de agregar/modificar sonda.
     */
    @FXML
    public AgregarSondaController handlebtnAgregarSonda(boolean update) {
        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("fxml/agregar_sonda.fxml"));
        Node newPane = null;
        try {
            newPane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        MFXGenericDialog dialogContent = MFXGenericDialogBuilder.build()
                .setContent(newPane)
                .setHeaderText(!update ? "AGREGAR SONDA" : "MODIFICAR SONDA")
                .get();
        MFXStageDialog dialog = MFXGenericDialogBuilder.build(dialogContent)
                .toStageDialogBuilder()
                .initOwner(MainApplication.stage)
                .initModality(Modality.APPLICATION_MODAL)
                .setDraggable(true)
                .setTitle(!update ? "AGREGAR SONDA" : "MODIFICAR SONDA")
                .setScrimPriority(ScrimPriority.WINDOW)
                .setOwnerNode(parentSondas)
                .setScrimOwner(true)
                .get();

        dialog.getScene().getWindow().addEventFilter(WindowEvent.WINDOW_HIDDEN, event -> {
            loadTableData(txtBusqueda.getText());
        });

        dialog.showDialog();

        return loader.getController();
    }


    private void deleteSelected(Sondas sonda){
        Dialog.generateDialog(MainApplication.stage, parentSondas,
                Dialog.TypeDialog.WARNING, "¿Estas seguro que desea eliminar el alimentador?\n\n"
                        + "Nombre: " + sonda.getIdsonda_disp(), "Confirmar eliminación",
                () -> {
                    Boolean isOk = SondasDAO.getInstance().delete(sonda);
                    if (!isOk)
                        new Alert(Alert.AlertType.ERROR, "Error al eliminar!").showAndWait();
                    else
                        loadTableData(txtBusqueda.getText());
                }
        );
    }
    /**
     * Inicializa la tabla de sondas con las columnas y sus respectivas celdas.
     */
    @SuppressWarnings("unchecked")
    private void initTable(){
        MFXTableColumn<Sondas> identificadorColumn = new MFXTableColumn<>("ID Sonda", true);
        MFXTableColumn<Sondas> macColumn = new MFXTableColumn<>("MAC", true);
        MFXTableColumn<Sondas> numeroColumn = new MFXTableColumn<>("Numero", true);
        MFXTableColumn<Sondas> identificaColumn = new MFXTableColumn<>("Identificacion", true);
        MFXTableColumn<Sondas> s1Column = new MFXTableColumn<>("", true);
        MFXTableColumn<Sondas> s2Column = new MFXTableColumn<>("", true);
        MFXTableColumn<Sondas> s3Column = new MFXTableColumn<>("", true);
        MFXTableColumn<Sondas> s4Column = new MFXTableColumn<>("", true);
        MFXTableColumn<Sondas> s5Column = new MFXTableColumn<>("", true);
        MFXTableColumn<Sondas> s6Column = new MFXTableColumn<>("", true);
        MFXTableColumn<Sondas> s7Column = new MFXTableColumn<>("", true);
        MFXTableColumn<Sondas> s8Column = new MFXTableColumn<>("", true);
        MFXTableColumn<Sondas> s9Column = new MFXTableColumn<>("", true);
        MFXTableColumn<Sondas> s10Column = new MFXTableColumn<>("", true);
        MFXTableColumn<Sondas> accionesColumn = new MFXTableColumn<>("Acciones", true);

        Label s1ColumnHeader = new Label("t");
        Tooltip tooltip = new Tooltip("Temperatura");
        tooltip.setShowDelay(Duration.millis(1));
        Tooltip.install(s1ColumnHeader, tooltip);
        s1Column.setGraphic(s1ColumnHeader);
        s1Column.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getS1) {
            @Override
            public void update(Sondas item) {
                super.update(item);
                if (item != null) {
                    setText("t");
                    setStyle(item.getS1() == 1 ? "-fx-font-weight: bold" : "-fx-font-style: italic; -fx-text-fill: gray;");
                } else {
                    setText(null);
                    setStyle("");
                }
            }
        });

        Label s2ColumnHeader = new Label("O₂D");
        Tooltip tooltips2 = new Tooltip("Oxígeno disuelto");
        tooltips2.setShowDelay(Duration.millis(1));
        Tooltip.install(s2ColumnHeader, tooltips2);
        s2Column.setGraphic(s2ColumnHeader);
        s2Column.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getS2) {
            @Override
            public void update(Sondas item) {
                super.update(item);
                if (item != null) {
                    setText("O₂D");
                    setStyle(item.getS2() == 1 ? "-fx-font-weight: bold" : "-fx-font-style: italic; -fx-text-fill: gray;");
                } else {
                    setText(null);
                    setStyle("");
                }
            }
        });

        Label s3ColumnHeader = new Label("SO₂");
        Tooltip tooltips3 = new Tooltip("Saturación de oxígeno");
        tooltips3.setShowDelay(Duration.millis(1));
        Tooltip.install(s3ColumnHeader, tooltips3);
        s3Column.setGraphic(s3ColumnHeader);
        s3Column.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getS3) {
            @Override
            public void update(Sondas item) {
                super.update(item);
                if (item != null) {
                    setText("SO₂");
                    setStyle(item.getS3() == 1 ? "-fx-font-weight: bold" : "-fx-font-style: italic; -fx-text-fill: gray;");
                } else {
                    setText(null);
                    setStyle("");
                }
            }
        });

        Label s4ColumnHeader = new Label("S(‰)");
        Tooltip tooltips4 = new Tooltip("Salinidad");
        tooltips4.setShowDelay(Duration.millis(1));
        Tooltip.install(s4ColumnHeader, tooltips4);
        s4Column.setGraphic(s4ColumnHeader);
        s4Column.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getS4) {
            @Override
            public void update(Sondas item) {
                super.update(item);
                if (item != null) {
                    setText("S(‰)");
                    setStyle(item.getS4() == 1 ? "-fx-font-weight: bold" : "-fx-font-style: italic; -fx-text-fill: gray;");
                } else {
                    setText(null);
                    setStyle("");
                }
            }
        });

        Label s5ColumnHeader = new Label("C");
        Tooltip tooltips5 = new Tooltip("Conductividad");
        tooltips5.setShowDelay(Duration.millis(1));
        Tooltip.install(s5ColumnHeader, tooltips5);
        s5Column.setGraphic(s5ColumnHeader);
        s5Column.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getS5) {
            @Override
            public void update(Sondas item) {
                super.update(item);
                if (item != null) {
                    setText("C");
                    setStyle(item.getS5() == 1 ? "-fx-font-weight: bold" : "-fx-font-style: italic; -fx-text-fill: gray;");
                } else {
                    setText(null);
                    setStyle("");
                }
            }
        });

        Label s6ColumnHeader = new Label("pH");
        Tooltip tooltips6 = new Tooltip("PH");
        tooltips6.setShowDelay(Duration.millis(1));
        Tooltip.install(s6ColumnHeader, tooltips6);
        s6Column.setGraphic(s6ColumnHeader);
        s6Column.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getS6) {
            @Override
            public void update(Sondas item) {
                super.update(item);
                if (item != null) {
                    setText("pH");
                    setStyle(item.getS6() == 1 ? "-fx-font-weight: bold" : "-fx-font-style: italic; -fx-text-fill: gray;");
                } else {
                    setText(null);
                    setStyle("");
                }
            }
        });

        Label s7ColumnHeader = new Label("OR");
        Tooltip tooltips7 = new Tooltip("ORP");
        tooltips7.setShowDelay(Duration.millis(1));
        Tooltip.install(s7ColumnHeader, tooltips7);
        s7Column.setGraphic(s7ColumnHeader);
        s7Column.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getS7) {
            @Override
            public void update(Sondas item) {
                super.update(item);
                if (item != null) {
                    setText("OR");
                    setStyle(item.getS7() == 1 ? "-fx-font-weight: bold" : "-fx-font-style: italic; -fx-text-fill: gray;");
                } else {
                    setText(null);
                    setStyle("");
                }
            }
        });

        Label s8ColumnHeader = new Label("NH₄⁺");
        Tooltip tooltips8 = new Tooltip("Amonio");
        tooltips8.setShowDelay(Duration.millis(1));
        Tooltip.install(s8ColumnHeader, tooltips8);
        s8Column.setGraphic(s8ColumnHeader);
        s8Column.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getS8) {
            @Override
            public void update(Sondas item) {
                super.update(item);
                if (item != null) {
                    setText("NH₄⁺");
                    setStyle(item.getS8() == 1 ? "-fx-font-weight: bold" : "-fx-font-style: italic; -fx-text-fill: gray;");
                } else {
                    setText(null);
                    setStyle("");
                }
            }
        });

        Label s9ColumnHeader = new Label("NH₃⁺");
        Tooltip tooltips9 = new Tooltip("Amoniaco");
        tooltips9.setShowDelay(Duration.millis(1));
        Tooltip.install(s9ColumnHeader, tooltips9);
        s9Column.setGraphic(s9ColumnHeader);
        s9Column.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getS9) {
            @Override
            public void update(Sondas item) {
                super.update(item);
                if (item != null) {
                    setText("NH₃⁺");
                    setStyle(item.getS9() == 1 ? "-fx-font-weight: bold" : "-fx-font-style: italic; -fx-text-fill: gray;");
                } else {
                    setText(null);
                    setStyle("");
                }
            }
        });

        Label s10ColumnHeader = new Label("K⁺");
        Tooltip tooltips10 = new Tooltip("Potasio");
        tooltips10.setShowDelay(Duration.millis(1));
        Tooltip.install(s10ColumnHeader, tooltips10);
        s10Column.setGraphic(s10ColumnHeader);
        s10Column.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getS10) {
            @Override
            public void update(Sondas item) {
                super.update(item);
                if (item != null) {
                    setText("K⁺");
                    setStyle(item.getS10() == 1 ? "-fx-font-weight: bold" : "-fx-font-style: italic; -fx-text-fill: gray;");
                } else {
                    setText(null);
                    setStyle("");
                }
            }
        });
        identificadorColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getIdsonda_disp));
        macColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getMac));
        numeroColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getNumero));
        identificaColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getIdentificador));
        accionesColumn.setRowCellFactory(x -> {
            MFXTableRowCell<Sondas, String> cell;
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fxml/panelAcciones.fxml"));
                Node customNode = fxmlLoader.load();
                ImageView btnEeditar = (ImageView) customNode.lookup("#btnEditar");
                ImageView btnEliminar = (ImageView) customNode.lookup("#btnEliminar");
                cell = new MFXTableRowCell<>(sonda -> {
                    btnEeditar.setOnMouseClicked(event -> {
                        AgregarSondaController controlador = handlebtnAgregarSonda(true);
                        controlador.setUpdateSonda(sonda);
                    });
                    btnEliminar.setOnMouseClicked(event -> {
                       deleteSelected(sonda);
                    });
                    return "";
                });

                cell.setGraphic(customNode);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return cell;
        });

        tblSondas.widthProperty().addListener((obs, oldWidth, newWidth) -> {
            if (parentSondas.getWidth() > 1250){
                parentSondas.setMinWidth(1104);
                tblSondas.setMinWidth(1104);
                var tableColumns = tblSondas.getTableColumns();
                for (int i = 0; i < tableColumns.size(); i++){
                    if (i == 1 || i == 3 || i == 14){
                        tableColumns.get(i).setMinWidth(100);
                    }else{
                        tableColumns.get(i).setMinWidth(65);
                    }
                }

            }
        });


        tblSondas.getTableColumns().addAll(identificadorColumn, macColumn, numeroColumn, identificaColumn, s1Column, s2Column, s3Column,s4Column, s5Column,s6Column,s7Column,s8Column,s9Column,s10Column, accionesColumn);
        tblSondas.setTableRowFactory(tv -> {
            MFXTableRow<Sondas> row = new MFXTableRow<>(tblSondas, tv);
            row.setPrefHeight(35);
            return row;
        });

        tblSondas.autosizeColumnsOnInitialization();
        When.onChanged(tblSondas.itemsProperty())
                .then((oldValue, newValue) -> tblSondas.autosizeColumns())
                .listen();


    }

    /**
     * Carga los datos de la tabla según el criterio de búsqueda.
     * @param cad Cadena de búsqueda.
     */
    private void loadTableData(String cad){
        obser.clear();
        obser = SondasDAO.getInstance().getData(cad);
        lblCantidad.setText(obser.size() + " registros obtenidos.");
        tblSondas.setItems(obser);

    }

    /**
     * Inicializa el controlador, configurando la tabla y cargando los datos iniciales.
     * @param url URL de inicialización.
     * @param resourceBundle ResourceBundle de inicialización.
     */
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
            if (txtBusqueda.getText().isBlank())
                loadTableData("");
            if (keyEvent.getCode() == KeyCode.ENTER) loadTableData(txtBusqueda.getText());
        });
        btnAgregarSonda.setOnMouseClicked(event -> {
            handlebtnAgregarSonda(false);
        });


    }

    @SuppressWarnings("incomplete-switch")
    @Override
    public void setupShortcuts(Scene scene) {
        tblSondas.getSelectionModel().setAllowsMultipleSelection(false);
        tblSondas.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            switch (event.getCode()){
                case DOWN -> {
                    Constants.moveSelectecion(tblSondas, true);
                    event.consume();
                }
                case UP -> {
                    Constants.moveSelectecion(tblSondas, false);
                    event.consume();
                }
            }
        });

        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.F, KeyCombination.CONTROL_DOWN), () -> txtBusqueda.requestFocus());
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.INSERT), () -> handlebtnAgregarSonda(false));
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.T, KeyCombination.CONTROL_DOWN), () -> {
            if (tblSondas.getItems().isEmpty()) return;
            tblSondas.getSelectionModel().selectIndex(0);
            tblSondas.scrollTo(0);
            tblSondas.requestFocus();
        });

        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.E, KeyCombination.CONTROL_DOWN), () -> {
            Sondas selected = tblSondas.getSelectionModel().getSelectedValue();
            if (selected == null) {
                new Alert(Alert.AlertType.ERROR, "Seleccione una sonda!").showAndWait();
                return;
            }
            AgregarSondaController controlador = handlebtnAgregarSonda(true);
            controlador.setUpdateSonda(selected);

        });

        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.DELETE), () -> {
            Sondas selected = tblSondas.getSelectionModel().getSelectedValue();
            if (selected == null) {
                new Alert(Alert.AlertType.ERROR, "Seleccione una sonda!").showAndWait();
                return;
            }
            deleteSelected(selected);

        });
    }
}
