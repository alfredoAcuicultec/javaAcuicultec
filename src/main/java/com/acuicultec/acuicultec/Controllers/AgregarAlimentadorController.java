package com.acuicultec.acuicultec.Controllers;


import com.acuicultec.acuicultec.Models.*;
import io.github.palexdev.materialfx.controls.*;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.util.StringConverter;
import javafx.util.converter.DefaultStringConverter;
import javafx.util.converter.IntegerStringConverter;
import org.controlsfx.control.textfield.TextFields;


import java.net.URL;
import java.util.ResourceBundle;
import java.util.function.UnaryOperator;

public class AgregarAlimentadorController implements Initializable {

    @FXML private MFXTextField txtNombre;
    @FXML private MFXTextField txtMAC;
    @FXML private MFXTextField txtCapacidad;
    @FXML private MFXComboBox<Alimentadores.SuministroElectronicoAlimentador> cmbSuministro;
    @FXML private MFXComboBox<Estanques> cmbEstanque;
    @FXML private MFXComboBox<Monitores> cmbMonitor;
    @FXML private MFXTextField txtIdAlimentador;

    @FXML
    private MFXButton btnAgregar;

    @FXML
    private void handleAddButton(){
        Alimentadores alimentadores = new Alimentadores();
        alimentadores.setNombre(txtNombre.getText());
        alimentadores.setMAC(txtMAC.getText());
        alimentadores.setSumunistro_electronico(cmbSuministro.getSelectedItem());
        alimentadores.setIdEstanque(cmbEstanque.getSelectedItem().getIdEstanque());
        alimentadores.setIdMonitor(cmbMonitor.getSelectedItem().getIdMonitor());
        alimentadores.setIdAlimentador_disp("001");
        alimentadores.setIdAlimento(1);
//        alimentadores.setIdRutina(91);
//        alimentadores.setIdHidrofono(1);
//        alimentadores.setIdRutina_hidrofono(1);
        alimentadores.setCapacidad(txtCapacidad.getText());
        Boolean ok = AlimentadoresDAO.getInstance().insert(alimentadores);
        if (ok) {
            System.out.println("guardado correctamente");
        }else{
            System.out.println("Error al guardar alimentador.");
        }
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
    }

    private void initCmbEstanque(){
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
                    lista.filtered(item -> item.getNombre().toLowerCase().contains(newValue.toLowerCase()))
            );
        });
        cmbEstanque.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.ENTER) {
                if (!filteredItems.isEmpty()) {
                    cmbEstanque.selectItem(filteredItems.getFirst());
                }
                event.consume(); // Evitar que el evento se propague
            }
        });

    }

    private void initCmbSuministro(){
        ObservableList<Alimentadores.SuministroElectronicoAlimentador> lista = FXCollections.observableArrayList();
        lista.add(Alimentadores.SuministroElectronicoAlimentador.P);
        lista.add(Alimentadores.SuministroElectronicoAlimentador.A);
        cmbSuministro.setItems(lista);
        cmbSuministro.setConverter(new StringConverter<Alimentadores.SuministroElectronicoAlimentador>() {
            @Override
            public String toString(Alimentadores.SuministroElectronicoAlimentador suministroElectronicoAlimentador) {
                return  (suministroElectronicoAlimentador != null) ? suministroElectronicoAlimentador.name().equals("A") ? "C. A" : "C. P" : "";
            }

            @Override
            public Alimentadores.SuministroElectronicoAlimentador fromString(String s) {
                return null;
            }
        });
        cmbSuministro.selectFirst();
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initCmbEstanque();
        initCmbSuministro();
        initCmbMonitor();


        formatOnlyNumber(txtCapacidad);
//        formatMAC(txtMAC);
    }

    private void formatOnlyNumber(MFXTextField control){
        StringConverter<Integer> converter = new IntegerStringConverter();
        UnaryOperator<TextFormatter.Change> filter = change -> {
            String newText = change.getControlNewText();
            if (newText.matches("\\d*")) {

                return change;
            } else {
                return null; // Rechazar el cambio
            }
        };
        TextFormatter<Integer> formatter = new TextFormatter<>(converter, null, filter);
        control.delegateSetTextFormatter(formatter);
    }

    private void formatMAC(MFXTextField control){

        UnaryOperator<TextFormatter.Change> filter = change -> {
            String newText = change.getControlNewText();
            if (newText.matches("([a-fA-F0-9]*){0,12}")) {
                return change;
            } else {
                return null; // Rechazar el cambio
            }
        };
        TextFormatter<String> formatter = new TextFormatter<>(new DefaultStringConverter(), null, filter);
        control.delegateSetTextFormatter(formatter);
    }

    private String formatMacAddress(String text) {
        if (text.length() > 12) {
            text = text.substring(0, 12);
        }
        StringBuilder formattedText = new StringBuilder(text);
        for (int i = 2; i < formattedText.length(); i += 3) {
            formattedText.insert(i, ':');
        }

        return formattedText.toString();
    }

    @FXML
    public void handleKeyReleased(javafx.scene.input.KeyEvent keyEvent) {
        String text = txtMAC.getText();
        if (!text.matches("([a-fA-F0-9:]*){0,12}")){
            txtMAC.setStyle("-fx-border-color: red");
        } else {
            txtMAC.setStyle("-fx-border-color: blue");
        }
    }

}






