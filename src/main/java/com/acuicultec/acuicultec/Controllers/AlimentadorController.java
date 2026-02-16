package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Classes.Constants;
import com.acuicultec.acuicultec.Classes.Dialog;
import com.acuicultec.acuicultec.Classes.Shorcut;
import com.acuicultec.acuicultec.MainApplication;
import com.acuicultec.acuicultec.Models.Alimentadores;
import com.acuicultec.acuicultec.Models.AlimentadoresDAO;
import com.acuicultec.acuicultec.Models.Alimento;
import com.acuicultec.acuicultec.Models.AlimentoDAO;
import io.github.palexdev.materialfx.controls.*;
import io.github.palexdev.materialfx.controls.cell.MFXTableRowCell;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialog;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialogBuilder;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
import io.github.palexdev.materialfx.enums.ScrimPriority;
import io.github.palexdev.materialfx.filter.BooleanFilter;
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
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.WindowEvent;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * Inicializa el Controlador de Alimentadores configurando la vista de tabla con
 * columnas para Monitor, Estanque, Suministro, Capacidad y Acciones.
 * Maneja la adición o modificación de Alimentadores a través de una ventana de
 * diálogo.
 * Proporciona funcionalidad para cargar datos en la tabla, buscar entradas
 * específicas, y realizar acciones como editar o borrar entradas.
 */
public class AlimentadorController implements Initializable, Shorcut {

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

    /**
     * Metodo que abre la interfaz para agregar/actualizar un alimentador
     * 
     * @param update Si se trata de actualizacion
     * @return clase controladora de la ventana de dialogo
     */
    @FXML
    public AgregarAlimentadorController handlebtnAgregarAlimentador(boolean update) {
        FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("fxml/agregar_alimentador.fxml"));
        Node newPane = null;
        try {
            newPane = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        MFXGenericDialog dialogContent = MFXGenericDialogBuilder.build()
                .setContent(newPane)
                .setHeaderText(!update ? "AGREGAR ALIMENTADOR" : "MODIFICAR ALIMENTADOR")
                .get();
        MFXStageDialog dialog = MFXGenericDialogBuilder.build(dialogContent)
                .toStageDialogBuilder()
                .initOwner(MainApplication.stage)
                .initModality(Modality.APPLICATION_MODAL)
                .setDraggable(true)
                .setTitle(!update ? "AGREGAR ALIMENTADOR" : "MODIFICAR ALIMENTADOR")
                .setScrimPriority(ScrimPriority.WINDOW)
                .setOwnerNode(parentAlimentador)
                .setScrimOwner(true)
                .get();

        dialog.getScene().getWindow().addEventFilter(WindowEvent.WINDOW_HIDDEN, event -> {
            loadDataTable(txtBusqueda.getText());
        });

        dialog.getScene().getAccelerators().put(new KeyCodeCombination(KeyCode.ESCAPE), dialog::close);

        dialog.showDialog();

        return loader.getController();
    }

    /**
     * Cargar registros en la tabla
     * 
     * @param cad busqueda de registros por nombre, mac o identificador HEX
     */
    private void loadDataTable(String cad) {
        obser.clear();
        obser = AlimentadoresDAO.getInstance().getData(cad);
        tblAlimentador.setItems(obser);
        lblCantidad.setText(obser.size() + " alimentadores registrados");

    }

    private void deleteSelected(Alimentadores alimentador) {
        Dialog.generateDialog(MainApplication.stage, parentAlimentador,
                Dialog.TypeDialog.WARNING, "¿Estas seguro que desea eliminar el alimentador?\n\n"
                        + "Nombre: " + alimentador.getNombre() + "\nMAC: " + alimentador.getMAC(),
                "Confirmar eliminación",
                () -> {
                    Boolean isOk = AlimentadoresDAO.getInstance().delete(alimentador);
                    if (!isOk) {
                        // new Alert(Alert.AlertType.ERROR, "Error al eliminar!").showAndWait();
                        Constants.generarNotificacion("Error", "Error al eliminar el alimentador", 3).showError();

                    } else {
                        loadDataTable(txtBusqueda.getText());
                        Alimento alimento = new Alimento();
                        alimento.setIdAlimento(alimentador.getIdAlimento());
                        AlimentoDAO.getInstance().delete(alimento);
                        Constants.generarNotificacion("OK", "Alimentador eliminado correctamente", 2).showInformation();

                    }

                });
    }

    /*
     * private void mostrarDetallesAlimentador(Alimentadores alimentador) {
     * Dialog.generateDialog(
     * MainApplication.stage,
     * parentAlimentador,
     * Dialog.TypeDialog.INFORMATION,
     * 
     * "IdAlimentador: " + alimentador.getIdAlimentador() + "\n" +
     * "Nombre: " + alimentador.getNombre() + "\n" +
     * "MAC: " + alimentador.getMAC() + "\n" +
     * "Capacidad: " + alimentador.getCapacidad() + " KG\n" +
     * "Bateria: " + alimentador.getBateria() + "\n" +
     * "Señal: " + (alimentador.getSenal() == 1 ? "Buena" : "Mala") + "\n" +
     * "Panel Solar: " + (alimentador.getPanel()) + "\n" +
     * "Estanque: " + alimentador.getEstanqueObject().getNombre() + "\n" +
     * "IdRutina: " + alimentador.getIdRutina() + "\n" +
     * "Motor1 :" + alimentador.getMotor1() + "\n" +
     * "Motor2 :" + alimentador.getMotor2() + "\n" +
     * "Estado: " + alimentador.getEstado() + "\n",
     * "Detalles del alimentador:",
     * () -> {
     * });
     * }
     */
    private void mostrarDetallesAlimentador(Alimentadores alimentador) {

        try {
            FXMLLoader loader = new FXMLLoader(MainApplication.class.getResource("fxml/detalles_alimentador.fxml"));
            Node content = loader.load();

            DetallesAlimentadorController controller = loader.getController();
            controller.setAlimentador(alimentador);

            MFXGenericDialog dialogContent = MFXGenericDialogBuilder.build()
                    .setContent(content)
                    .setHeaderText("")// TITULO DEL MODAL

                    .get();

            MFXStageDialog dialog = MFXGenericDialogBuilder.build(dialogContent)
                    .toStageDialogBuilder()
                    .initOwner(MainApplication.stage)
                    .initModality(Modality.APPLICATION_MODAL)
                    .setDraggable(true)
                    .setTitle("Detalles del Alimentador")
                    .setScrimPriority(ScrimPriority.WINDOW)
                    .setOwnerNode(parentAlimentador)
                    .setScrimOwner(true)
                    .get();

            dialog.showDialog();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Inicializar la tabla con las columnas correspondientes
     * Agregar accion al boton agregar y busqueda
     */
    @SuppressWarnings("unchecked")
    private void initTable() {
        MFXTableColumn<Alimentadores> monitorColumn = new MFXTableColumn<>("Monitor", false);
        MFXTableColumn<Alimentadores> estanqueColumn = new MFXTableColumn<>("Estanque", false);
        MFXTableColumn<Alimentadores> suministroColumn = new MFXTableColumn<>("Suministro", false);
        MFXTableColumn<Alimentadores> capacidadColumn = new MFXTableColumn<>("Capacidad", false);
        MFXTableColumn<Alimentadores> accionesColumn = new MFXTableColumn<>("Acciones", false);
        MFXTableColumn<Alimentadores> dataColumn = new MFXTableColumn<>("Alimentador", false);
        MFXTableColumn<Alimentadores> idAlimentadorColumn = new MFXTableColumn<>("ID Alimentador", false);
        accionesColumn.setRowCellFactory(x -> {
            MFXTableRowCell<Alimentadores, String> cell;
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fxml/panelAcciones.fxml"));
                Node customNode = fxmlLoader.load();
                ImageView btnEeditar = (ImageView) customNode.lookup("#btnEditar");
                ImageView btnEliminar = (ImageView) customNode.lookup("#btnEliminar");
                ImageView btnVer = (ImageView) customNode.lookup("#btnVer");
                cell = new MFXTableRowCell<>(alimentador -> {
                    btnEeditar.setOnMouseClicked(event -> {
                        AgregarAlimentadorController controlador = handlebtnAgregarAlimentador(true);
                        controlador.setUpdateAlimentador(alimentador);
                    });
                    btnEliminar.setOnMouseClicked(event -> {
                        deleteSelected(alimentador);
                    });
                    btnVer.setOnMouseClicked(event -> {
                        mostrarDetallesAlimentador(alimentador);
                    });
                    return alimentador.getEmpty();
                });

                cell.setGraphic(customNode);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return cell;
        });

        dataColumn.setRowCellFactory(data -> {
            MFXTableRowCell<Alimentadores, String> cell;
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fxml/panelInfo.fxml"));
                Node customNode = fxmlLoader.load();
                Label lblNombre = (Label) customNode.lookup("#lblNombre");
                Label lblMAC = (Label) customNode.lookup("#lblMAC");

                cell = new MFXTableRowCell<>(alimentador -> {
                    String cadenaModificada = alimentador.getMAC().replaceAll("(.{2})", "$1:");
                    cadenaModificada = cadenaModificada.endsWith(":")
                            ? cadenaModificada.substring(0, cadenaModificada.length() - 1)
                            : cadenaModificada;
                    lblMAC.setText(cadenaModificada);
                    lblMAC.setText(alimentador.getMAC());
                    lblNombre.setText(alimentador.getNombre());
                    return alimentador.getEmpty();
                });
                // cell.setOnMouseClicked(event -> {
                // MFXTableRow<Alimentadores> row = (MFXTableRow<Alimentadores>)
                // cell.getParent();
                // int rowIndex = row.getIndex();
                // Alimentadores alimentador = tblAlimentador.getItems().get(rowIndex);
                //
                // System.out.println("ID del Alimentador: " + alimentador.getIdAlimentador());
                // });
                cell.setGraphic(customNode);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return cell;
        });

        monitorColumn.setRowCellFactory(x -> {
            MFXTableRowCell<Alimentadores, String> cell = new MFXTableRowCell<>(
                    alimentador -> alimentador.getMonitorObject().getIdMonitor_disp());
            return cell;
        });
        estanqueColumn.setRowCellFactory(x -> {
            MFXTableRowCell<Alimentadores, String> cell = new MFXTableRowCell<>(
                    alimentador -> alimentador.getEstanqueObject().getNombre());
            return cell;
        });

        suministroColumn.setRowCellFactory(x -> {
            MFXTableRowCell<Alimentadores, String> cell = new MFXTableRowCell<>(
                    alimentador -> alimentador.getSumunistro_electronico() == null ? ""
                            : alimentador.getSumunistro_electronico().name());
            return cell;
        });
        idAlimentadorColumn.setRowCellFactory(x -> {
            MFXTableRowCell<Alimentadores, String> cell = new MFXTableRowCell<>(
                    alimentador -> alimentador.getIdAlimentador_disp());
            return cell;
        });
        capacidadColumn.setRowCellFactory(x -> {
            MFXTableRowCell<Alimentadores, String> cell = new MFXTableRowCell<>(
                    alimentador -> alimentador.getCapacidad() + " KG");
            return cell;
        });

        tblAlimentador.getTableColumns().addAll(dataColumn, idAlimentadorColumn, estanqueColumn, monitorColumn,
                suministroColumn, capacidadColumn, accionesColumn);

        tblAlimentador.getFilters().addAll(
                new StringFilter<>("Alimentador", Alimentadores::getNombre),
                new StringFilter<>("MAC", Alimentadores::getMAC),
                new IntegerFilter<>("Capacidad", x -> Integer.parseInt(x.getCapacidad())),
                new BooleanFilter<>("Activo", x -> x.getSenal() == 1));

        // tblAlimentador.autosizeColumnsOnInitialization();
        When.onChanged(tblAlimentador.itemsProperty())
                .then((oldValue, newValue) -> tblAlimentador.autosizeColumns())
                .listen();

        tblAlimentador.widthProperty().addListener((obs, oldWidth, newWidth) -> {
            double totalWidth = tblAlimentador.getWidth();
            for (var x : tblAlimentador.getTableColumns())
                x.setPrefWidth(totalWidth * 0.14);
        });

        tblAlimentador.setTableRowFactory(tv -> {
            MFXTableRow<Alimentadores> row = new MFXTableRow<>(tblAlimentador, tv);
            row.setPrefHeight(45);
            return row;
        });
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        btnAgregar.setOnMouseClicked(event -> {
            handlebtnAgregarAlimentador(false);
        });

        initTable();

        ImageView btnBuscar = new ImageView(
                new Image(String.valueOf(MainApplication.class.getResource("images/search.png"))));
        btnBuscar.setCursor(Cursor.HAND);
        btnBuscar.setFitHeight(24);
        btnBuscar.setFitWidth(24);
        btnBuscar.setOnMouseClicked(e -> loadDataTable(txtBusqueda.getText()));

        VBox vbox = new VBox(btnBuscar); // Coloca el StackPane dentro de un VBox
        vbox.setAlignment(Pos.CENTER);
        vbox.setCursor(Cursor.HAND);
        vbox.setPrefHeight(40);
        vbox.setOnMouseClicked(e -> loadDataTable(txtBusqueda.getText()));
        txtBusqueda.setTrailingIcon(vbox);
        txtBusqueda.setOnKeyReleased(keyEvent -> {
            if (txtBusqueda.getText().isBlank())
                loadDataTable("");
            if (keyEvent.getCode() == KeyCode.ENTER)
                loadDataTable(txtBusqueda.getText());
        });
        loadDataTable("");

    }

    @Override
    public void setupShortcuts(Scene scene) {
        tblAlimentador.getSelectionModel().setAllowsMultipleSelection(false);
        tblAlimentador.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            switch (event.getCode()) {
                case DOWN -> {
                    Constants.moveSelectecion(tblAlimentador, true);
                    event.consume();
                }
                case UP -> {
                    Constants.moveSelectecion(tblAlimentador, false);
                    event.consume();
                }
                default -> throw new IllegalArgumentException("Unexpected value: " + event.getCode());
            }
        });

        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.F, KeyCombination.CONTROL_DOWN),
                () -> txtBusqueda.requestFocus());
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.INSERT), () -> handlebtnAgregarAlimentador(false));
        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.T, KeyCombination.CONTROL_DOWN), () -> {
            if (tblAlimentador.getItems().isEmpty())
                return;
            tblAlimentador.getSelectionModel().selectIndex(0);
            tblAlimentador.scrollTo(0);
            tblAlimentador.requestFocus();
        });

        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.E, KeyCombination.CONTROL_DOWN), () -> {
            Alimentadores selected = tblAlimentador.getSelectionModel().getSelectedValue();
            if (selected == null) {
                new Alert(Alert.AlertType.ERROR, "Seleccione un alimentador!").showAndWait();
                return;
            }
            AgregarAlimentadorController controlador = handlebtnAgregarAlimentador(true);
            controlador.setUpdateAlimentador(selected);

        });

        scene.getAccelerators().put(new KeyCodeCombination(KeyCode.DELETE), () -> {
            Alimentadores selected = tblAlimentador.getSelectionModel().getSelectedValue();
            if (selected == null) {
                new Alert(Alert.AlertType.ERROR, "Seleccione un alimentador!").showAndWait();
                return;
            }
            deleteSelected(selected);

        });

    }
}
