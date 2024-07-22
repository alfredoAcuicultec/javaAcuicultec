package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import com.acuicultec.acuicultec.MainApplication;
import com.acuicultec.acuicultec.Models.Alimentadores;
import com.acuicultec.acuicultec.Models.AlimentadoresDAO;
import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.controls.MFXPaginatedTableView;
import io.github.palexdev.materialfx.controls.MFXTableColumn;
import io.github.palexdev.materialfx.controls.MFXTextField;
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
import javafx.scene.Node;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.sql.ResultSet;
import java.util.Comparator;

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
        MFXTableColumn<Alimentadores> nombreColumn = new MFXTableColumn<>("Nombre", false, Comparator.comparing(Alimentadores::getNombre));
        MFXTableColumn<Alimentadores> MACColumn = new MFXTableColumn<>("MAC", false, Comparator.comparing(Alimentadores::getMAC));
        MFXTableColumn<Alimentadores> estanqueColumn = new MFXTableColumn<>("Estanque", false, Comparator.comparing(Alimentadores::getIdEstanque));
        MFXTableColumn<Alimentadores> monitorColumn = new MFXTableColumn<>("Monitor", false, Comparator.comparing(Alimentadores::getIdMonitor));
        MFXTableColumn<Alimentadores> suministroColumn = new MFXTableColumn<>("Suministro", false, Comparator.comparing(Alimentadores::getSumunistro_electronico));
        MFXTableColumn<Alimentadores> capacidadColumn = new MFXTableColumn<>("Capacidad", false, Comparator.comparing(Alimentadores::getCapacidad));


        nombreColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Alimentadores::getNombre));
        MACColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Alimentadores::getMAC));
        estanqueColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Alimentadores::getIdEstanque));
        monitorColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Alimentadores::getIdMonitor));
        suministroColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Alimentadores::getSumunistro_electronico));
        capacidadColumn.setRowCellFactory(x -> new MFXTableRowCell<>(Alimentadores::getCapacidad));

        tblDatos.getTableColumns().addAll(nombreColumn, MACColumn, estanqueColumn, monitorColumn, suministroColumn, capacidadColumn);
        tblDatos.getFilters().addAll(
                new StringFilter<>("Nombre", Alimentadores::getNombre),
                new StringFilter<>("MAC", Alimentadores::getMAC)
        );


        tblDatos.setItems(AlimentadoresDAO.getInstance().obtenerRegistros(""));
        
        tblDatos.autosizeColumnsOnInitialization();

		When.onChanged(tblDatos.currentPageProperty())
				.then((oldValue, newValue) -> tblDatos.autosizeColumns())
				.listen();


                
    }
}
