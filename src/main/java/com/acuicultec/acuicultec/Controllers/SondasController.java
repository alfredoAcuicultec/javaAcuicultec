package com.acuicultec.acuicultec.Controllers;


import com.acuicultec.acuicultec.Classes.Dialog;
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

/**
 * Controlador para la gestión de sondas, inicializa la tabla de sondas y carga los datos.
 * Permite agregar o modificar una sonda a través de un diálogo personalizado.
 */
public class SondasController implements Initializable {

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


    /**
     * Inicializa la tabla de sondas con las columnas y sus respectivas celdas.
     */
    private void initTable(){
        MFXTableColumn<Sondas> identificadorColumn = new MFXTableColumn<>("ID Sonda", false);
        MFXTableColumn<Sondas> macColumn = new MFXTableColumn<>("MAC", false);
        MFXTableColumn<Sondas> numeroColumn = new MFXTableColumn<>("Numero", false);
        MFXTableColumn<Sondas> identificaColumn = new MFXTableColumn<>("Identificacion", false);
        MFXTableColumn<Sondas> s1Column = new MFXTableColumn<>("", false);
        MFXTableColumn<Sondas> s2Column = new MFXTableColumn<>("", false);
        MFXTableColumn<Sondas> s3Column = new MFXTableColumn<>("", false);
        MFXTableColumn<Sondas> s4Column = new MFXTableColumn<>("", false);
        MFXTableColumn<Sondas> s5Column = new MFXTableColumn<>("", false);
        MFXTableColumn<Sondas> s6Column = new MFXTableColumn<>("", false);
        MFXTableColumn<Sondas> s7Column = new MFXTableColumn<>("", false);
        MFXTableColumn<Sondas> s8Column = new MFXTableColumn<>("", false);
        MFXTableColumn<Sondas> s9Column = new MFXTableColumn<>("", false);
        MFXTableColumn<Sondas> s10Column = new MFXTableColumn<>("", false);
        MFXTableColumn<Sondas> accionesColumn = new MFXTableColumn<>("Acciones", false);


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

        s4Column.setRowCellFactory(x -> new MFXTableRowCell<>(Sondas::getS4) {
            @Override
            public void update(Sondas item) {
                super.update(item);
                if (item != null) {
                    setText("(‰)");
                    setStyle(item.getS4() == 1 ? "-fx-font-weight: bold" : "-fx-font-style: italic; -fx-text-fill: gray;");
                } else {
                    setText(null);
                    setStyle("");
                }
            }
        });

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
                    });
                    return "";
                });

                cell.setGraphic(customNode);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return cell;
        });

        tblSondas.autosizeColumnsOnInitialization();
        When.onChanged(tblSondas.itemsProperty())
                .then((oldValue, newValue) -> tblSondas.autosizeColumns())
                .listen();

        tblSondas.getTableColumns().addAll(identificadorColumn, macColumn, numeroColumn, identificaColumn, s1Column, s2Column, s3Column,s4Column, s5Column,s6Column,s7Column,s8Column,s9Column,s10Column, accionesColumn);
        tblSondas.setTableRowFactory(tv -> {
            MFXTableRow<Sondas> row = new MFXTableRow<>(tblSondas, tv);
            row.setPrefHeight(35);
            return row;
        });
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
            if (keyEvent.getCode() == KeyCode.ENTER) loadTableData(txtBusqueda.getText());
        });
        btnAgregarSonda.setOnMouseClicked(event -> {
            handlebtnAgregarSonda(false);
        });


    }
}
