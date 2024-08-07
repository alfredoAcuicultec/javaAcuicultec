package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Models.*;
import io.github.palexdev.materialfx.controls.MFXButton;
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
import javafx.stage.Stage;
import javafx.util.StringConverter;
import javafx.util.converter.DefaultStringConverter;
import org.controlsfx.validation.ValidationResult;
import org.controlsfx.validation.ValidationSupport;
import org.controlsfx.validation.Validator;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.function.UnaryOperator;

public class AgregarMonitorController implements Initializable {

    @FXML private MFXTextField txtMonitorHEX;
    @FXML private MFXTextField txtMACMonitor;
    @FXML private MFXTextField txtIdentificador;
    @FXML private MFXComboBox<Monitores.estadoMonitor> cmbEstadoMonitor;
    @FXML private MFXButton btnAgregarMonitor;

    ArrayList<ValidationSupport> listaValidacion = new ArrayList<>();
    ObservableList<Monitores> obser = FXCollections.observableArrayList();

    Monitores updateMonitor;
    public void setUpdateMonitor(Monitores monitor){
        updateMonitor = monitor;
        txtMonitorHEX.setText(monitor.getIdMonitor_disp());
        txtMACMonitor.setText(monitor.getMAC());
        txtIdentificador.setText(monitor.getIdentificador() + "");
        cmbEstadoMonitor.selectItem(cmbEstadoMonitor.getItems().stream().filter(eve -> eve.equals(monitor.getEstado())).findFirst().orElse(null));
        btnAgregarMonitor.setText("Actualizar");
    }


    @FXML
    private void handleAddButton() {

        for (ValidationSupport vs : listaValidacion){
            vs.initInitialDecoration();
            if (!vs.getValidationResult().getErrors().isEmpty()){
                return;
            }
        }
       Monitores monitor = new Monitores();
        monitor.setIdMonitor_disp(!txtMonitorHEX.getText().isBlank() ? txtMonitorHEX.getText() : txtMonitorHEX.getPromptText());
        monitor.setMAC(!txtMACMonitor.getText().isBlank() ? txtMACMonitor.getText() : txtMACMonitor.getPromptText());
        monitor.setIdentificador(!txtIdentificador.getText().isBlank() ? Integer.parseInt(txtIdentificador.getText()) : Integer.parseInt(txtIdentificador.getPromptText()));
        monitor.setEstado(cmbEstadoMonitor.getSelectedItem());

        if (updateMonitor != null){
            monitor.setIdMonitor(updateMonitor.getIdMonitor());
            if (MonitoresDAO.getInstance().update(monitor))
                System.out.println("Actualizado correctamente");
            else
                System.out.println("Error al actualizar");
        }else{
            if (MonitoresDAO.getInstance().insert(monitor))
                System.out.println("Registrado correctamente");
            else
                System.out.println("Error al registrar");
        }
        Stage stage = (Stage) txtMACMonitor.getScene().getWindow();
        stage.close();

    }

    private void initCmbEstado() {
        ObservableList<Monitores.estadoMonitor> lista = FXCollections.observableArrayList();
        lista.add(Monitores.estadoMonitor.E);
        lista.add(Monitores.estadoMonitor.N);
        cmbEstadoMonitor.setItems(lista);
        cmbEstadoMonitor.setConverter(new StringConverter<Monitores.estadoMonitor>() {


            @Override
            public String toString(Monitores.estadoMonitor estadoMonitor) {
                return  (estadoMonitor != null) ? estadoMonitor.name().equals("E") ? "Encendido" : "No Responde" : "";
            }

            @Override
            public Monitores.estadoMonitor fromString(String s) {
                return null;
            }

        });
        cmbEstadoMonitor.selectFirst();


    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        obser.clear();
        obser.setAll(MonitoresDAO.getInstance().getData(""));
        ValidationSupport txtIdentificadorVS = new ValidationSupport();
        ValidationSupport txtMACVS = new ValidationSupport();
        ValidationSupport txtIdenHEX = new ValidationSupport();

        txtIdentificadorVS.registerValidator(txtIdentificador, Validator.combine((Control c, String value) -> {
            if (value.isBlank())
                value = ((MFXTextField) c).getPromptText();
            int finalValue = Integer.parseInt(value);
            boolean encontrado = obser.stream().anyMatch(x -> x.getIdentificador() == finalValue);
            if (encontrado && updateMonitor != null && updateMonitor.getIdentificador() == finalValue){
                encontrado = false;
            }
            return ValidationResult.fromErrorIf(c, "Este identificador ya existe", encontrado);
        }));

        txtMACVS.registerValidator(txtMACMonitor, Validator.combine((Control c, String value) -> {
            if (value.isBlank())
                value = ((MFXTextField) c).getPromptText();
            String finalValue = value;
            boolean encontrado = obser.stream().anyMatch(x -> x.getMAC().equalsIgnoreCase(finalValue));
            if (encontrado && updateMonitor != null && updateMonitor.getMAC().equalsIgnoreCase(finalValue)){
                encontrado = false;
            }
            return ValidationResult.fromErrorIf(c, "Este MAC ya existe", encontrado);
        }));
        txtIdenHEX.registerValidator(txtMonitorHEX, Validator.combine((Control c, String value) -> {
            if (value.isBlank())
                value = ((MFXTextField) c).getPromptText();
            String finalValue = value;
            boolean encontrado = obser.stream().anyMatch(x -> x.getIdMonitor_disp().equalsIgnoreCase(finalValue));
            if (encontrado && updateMonitor != null && updateMonitor.getIdMonitor_disp().equalsIgnoreCase(finalValue)){
                encontrado = false;
            }
            return ValidationResult.fromErrorIf(c, "Este ID HEX ya existe", encontrado);
        }));

        listaValidacion.add(txtIdenHEX);
        listaValidacion.add(txtMACVS);
        listaValidacion.add(txtIdentificadorVS);

        initCmbEstado();
        onlyNumber(txtIdentificador);
        formatMAC(txtMonitorHEX);
        formatMAC(txtMACMonitor);
    }

    private void onlyNumber(MFXTextField texfield){
        TextFormatter<String> formatter = new TextFormatter<>(change -> {
            String newText = change.getControlNewText();
            if (newText.matches("\\d*")) {
                return change;
            }
            return null;
        });
        texfield.delegateSetTextFormatter(formatter);
    }

    private void formatMAC(MFXTextField control){

        UnaryOperator<TextFormatter.Change> filter = change -> {
            String newText = change.getControlNewText();
            if (newText.matches("([a-fA-F0-9]*)")) {
                return change;
            } else {
                return null; // Rechazar el cambio
            }
        };
        TextFormatter<String> formatter = new TextFormatter<>(new DefaultStringConverter(), null, filter);
        control.delegateSetTextFormatter(formatter);
    }

}
