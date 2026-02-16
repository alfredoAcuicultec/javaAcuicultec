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
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.WindowEvent;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * Inicializa la clase MonitoresController, configura las columnas de la tabla, maneja la adición y actualización de monitores,
 * carga datos en la tabla, y configura la funcionalidad de búsqueda. Además, gestiona las ventanas emergentes de diálogo para añadir, actualizar
 * y eliminar monitores con acciones asociadas. Implementa la interfaz Initializable para la inicialización de JavaFX.
 */
public class MonitoresController implements Initializable, Shorcut {

    ObservableList<Monitores> obser = FXCollections.observableArrayList();

    @FXML private BorderPane parentMonitores;
    @FXML private MFXTextField txtBusqueda;
    @FXML private MFXButton btnAgregarMonitor;
    @FXML private Label lblMonitoresRegistrados;
    @FXML private MFXTableView<Monitores> tblMonitores;



    private void deleteSelected(Monitores monitor){
        Dialog.generateDialog(MainApplication.stage, parentMonitores,
                Dialog.TypeDialog.WARNING, "¿Estas seguro que desea eliminar el alimentador?\n\n"
                        + "Nombre: " + monitor.getIdMonitor_disp(), "Confirmar eliminación",
                () -> {
                    Boolean isOk = MonitoresDAO.getInstance().delete(monitor);
                    if (!isOk) {
                        StringBuilder nombreAlimentadores = new StringBuilder();
                        for(Alimentadores e : AlimentadoresDAO.getInstance().getAlimentadoresByIdMonitor(monitor.getIdMonitor())){
                            nombreAlimentadores.append(e.getNombre()).append(", ");
                        }
                        StringBuilder nombreSondas = new StringBuilder();
                        for(Sondas e : SondasDAO.getInstance().getSondasByIdMonitor(monitor.getIdMonitor())){
                            nombreSondas.append(e.getIdsonda_disp()).append(", ");
                        }

                        String texto = """
                        El monitor <b>%s</b> no se puede eliminar debido a que está asignado
                        al alimentador <span style="color: red;">%s</span>. %s <span style="color: red;">%s</span>
                        """.formatted(monitor.getIdMonitor_disp(), nombreAlimentadores, "Y a las sondas ",nombreSondas);
                        Dialog.generateDialogDelete(MainApplication.stage, parentMonitores, Dialog.TypeDialog.WARNING
                                , texto, "Error al eliminar", false, () -> {
                                    System.out.println("hola");
                                });
                    }else
                        loadTableData(txtBusqueda.getText());
                }
        );
    }
    /**
     * Abrir ventana para agregar y/o actualizar la informacion
     * @param update Si quieres actualizar un registro de la tabla
     * @return controlador de la vista creada
     */
    @FXML
    public AgregarMonitorController handlebtnAgregarMonitor(boolean update) {
        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("fxml/agregar_monitor.fxml"));
        Node newPane = null;
        try {
            newPane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        MFXGenericDialog dialogContent = MFXGenericDialogBuilder.build()
                .setContent(newPane)
                .setHeaderText(!update ? "AGREGAR MONITOR" : "MODIFICAR MONITOR")
                .get();
        MFXStageDialog dialog = MFXGenericDialogBuilder.build(dialogContent)
                .toStageDialogBuilder()
                .initOwner(MainApplication.stage)
                .initModality(Modality.APPLICATION_MODAL)
                .setDraggable(true)
                .setTitle(!update ? "AGREGAR MONITOR" : "MODIFICAR MONITOR")
                .setScrimPriority(ScrimPriority.WINDOW)
                .setOwnerNode(parentMonitores)
                .setScrimOwner(true)
                .get();

        dialog.getScene().getWindow().addEventFilter(WindowEvent.WINDOW_HIDDEN, event -> {
            loadTableData(txtBusqueda.getText());
        });

        dialog.showDialog();

        return loader.getController();
    }

    /**
     * Inicializa la tabla con las columnas requeridas
     */
    @SuppressWarnings("unchecked")
    private void initTable(){
        MFXTableColumn<Monitores> idhex = new MFXTableColumn<>("ID HEX", false);
        MFXTableColumn<Monitores> macColumn = new MFXTableColumn<>("MAC ADDRESS", true);
        MFXTableColumn<Monitores> panelColumn = new MFXTableColumn<>("Panel", false);
        MFXTableColumn<Monitores> bateriaColumn = new MFXTableColumn<>("Bateria", false);
        MFXTableColumn<Monitores> estadoColumn = new MFXTableColumn<>("Estado", false);
        MFXTableColumn<Monitores> accionesColumn = new MFXTableColumn<>("Acciones", false);

        idhex.setRowCellFactory(x -> new MFXTableRowCell<>(Monitores::getIdMonitor_disp));
        macColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Monitores::getMAC));
        panelColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Monitores::getPanel));
        bateriaColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Monitores::getBateria));
        //Mostrar cadenas alternativas y un estilo dependiendo del estado
        estadoColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Monitores::getEstado){
            @Override
            public void update(Monitores item) {
                super.update(item);
                if (item != null) {
                    setText(item.getEstado() == Monitores.estadoMonitor.E ? "Encendido" : "No Responde");
                    setStyle(item.getEstado() == Monitores.estadoMonitor.E ? "-fx-font-weight: bold" : "-fx-font-style: italic; -fx-text-fill: gray;");
                } else {
                    setText(null);
                    setStyle("");
                }
            }
        });

        //Agregar la vista de acciones
        accionesColumn.setRowCellFactory(x -> {
            MFXTableRowCell<Monitores, String> cell;
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fxml/panelAcciones.fxml"));
                Node customNode = fxmlLoader.load();
                ImageView btnEeditar = (ImageView) customNode.lookup("#btnEditar");
                ImageView btnEliminar = (ImageView) customNode.lookup("#btnEliminar");
                cell = new MFXTableRowCell<>(monitor -> {
                    btnEeditar.setOnMouseClicked(event -> {
                        AgregarMonitorController controlador = handlebtnAgregarMonitor(true);
                        controlador.setUpdateMonitor(monitor);
                    });
                    btnEliminar.setOnMouseClicked(event -> {
                     deleteSelected(monitor);
                    });
                    return "";
                });

                cell.setGraphic(customNode);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return cell;
        });



        tblMonitores.getTableColumns().addAll(idhex, macColumn, panelColumn, bateriaColumn, estadoColumn, accionesColumn);
        tblMonitores.setTableRowFactory(tv -> {
            MFXTableRow<Monitores> row = new MFXTableRow<>(tblMonitores, tv);
            row.setPrefHeight(35);
            return row;
        });

        tblMonitores.widthProperty().addListener((obs, oldWidth, newWidth) -> {
            double totalWidth = tblMonitores.getWidth();
            for(var x : tblMonitores.getTableColumns())
                x.setPrefWidth(totalWidth * 0.16);
        });
        When.onChanged(tblMonitores.itemsProperty())
                .then((oldValue, newValue) -> tblMonitores.autosizeColumns())
                .listen();

    }

    /**
     * Re/cargar la informacion en la tabla
     * @param cad cadena de busqueda, puede ser <code>ID_DIS</code> o tambien por <code>MAC</code>
     */
    private void loadTableData(String cad){
        obser.clear();
        obser = MonitoresDAO.getInstance().getData(cad);
        lblMonitoresRegistrados.setText(obser.size() + " registros obtenidos.");
        tblMonitores.setItems(obser);
    }

    /**
     * Aplicar estilo al campo busqueda y darle funcionalidad.
     * @param url
     * @param resourceBundle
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
        btnAgregarMonitor.setOnMouseClicked(event -> {
            handlebtnAgregarMonitor(false);
        });

    }

    @SuppressWarnings("incomplete-switch")
    @Override
    public void setupShortcuts(Scene scene) {
        tblMonitores.getSelectionModel().setAllowsMultipleSelection(false);
        tblMonitores.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            switch (event.getCode()){
                case DOWN -> {
                    Constants.moveSelectecion(tblMonitores, true);
                    event.consume();
                }
                case UP -> {
                    Constants.moveSelectecion(tblMonitores, false);
                    event.consume();
                }
            }
        });

        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.F, KeyCombination.CONTROL_DOWN), () -> txtBusqueda.requestFocus());
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.INSERT), () -> handlebtnAgregarMonitor(false));
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.T, KeyCombination.CONTROL_DOWN), () -> {
            if (tblMonitores.getItems().isEmpty()) return;
            tblMonitores.getSelectionModel().selectIndex(0);
            tblMonitores.scrollTo(0);
            tblMonitores.requestFocus();
        });

        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.E, KeyCombination.CONTROL_DOWN), () -> {
            Monitores selected = tblMonitores.getSelectionModel().getSelectedValue();
            if (selected == null) {
                new Alert(Alert.AlertType.ERROR, "Seleccione un monitor!").showAndWait();
                return;
            }
            AgregarMonitorController controlador = handlebtnAgregarMonitor(true);
            controlador.setUpdateMonitor(selected);

        });

        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.DELETE), () -> {
            Monitores selected = tblMonitores.getSelectionModel().getSelectedValue();
            if (selected == null) {
                new Alert(Alert.AlertType.ERROR, "Seleccione un monitor!").showAndWait();
                return;
            }
            deleteSelected(selected);

        });
    }
}
