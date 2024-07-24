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
import io.github.palexdev.materialfx.filter.IntegerFilter;
import io.github.palexdev.materialfx.filter.StringFilter;
import io.github.palexdev.materialfx.utils.others.observables.When;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;

import javafx.stage.Modality;
import javafx.stage.Stage;

import java.sql.ResultSet;
import java.util.Comparator;

import javafx.scene.control.TableRow;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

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

    @FXML
    private MFXPaginatedTableView<Alimentadores> tblDatos;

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

        MFXTableColumn<Alimentadores> monitorColumn = new MFXTableColumn<>("Monitor", false);
        MFXTableColumn<Alimentadores> estanqueColumn = new MFXTableColumn<>("Estanque", false);
        MFXTableColumn<Alimentadores> suministroColumn = new MFXTableColumn<>("Suministro", false, Comparator.comparing(Alimentadores::getSumunistro_electronico));
        MFXTableColumn<Alimentadores> capacidadColumn = new MFXTableColumn<>("Capacidad", false, Comparator.comparing(Alimentadores::getCapacidad));
        MFXTableColumn<Alimentadores> accionesColumn = new MFXTableColumn<>("Acciones", false);
        MFXTableColumn<Alimentadores> actionColumn = new MFXTableColumn<>("Alimentador", false, Comparator.comparing(Alimentadores::getNombre));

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
                            System.out.println("Eliminar");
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
        actionColumn.setRowCellFactory(alimentador -> {
            MFXTableRowCell<Alimentadores, String> cell = new MFXTableRowCell<>(Alimentadores::getEmpty);
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(MainApplication.class.getResource("fxml/panelInfoAlimentadores.fxml"));
                fxmlLoader.setController(new Object() {
                    @FXML private Label lblNombre;
                    @FXML private Label lblMAC;
                    @FXML
                    private void initialize() {
                        lblNombre.setText(alimentador.getNombre());
                        String cadenaModificada = alimentador.getMAC().replaceAll("(.{2})", "$1:");
                        cadenaModificada = cadenaModificada.endsWith(":") ? cadenaModificada.substring(0, cadenaModificada.length() - 1) : cadenaModificada;
                        lblMAC.setText(cadenaModificada);
                    }
                });
                Node customNode = fxmlLoader.load();
                cell.setGraphic(customNode);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            return cell;
        });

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

        tblDatos.getTableColumns().addAll(actionColumn, estanqueColumn, monitorColumn, suministroColumn, capacidadColumn, accionesColumn);


        tblDatos.getFilters().addAll(
                new StringFilter<>("Alimentador", Alimentadores::getNombre),
                new StringFilter<>("MAC", Alimentadores::getMAC),
                new IntegerFilter<>("Capacidad", x -> Integer.parseInt(x.getCapacidad()))
        );



        tblDatos.setItems(AlimentadoresDAO.getInstance().getData(""));
        tblDatos.autosizeColumnsOnInitialization();

		When.onChanged(tblDatos.currentPageProperty())
				.then((oldValue, newValue) -> tblDatos.autosizeColumns())
				.listen();

        tblDatos.setTableRowFactory(tv -> {
            MFXTableRow<Alimentadores> row = new MFXTableRow<>(tblDatos, tv);
            row.setPrefHeight(45);
            return row;
        });
    }

}






