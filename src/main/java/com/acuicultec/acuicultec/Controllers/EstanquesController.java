package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Classes.Constants;
import com.acuicultec.acuicultec.Classes.Dialog;
import com.acuicultec.acuicultec.Classes.Shorcut;
import com.acuicultec.acuicultec.MainApplication;
//import com.acuicultec.acuicultec.Models.Alimentadores;
//import com.acuicultec.acuicultec.Models.Alimentadores;
//import com.acuicultec.acuicultec.Models.AlimentadoresDAO;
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
 * Controlador para gestionar la vista y las acciones relacionadas con los
 * estanques.
 * Implementa la interfaz `Initializable` para inicializar los componentes de la
 * vista.
 */
public class EstanquesController implements Initializable, Shorcut {

    ObservableList<Estanques> obser = FXCollections.observableArrayList();
    private boolean operationPerformed = false;
    private boolean operationSuccess = false;

    public boolean isOperationPerformed() {
        return operationPerformed;
    }

    public boolean isOperationSuccess() {
        return operationSuccess;
    }

    // Componentes de la vista definidos en el archivo FXML
    @FXML
    private BorderPane parentEstanque;
    @FXML
    private MFXTableView<Estanques> tblEstanques;
    @FXML
    private MFXTextField txtBusqueda;
    @FXML
    private MFXButton btnAgregar;
    @FXML
    private Label lblCantidad;
    // campos para comunicar el resultado al invocador del diálogo

    /**
     * Maneja el evento de agregar o modificar un estanque.
     * Abre un diálogo modal para agregar o modificar un estanque.
     *
     * @param update Indica si se está actualizando un estanque existente (true) o
     *               agregando uno nuevo (false).
     * @return El controlador de la vista de agregar estanque.
     */
    public AgregarEstanqueController handlebtnAgregarEstanque(boolean update) {

        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("fxml/agregar_estanque.fxml"));
        Node newPane = null;
        try {
            newPane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // obtenemos el controlador para consultar el resultado al cerrar
        AgregarEstanqueController controller = loader.getController();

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
                .setOwnerNode(parentEstanque)
                .setScrimOwner(true)
                .get();

        // Al cerrarse el diálogo recargamos la tabla y mostramos notificaciones según
        // el resultado
        dialog.getScene().getWindow().addEventFilter(WindowEvent.WINDOW_HIDDEN, event -> {
            // recargar datos siempre
            loadTableData(txtBusqueda.getText());

            // si el controlador realizó alguna operación, mostramos notificación
            try {
                if (controller != null && controller.isOperationPerformed()) {
                    if (controller.isOperationSuccess()) {
                        Constants.generarNotificacion("Éxito",
                                !update ? "Estanque registrado correctamente" : "Estanque actualizado correctamente",
                                3).showInformation();
                    } else {
                        Constants.generarNotificacion("Error",
                                !update ? "No se pudo registrar el estanque" : "No se pudo actualizar el estanque",
                                3).showError();
                    }
                }
            } catch (Exception ex) {
                // en caso de error inesperado al leer el estado del controlador, mostramos un
                // error genérico
                Constants.generarNotificacion("Error", "Ocurrió un error al procesar la operación", 3).showError();
            }
        });

        dialog.showDialog();

        return controller;
    }

    /**
     * Elimina el estanque seleccionado después de confirmar la acción a través de
     * un diálogo.
     *
     * @param estanque El objeto `Estanques` que se desea eliminar.
     */
    private void deleteSelected(Estanques estanque) {
        Dialog.generateDialog(MainApplication.stage, parentEstanque,
                Dialog.TypeDialog.WARNING, "¿Estas seguro que desea eliminar el estanque?\n\n"
                        + "Nombre: " + estanque.getNombre(),
                "Confirmar eliminación",
                () -> {
                    Boolean isOk = EstanquesDAO.getInstance().delete(estanque);
                    if (!isOk) {
                        //new Alert(Alert.AlertType.ERROR, "Error al eliminar!").showAndWait();
                        Constants.generarNotificacion("Error", "Error al eliminar el estanque", 3).showError();
                    } else {
                        loadTableData(txtBusqueda.getText());
                        Constants.generarNotificacion("OK", "Estanque eliminado correctamente", 2).showInformation();
                    }
                });
    }

    private void mostrarDetallesEstanque(Estanques estanque) {

        try {
            FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("fxml/detalles_estanque.fxml"));
            Node content = loader.load();

            DetallesEstanqueController controller = loader.getController();
            controller.setEstanque(estanque);

            MFXGenericDialog dialogContent = MFXGenericDialogBuilder.build()
                    .setContent(content)
                    .setHeaderText("")// TITULO DEL MODAL

                    .get();

            MFXStageDialog dialog = MFXGenericDialogBuilder.build(dialogContent)
                    .toStageDialogBuilder()
                    .initOwner(MainApplication.stage)
                    .initModality(Modality.APPLICATION_MODAL)
                    .setDraggable(true)
                    .setTitle("Detalles del Estanque")
                    .setScrimPriority(ScrimPriority.WINDOW)
                    .setOwnerNode(parentEstanque)
                    .setScrimOwner(true)
                    .get();

            dialog.showDialog();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Inicializa la tabla de estanques con las columnas y sus respectivas celdas.
     */
    @SuppressWarnings("unchecked")
    private void initTable() {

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
                    cad += estanque.getClasificacion();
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
                ImageView btnVer = (ImageView) customNode.lookup("#btnVer");
                cell = new MFXTableRowCell<>(estanque -> {
                    btnEeditar.setOnMouseClicked(event -> {
                        AgregarEstanqueController controlador = handlebtnAgregarEstanque(true);
                        controlador.setUpdateEstanque(estanque);

                    });
                    btnEliminar.setOnMouseClicked(event -> {
                        deleteSelected(estanque);
                    });
                    btnVer.setOnMouseClicked(event -> {
                        mostrarDetallesEstanque(estanque);
                    });
                    return "";
                });

                cell.setGraphic(customNode);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return cell;
        });

        //
        tblEstanques.widthProperty().addListener((obs, oldWidth, newWidth) -> {
            double totalWidth = tblEstanques.getWidth();
            for (var x : tblEstanques.getTableColumns())
                x.setPrefWidth(totalWidth * 0.16);
        });

        estadoColumn.setRowCellFactory(x -> new MFXTableRowCell<>(
                estanq -> estanq.getEstado() != null ? estanq.getEstado().name().equals("I") ? "Inactivo" : "Activo"
                        : ""));
        capacidadColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getCapacidad));
        densidadColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getDensidad));
        tipoColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Estanques::getTipo));
        // accionesColumn.setRowCellFactory(x -> new
        // MFXTableRowCell<>(Estanques::getTipo));

        tblEstanques.getTableColumns().addAll(dataColumn, estadoColumn, capacidadColumn, densidadColumn, tipoColumn,
                accionesColumn);

        tblEstanques.setTableRowFactory(tv -> {
            MFXTableRow<Estanques> row = new MFXTableRow<>(tblEstanques, tv);
            row.setPrefHeight(45);
            return row;
        });
    }

    /**
     * Carga los datos de la tabla de estanques según el criterio de búsqueda.
     *
     * @param cad El criterio de búsqueda.
     */
    private void loadTableData(String cad) {
        obser.clear();
        obser = EstanquesDAO.getInstance().getData(cad);
        lblCantidad.setText(obser.size() + " estanques obtenidos.");
        tblEstanques.setItems(obser);
    }

    /**
     * Inicializa los componentes de la vista y configura los eventos.
     *
     * @param url            La URL utilizada para resolver la ruta del archivo
     *                       FXML.
     * @param resourceBundle El conjunto de recursos utilizado para localizar el
     *                       archivo FXML.
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        btnAgregar.setOnMouseClicked(x -> {
            handlebtnAgregarEstanque(false);
        });
        initTable();
        loadTableData("");
        //
        ImageView btnBuscar = new ImageView(
                new Image(String.valueOf(MainApplication.class.getResource("images/search.png"))));
        btnBuscar.setCursor(Cursor.HAND);
        btnBuscar.setFitHeight(24);

        btnBuscar.setFitWidth(24);
        btnBuscar.setOnMouseClicked(e -> loadTableData(txtBusqueda.getText()));
        VBox vbox = new VBox(btnBuscar); // Coloca el StackPane dentro de un VBox
        vbox.setAlignment(Pos.CENTER);
        vbox.setCursor(Cursor.HAND);
        vbox.setPrefHeight(40);
        vbox.setOnMouseClicked(e -> loadTableData(txtBusqueda.getText()));
        txtBusqueda.setTrailingIcon(vbox);
        txtBusqueda.setOnKeyReleased(keyEvent -> {
            if (txtBusqueda.getText().isBlank())
                loadTableData("");
            if (keyEvent.getCode() == KeyCode.ENTER)
                loadTableData(txtBusqueda.getText());
        });
    }

    @SuppressWarnings("incomplete-switch")
    @Override
    public void setupShortcuts(Scene scene) {
        tblEstanques.getSelectionModel().setAllowsMultipleSelection(false);
        tblEstanques.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            switch (event.getCode()) {
                case DOWN -> {
                    Constants.moveSelectecion(tblEstanques, true);
                    event.consume();
                }
                case UP -> {
                    Constants.moveSelectecion(tblEstanques, false);
                    event.consume();
                }
            }
        });

        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.F, KeyCombination.CONTROL_DOWN),
                () -> txtBusqueda.requestFocus());
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.INSERT), () -> handlebtnAgregarEstanque(false));
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.T, KeyCombination.CONTROL_DOWN), () -> {
            if (tblEstanques.getItems().isEmpty())
                return;
            tblEstanques.getSelectionModel().selectIndex(0);
            tblEstanques.scrollTo(0);
            tblEstanques.requestFocus();
        });

        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.E, KeyCombination.CONTROL_DOWN), () -> {
            Estanques selected = tblEstanques.getSelectionModel().getSelectedValue();
            if (selected == null) {
                new Alert(Alert.AlertType.ERROR, "Seleccione un estanque!").showAndWait();
                return;
            }
            AgregarEstanqueController controlador = handlebtnAgregarEstanque(true);
            controlador.setUpdateEstanque(selected);

        });

        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.DELETE), () -> {
            Estanques selected = tblEstanques.getSelectionModel().getSelectedValue();
            if (selected == null) {
                new Alert(Alert.AlertType.ERROR, "Seleccione un estanque!").showAndWait();
                return;
            }
            deleteSelected(selected);
        });
    }
}
