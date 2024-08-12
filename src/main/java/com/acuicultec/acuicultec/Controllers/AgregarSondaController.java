package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Classes.Constants;
import com.acuicultec.acuicultec.Models.*;
import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.controls.MFXCheckbox;
import io.github.palexdev.materialfx.controls.MFXComboBox;
import io.github.palexdev.materialfx.controls.MFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Control;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.controlsfx.validation.ValidationResult;
import org.controlsfx.validation.ValidationSupport;
import org.controlsfx.validation.Validator;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

/**
 * Clase controladora para gestionar la adición de un nuevo sensor.
 * Inicializa los componentes necesarios y gestiona la adición/actualización de los datos del sensor.
 */
public class AgregarSondaController implements Initializable {


    ArrayList<ValidationSupport> listaValidacion = new ArrayList<>();
    ObservableList<Sondas> obser = FXCollections.observableArrayList();

    @FXML private GridPane parentDialogSonda;

    @FXML private MFXTextField txtIDSonda;
    @FXML private MFXTextField txtMAC;
    @FXML private MFXTextField txtNumero;
    @FXML private MFXTextField txtID;
    @FXML private MFXComboBox<Estanques> cmbEstanque;
    @FXML private MFXComboBox<Monitores> cmbMonitor;
    @FXML private MFXCheckbox cbTemperatura;
    @FXML private MFXCheckbox cbOxigeno;
    @FXML private MFXCheckbox cbSaturacion;
    @FXML private MFXCheckbox cbSalinidad;
    @FXML private MFXCheckbox cbConductividad;
    @FXML private MFXCheckbox cbPH;
    @FXML private MFXCheckbox cbORP;
    @FXML private MFXCheckbox cbAmonio;
    @FXML private MFXCheckbox cbAmoniaco;
    @FXML private MFXCheckbox cbPotasio;
    @FXML private MFXButton btnAgregarSonda;

    Sondas updateSonda;

    /**
     *  Inserta la informacion de la sonda en el formulario para su actualizacion
     * @param sonda Sonda a actualizar
     */
    public void setUpdateSonda(Sondas sonda){
        this.updateSonda = sonda;
        txtIDSonda.setText(sonda.getIdsonda_disp());
        txtMAC.setText(sonda.getMac());
        txtNumero.setText(sonda.getNumero());
        txtID.setText(sonda.getIdentificador());
        cbTemperatura.setSelected(sonda.getS1() == 1);
        cbOxigeno.setSelected(sonda.getS2() == 1);
        cbSaturacion.setSelected(sonda.getS3() == 1);
        cbSalinidad.setSelected(sonda.getS4() == 1);
        cbConductividad.setSelected(sonda.getS5() == 1);
        cbPH.setSelected(sonda.getS6() == 1);
        cbORP.setSelected(sonda.getS7() == 1);
        cbAmonio.setSelected(sonda.getS8() == 1);
        cbAmoniaco.setSelected(sonda.getS9() == 1);
        cbPotasio.setSelected(sonda.getS10() == 1);
        cmbEstanque.selectItem(cmbEstanque.getItems().stream().filter(e -> e.getIdEstanque() == sonda.getIdEstanque()).findFirst().orElse(null));
        if (sonda.getIdMonitor() != 0)
            cmbMonitor.selectItem(cmbMonitor.getItems().stream().filter(e -> e.getIdMonitor() == sonda.getIdMonitor()).findFirst().orElse(null));
        btnAgregarSonda.setText("Actualizar");
    }

    /**
     * Valida que todos los campos esten llenos
     * Metodo que se encarga de agregar/actualizar una sonda
     */
    @FXML
    private void handleAddButton() {

        for (ValidationSupport vs : listaValidacion){
            vs.initInitialDecoration();
            if (!vs.getValidationResult().getErrors().isEmpty()){
                return;
            }
        }
        Sondas sonda = new Sondas();

        sonda.setIdsonda_disp(!txtIDSonda.getText().isBlank() ? txtIDSonda.getText() : txtIDSonda.getPromptText());
        sonda.setMac(!txtMAC.getText().isBlank() ? txtMAC.getText() : txtMAC.getPromptText());
        sonda.setNumero(!txtNumero.getText().isBlank() ? txtNumero.getText() : txtNumero.getPromptText());
        sonda.setIdentificador(!txtID.getText().isBlank() ? txtID.getText() : txtID.getPromptText());
        sonda.setS1(cbTemperatura.isSelected() ? 1 : 0);
        sonda.setS2(cbOxigeno.isSelected() ? 1 : 0);
        sonda.setS3(cbSaturacion.isSelected() ? 1 : 0);
        sonda.setS4(cbSalinidad.isSelected() ? 1 : 0);
        sonda.setS5(cbConductividad.isSelected() ? 1 : 0);
        sonda.setS6(cbPH.isSelected() ? 1 : 0);
        sonda.setS7(cbORP.isSelected() ? 1 : 0);
        sonda.setS8(cbAmonio.isSelected() ? 1 : 0);
        sonda.setS9(cbAmoniaco.isSelected() ? 1 : 0);
        sonda.setS10(cbPotasio.isSelected() ? 1 : 0);
        sonda.setIdEstanque(cmbEstanque.getSelectedItem().getIdEstanque());
        if (cmbMonitor.getSelectedItem() != null)
            sonda.setIdMonitor(cmbMonitor.getSelectedItem().getIdMonitor());

        if (updateSonda != null){
            sonda.setIdSonda(updateSonda.getIdSonda());
            if (SondasDAO.getInstance().update(sonda))
                System.out.println("Actualizado correctamente");
            else
                System.out.println("Error al actualizar");
        }else{
            if (SondasDAO.getInstance().insert(sonda))
                System.out.println("Registrado correctamente");
            else
                System.out.println("Error al registrar");
        }
        Stage stage = (Stage) txtMAC.getScene().getWindow();
        stage.close();

    }

    /**
     * Inicializa el combobox Estanque
     * Agregar filtro/autocompletado
     * Agregar validacion para evitar que quede vacio
     */
    private void initCmbEstanque() {
        ObservableList<Estanques> lista = EstanquesDAO.getInstance().getData("");
        cmbEstanque.setItems(lista);
        cmbEstanque.setConverter(new StringConverter<>() {
            @Override
            public String toString(Estanques estanques) {
                return (estanques != null) ? estanques.getNombre() : "";
            }

            @Override
            public Estanques fromString(String s) {
                return null;
            }
        });


        // Filtrar
        ObservableList<Estanques> filteredItems = FXCollections.observableArrayList(lista);
        cmbEstanque.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredItems.setAll(
                    lista.filtered(item -> item.getNombre().toLowerCase().contains(newValue.toLowerCase()))
            );
            if(!filteredItems.isEmpty())
                cmbEstanque.setMeasureUnit(filteredItems.getFirst().getNombre());
            else
                cmbEstanque.setMeasureUnit("");
        });
        cmbEstanque.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.ENTER) {
                if (!filteredItems.isEmpty()) {
                    var first = filteredItems.getFirst();
                    cmbEstanque.selectItem(first);
                    cmbEstanque.setText(first.getNombre());
                    cmbEstanque.positionCaret(first.getNombre().length());
                    cmbEstanque.setMeasureUnit("");
                }
                event.consume(); // Evitar que el evento se propague
            }
        });

        cmbEstanque.setOnAction(event -> {
            cmbEstanque.setMeasureUnit("");
        });

        cmbEstanque.delegateFocusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (!isNowFocused ) {
                if (!filteredItems.isEmpty()){
                    cmbEstanque.selectItem(filteredItems.getFirst());
                    cmbEstanque.setText(filteredItems.getFirst().getNombre());

                } else if (cmbEstanque.getSelectedItem() != null) {
                    cmbEstanque.clearSelection();
                }
                cmbEstanque.setMeasureUnit("");
            }
        });
        ValidationSupport vs = new ValidationSupport();
        vs.registerValidator(cmbEstanque, (Control c, String value) ->
                ValidationResult.fromErrorIf(c, "Seleccione un estanque", ((MFXComboBox<?>) c).getSelectedItem() == null));
        listaValidacion.add(vs);
    }

    private void initCmbMonitor() {
        ObservableList<Monitores> lista = MonitoresDAO.getInstance().getData("");
        cmbMonitor.setItems(lista);
        cmbMonitor.setConverter(new StringConverter<Monitores>() {
            @Override
            public String toString(Monitores monitores) {
                return  (monitores != null) ? monitores.getIdMonitor_disp() : "";
            }

            @Override
            public Monitores fromString(String s) {
                return null;
            }
        });

        // Filtrar
        ObservableList<Monitores> filteredItems = FXCollections.observableArrayList(lista);
        cmbMonitor.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredItems.setAll(
                    lista.filtered(item -> item.getIdMonitor_disp().toLowerCase().contains(newValue.toLowerCase()))
            );
            if(!filteredItems.isEmpty())
                cmbMonitor.setMeasureUnit(filteredItems.getFirst().getIdMonitor_disp());
            else
                cmbMonitor.setMeasureUnit("");
        });
        cmbMonitor.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.ENTER) {
                if (!filteredItems.isEmpty()) {
                    var first = filteredItems.getFirst();
                    cmbMonitor.selectItem(first);
                    cmbMonitor.setText(first.getIdMonitor_disp());
                    cmbMonitor.positionCaret(first.getIdMonitor_disp().length());
                    cmbMonitor.setMeasureUnit("");
                }
                event.consume(); // Evitar que el evento se propague
            }
        });

        cmbMonitor.setOnAction(event -> {
            cmbMonitor.setMeasureUnit("");
        });
        cmbMonitor.delegateFocusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (!isNowFocused) {
                cmbMonitor.setMeasureUnit("");
            }

        });
    }

    /**
     * Inicializar la clase
     * Agregar validaciones de campos
     * Aplicar mascaras a los campos
     * @param url
     * @param resourceBundle
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        btnAgregarSonda.setOnMouseClicked(e -> {
            handleAddButton();
        });

        ValidationSupport txtMACVS = new ValidationSupport();
        ValidationSupport txtNum = new ValidationSupport();
        txtMACVS.registerValidator(txtMAC, (Validator<String>) (c, value) -> {
            if (value.isBlank())
                value = ((MFXTextField) c).getPromptText();
            String finalValue = value;
            boolean encontrado = obser.stream().anyMatch(x -> x.getMac().equalsIgnoreCase(finalValue));
            if (encontrado && updateSonda != null && updateSonda.getMac().equalsIgnoreCase(finalValue)){
                encontrado = false;
            }
            return ValidationResult.fromErrorIf(c, "Esta MAC ya existe", encontrado);
        });

        txtNum.registerValidator(txtNumero, (Validator<String>) (c, value) -> {
            if (value.isBlank())
                value = ((MFXTextField) c).getPromptText();
            String finalValue = value;
            boolean encontrado = obser.stream().anyMatch(x -> x.getNumero().equalsIgnoreCase(finalValue));
            if (encontrado && updateSonda != null && updateSonda.getNumero().equalsIgnoreCase(finalValue)){
                encontrado = false;
            }
            return ValidationResult.fromErrorIf(c, "Esta MAC ya existe", encontrado);
        });


        initCmbEstanque();
        initCmbMonitor();
        Constants.formatMAC(txtNumero);
        Constants.formatMAC(txtMAC);
        Constants.formatMAC(txtIDSonda);

    }

}
