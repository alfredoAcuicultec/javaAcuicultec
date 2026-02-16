package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Classes.Constants;
import com.acuicultec.acuicultec.Models.*;
import io.github.palexdev.materialfx.controls.*;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Control;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.KeyCode;
//import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import javafx.util.converter.DefaultStringConverter;
//import javafx.util.converter.IntegerStringConverter;
//import lombok.Setter;
//import org.controlsfx.control.textfield.TextFields;
import org.controlsfx.validation.Severity;
import org.controlsfx.validation.ValidationResult;
import org.controlsfx.validation.ValidationSupport;
import org.controlsfx.validation.Validator;
//import org.controlsfx.validation.decoration.ValidationDecoration;

import java.net.URL;
import java.util.ArrayList;
//import java.util.List;
import java.util.ResourceBundle;
//import java.util.function.UnaryOperator;
import java.util.regex.Pattern;

/**
 * Clase controladora para añadir un nuevo alimentador con soporte de
 * validación.
 * Inicializa campos de texto y cuadros combinados para detalles del
 * alimentador.
 * Proporciona métodos para establecer/actualizar la información del alimentador
 * y manejar acciones de adición/actualización.
 * Implementa la validación para el ID del alimentador y la dirección MAC.
 */
public class AgregarAlimentadorController implements Initializable {

    @FXML
    private MFXTextField txtNombre;
    @FXML
    private MFXTextField txtMAC;
    @FXML
    private MFXTextField txtCapacidad;
    @FXML
    private MFXComboBox<Alimentadores.SuministroElectronicoAlimentador> cmbSuministro;
    @FXML
    private MFXComboBox<Estanques> cmbEstanque;
    @FXML
    private MFXComboBox<Monitores> cmbMonitor;
    @FXML
    private MFXTextField txtIdAlimentador;
    @FXML
    private MFXButton btnAgregar;

    ArrayList<ValidationSupport> listaValidacion = new ArrayList<>();
    ObservableList<Alimentadores> obser = FXCollections.observableArrayList();

    Alimentadores updateAlimentador;

    /**
     * Establece la actualización de la información del alimentador basándose en el
     * objeto Alimentadores proporcionado.
     * Actualiza los elementos de la interfaz de usuario con los detalles del
     * alimentador, como el nombre, la dirección MAC, la capacidad, etc.
     * Maneja la selección de los elementos correspondientes en los cuadros
     * combinados para estanque, monitor y suministro.
     */
    public void setUpdateAlimentador(Alimentadores alimentador) {
        this.updateAlimentador = alimentador;
        btnAgregar.setText("Actualizar");
        cmbEstanque.selectItem(cmbEstanque.getItems().stream()
                .filter(x -> x.getIdEstanque() == alimentador.getIdEstanque()).findFirst().orElse(null));
        txtIdAlimentador.setText(alimentador.getIdAlimentador_disp());
        txtNombre.setText(alimentador.getNombre());
        txtCapacidad.setText(alimentador.getCapacidad());
        txtMAC.setText(alimentador.getMAC());
        cmbMonitor.selectItem(cmbMonitor.getItems().stream().filter(x -> x.getIdMonitor() == alimentador.getIdMonitor())
                .findFirst().orElse(null));
        if (alimentador.getSumunistro_electronico() != null)
            cmbSuministro.selectItem(cmbSuministro.getItems().stream()
                    .filter(x -> x.name().equalsIgnoreCase(alimentador.getSumunistro_electronico().name())).findFirst()
                    .orElse(null));
    }

    /**
     * Accion que agrega/actualiza registro en la tabla Alimentador.
     * Valida los campos de texto y cuadros combinados antes de agregar/actualizar.
     * Si la validación falla, se muestra un mensaje de error.
     * Si la validación es exitosa, se agrega/actualiza el registro y se cierra la
     * ventana.
     */
    @FXML
    private void handleAddButton() {

        for (ValidationSupport vs : listaValidacion) {
            vs.initInitialDecoration();
            if (!vs.getValidationResult().getErrors().isEmpty()) {
                return;
            }
        }
        Alimentadores alimentadores = new Alimentadores();

        alimentadores.setNombre(txtNombre.getText());
        alimentadores.setMAC(txtMAC.getText().toUpperCase());
        alimentadores.setSumunistro_electronico(cmbSuministro.getSelectedItem());
        alimentadores.setIdEstanque(cmbEstanque.getSelectedItem().getIdEstanque());
        alimentadores.setIdMonitor(cmbMonitor.getSelectedItem().getIdMonitor());
        if (txtIdAlimentador.getText() == null || txtIdAlimentador.getText().isBlank()) {
            Constants.generarNotificacion("Error", "Debe ingresar un identificador HEX para el alimentador", 3)
                    .showError();
            return;
        }
        alimentadores.setIdAlimentador_disp(txtIdAlimentador.getText().toUpperCase());
        alimentadores.setIdAlimento(1);
        // alimentadores.setIdRutina(91);
        // alimentadores.setIdHidrofono(1);
        // alimentadores.setIdRutina_hidrofono(1);
        alimentadores.setCapacidad(
                !txtCapacidad.getText().isBlank() ? txtCapacidad.getText() : txtCapacidad.getPromptText());

        boolean failed = false;
        if (updateAlimentador != null) {
            alimentadores.setIdAlimentador(updateAlimentador.getIdAlimentador());
            alimentadores.setIdAlimentador_disp(updateAlimentador.getIdAlimentador_disp());
            if (!AlimentadoresDAO.getInstance().update(alimentadores, txtIdAlimentador.getText().toUpperCase()))
                failed = true;
        } else {
            if (!AlimentadoresDAO.getInstance().insert(alimentadores))
                failed = true;
        }
        if (!failed) {
            ((Stage) cmbSuministro.getScene().getWindow()).close();
            Constants.generarNotificacion("OK", "Accion realizada correctamente", 2).showInformation();
        } else {
            Constants.generarNotificacion("Error", "La accion no se pudo completar correctamente", 3).showWarning();
        }

    }

    /**
     * Inicializa el combobox monitor
     * Agrega filtro comobo busqueda rapida/autocompletado de los registros
     * Agrega validación de que el campo no quede vacio.
     */
    private void initCmbMonitor() {
        ObservableList<Monitores> lista = MonitoresDAO.getInstance().getData("");
        cmbMonitor.setItems(lista);
        cmbMonitor.setConverter(new StringConverter<Monitores>() {
            @Override
            public String toString(Monitores monitores) {
                return (monitores != null) ? monitores.getIdMonitor_disp() : "";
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
                    lista.filtered(item -> item.getIdMonitor_disp().toLowerCase().contains(newValue.toLowerCase())));
            if (!filteredItems.isEmpty())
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
                if (!filteredItems.isEmpty()) {
                    cmbMonitor.selectItem(filteredItems.getFirst());
                    cmbMonitor.setText(filteredItems.getFirst().getIdMonitor_disp());
                } else if (cmbMonitor.getSelectedItem() != null) {
                    cmbMonitor.clearSelection();
                }
                cmbMonitor.setMeasureUnit("");
            }

        });
        ValidationSupport vs = new ValidationSupport();
        vs.registerValidator(cmbMonitor, (Control c, String value) -> ValidationResult.fromErrorIf(c,
                "Seleccione un monitor", ((MFXComboBox<?>) c).getSelectedItem() == null));
        listaValidacion.add(vs);
    }

    /**
     * Inicializa el combobox Estanque
     * Agrega filtro comobo busqueda rapida/autocompletado de los registros
     * Agrega validación de que el campo no quede vacio.
     * Agrega autocompletado del campo
     */
    private void initCmbEstanque() {
        ObservableList<Estanques> lista = EstanquesDAO.getInstance().getData("");
        cmbEstanque.setItems(lista);
        cmbEstanque.setConverter(new StringConverter<Estanques>() {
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
                    lista.filtered(item -> item.getNombre().toLowerCase().contains(newValue.toLowerCase())));
            if (!filteredItems.isEmpty())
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
            if (!isNowFocused) {
                if (!filteredItems.isEmpty()) {
                    cmbEstanque.selectItem(filteredItems.getFirst());
                    cmbEstanque.setText(filteredItems.getFirst().getNombre());

                } else if (cmbEstanque.getSelectedItem() != null) {
                    cmbEstanque.clearSelection();
                }
                cmbEstanque.setMeasureUnit("");
            }
        });
        ValidationSupport vs = new ValidationSupport();
        vs.registerValidator(cmbEstanque, (Control c, String value) -> ValidationResult.fromErrorIf(c,
                "Seleccione un estanque", ((MFXComboBox<?>) c).getSelectedItem() == null));
        listaValidacion.add(vs);
    }

    /**
     * Inicializa el comobobx semunistro
     * Agrega filtro comobo busqueda rapida/autocompletado de los registros
     * Agrega validación de que el campo no quede vacio.
     * Agrega autocompletado del campo
     */
    private void initCmbSuministro() {
        ObservableList<Alimentadores.SuministroElectronicoAlimentador> lista = FXCollections.observableArrayList();
        lista.add(Alimentadores.SuministroElectronicoAlimentador.P);
        lista.add(Alimentadores.SuministroElectronicoAlimentador.A);
        cmbSuministro.setItems(lista);
        cmbSuministro.setConverter(new StringConverter<Alimentadores.SuministroElectronicoAlimentador>() {
            @Override
            public String toString(Alimentadores.SuministroElectronicoAlimentador suministroElectronicoAlimentador) {
                return (suministroElectronicoAlimentador != null)
                        ? suministroElectronicoAlimentador.name().equals("A") ? "C. A" : "P"
                        : "";
            }

            @Override
            public Alimentadores.SuministroElectronicoAlimentador fromString(String s) {
                return null;
            }
        });
        cmbSuministro.selectFirst();
        ObservableList<Alimentadores.SuministroElectronicoAlimentador> filteredItems = FXCollections
                .observableArrayList(lista);
        cmbSuministro.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredItems.setAll(
                    lista.filtered(item -> item.name().toLowerCase().contains(newValue.toLowerCase())));
            if (!filteredItems.isEmpty())
                cmbSuministro.setMeasureUnit(filteredItems.getFirst().name());
            else
                cmbSuministro.setMeasureUnit("");

        });
        cmbSuministro.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.ENTER) {
                if (!filteredItems.isEmpty()) {
                    var first = filteredItems.getFirst();
                    cmbSuministro.selectItem(first);
                    cmbSuministro.setText(first.name());
                    cmbSuministro.positionCaret(first.name().length());
                    cmbSuministro.setMeasureUnit("");
                }
                event.consume(); // Evitar que el evento se propague
            }
        });
        cmbSuministro.setOnAction(event -> {
            cmbSuministro.setMeasureUnit("");
        });
        cmbSuministro.delegateFocusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (!isNowFocused) {
                if (!filteredItems.isEmpty()) {
                    cmbSuministro.selectItem(filteredItems.getFirst());
                    cmbSuministro.setText(filteredItems.getFirst().name());
                } else {
                    cmbSuministro.selectFirst();
                }
                cmbSuministro.setMeasureUnit("");
            }
        });
        // Validator
        ValidationSupport vs = new ValidationSupport();
        vs.registerValidator(cmbSuministro, (Control c, String value) -> ValidationResult.fromErrorIf(c,
                "Seleccione el tipo de suministro", ((MFXComboBox<?>) c).getSelectedItem() == null));
        vs.setErrorDecorationEnabled(true);
        listaValidacion.add(vs);
    }

    /**
     * Agrega validacion de algunos campos
     * Se mandar a llamar los metodos
     * 
     * @param url
     * @param resourceBundle
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ValidationSupport txtAlimentadorVS = new ValidationSupport();
        obser.clear();
        obser.setAll(AlimentadoresDAO.getInstance().getData(""));

        txtAlimentadorVS.registerValidator(txtIdAlimentador, Validator.combine((Control c, String value) -> { // primer
                                                                                                              // validacion
            boolean condition = value == null ? true : !Pattern.matches("^[a-fA-F0-9]{3}$", value);
            return ValidationResult.fromMessageIf(c, "Tamaño incorrecto", Severity.ERROR, condition);
        }, (Control c, String value) -> { // segunda validacion (que el elemento no exista en la bd)
            if (value.isBlank())
                value = ((MFXTextField) c).getPromptText();
            String finalValue = value;
            boolean encontrado = obser.stream().anyMatch(x -> x.getIdAlimentador_disp().equalsIgnoreCase(finalValue));
            if (encontrado && updateAlimentador != null
                    && updateAlimentador.getIdAlimentador_disp().equalsIgnoreCase(finalValue)) {
                encontrado = false;
            }
            return ValidationResult.fromErrorIf(c, "Este nombre ya existe", encontrado);
        }));

        cmbMonitor.delegateSetTextFormatter(new TextFormatter<>(new DefaultStringConverter(), null, change -> {
            String newText = change.getControlNewText();
            if (newText.matches("([a-fA-F0-9]*)")) {
                return change;
            } else {
                return null; // Rechazar el cambio
            }
        }));
        ValidationSupport txtMACVS = new ValidationSupport();
        txtMACVS.registerValidator(txtMAC, Validator.combine((Control c, String value) -> {
            boolean condition = value == null ? true : !Pattern.matches("^(.{0}|[a-fA-F0-9]{8})$", value);
            return ValidationResult.fromMessageIf(c, "Tamaño de MAC incorrecto", Severity.ERROR, condition);
        }, (Control c, String value) -> {
            if (value.isBlank())
                value = ((MFXTextField) c).getPromptText();
            String finalValue = value;
            boolean encontrado = obser.stream().anyMatch(x -> x.getMAC().equalsIgnoreCase(finalValue));
            if (encontrado && updateAlimentador != null && updateAlimentador.getMAC().equalsIgnoreCase(finalValue)) {
                encontrado = false;
            }
            return ValidationResult.fromErrorIf(c, "Esta MAC ya existe", encontrado);
        }));
        initCmbEstanque();
        listaValidacion.add(txtAlimentadorVS);

        listaValidacion.add(txtMACVS);
        initCmbMonitor();
        initCmbSuministro();
        Constants.formatMAC(txtMAC);
        Constants.formatMAC(txtIdAlimentador);
        Constants.formatOnlyNumber(txtCapacidad);

    }

}
