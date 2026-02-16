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
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import org.controlsfx.validation.ValidationResult;
import org.controlsfx.validation.ValidationSupport;
import org.controlsfx.validation.Validator;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

/**
 * Clase controladora para gestionar la adición de un nuevo estanque.
 * Maneja la validación, la actualización de los tanques existentes, y la
 * inserción de nuevos tanques.
 */
public class AgregarEstanqueController implements Initializable {

    ArrayList<ValidationSupport> listaValidacion = new ArrayList<>();
    ObservableList<Estanques> obser = FXCollections.observableArrayList();

    // campos para comunicar el resultado al invocador del diálogo
    private boolean operationPerformed = false;
    private boolean operationSuccess = false;

    public boolean isOperationPerformed() {
        return operationPerformed;
    }

    public boolean isOperationSuccess() {
        return operationSuccess;
    }

    @FXML
    private MFXButton btnAgregarEstanque;
    @FXML
    TreeView<Clasificacion> treeview;
    @FXML
    MFXTextField txtNombreEstanque;
    @FXML
    MFXTextField txtCapacidadEstanque;
    @FXML
    MFXCheckbox cbActivo;
    @FXML
    MFXTextField txtDensidadEstanque;
    @FXML
    MFXComboBox<Estanques.TipoEstanque> cmbTipoEstanque;

    Estanques updateEstanque;

    /**
     * Metodo recursivo que seleciona un <code>TreeItem</code> dependiendo de la
     * informacion almacenada en <code>getUserData</code>
     * 
     * @param cad      cadena a comparar
     * @param treeItem Hijo donde se inicia la busqueda
     */
    private void selectClasificacion(String cad, TreeItem<Clasificacion> treeItem) {
        for (TreeItem<Clasificacion> c : treeItem.getChildren()) {
            if (c.getGraphic().getUserData().toString().equals(cad)) {
                treeview.getSelectionModel().select(c);
                return;
            }
            selectClasificacion(cad, c);
        }
    }

    /**
     * Metodo que se encarga de actualiza un estanque existente.
     * 
     * @param estanque estanque a actualizar
     */
    public void setUpdateEstanque(Estanques estanque) {
        this.updateEstanque = estanque;
        btnAgregarEstanque.setText("Actualizar");
        txtNombreEstanque.setText(estanque.getNombre());
        txtCapacidadEstanque.setText(estanque.getCapacidad());
        txtDensidadEstanque.setText(estanque.getDensidad().replaceAll("\\D", ""));
        cmbTipoEstanque.selectItem(cmbTipoEstanque.getItems().stream()
                .filter(x -> x.name().equalsIgnoreCase(estanque.getTipo().name())).findFirst().orElse(null));
        cbActivo.setSelected(estanque.getEstado().name().equalsIgnoreCase("A"));
        selectClasificacion(estanque.getClasificacion(), treeview.getRoot());
    }

    /**
     * Metodo que se encarga de agregar/actualizar un nuevo estanque.
     * Si hay errores en la validación, no se agrega/actualiza el estanque.
     */
    @FXML
    private void handleAddButton() {

        for (ValidationSupport vs : listaValidacion) {
            vs.initInitialDecoration();
            if (!vs.getValidationResult().getErrors().isEmpty()) {
                return;
            }
        }
        Estanques estanque = new Estanques();
        estanque.setNombre(!txtNombreEstanque.getText().isBlank() ? txtNombreEstanque.getText()
                : txtNombreEstanque.getPromptText());
        estanque.setCapacidad(!txtCapacidadEstanque.getText().isBlank() ? txtCapacidadEstanque.getText()
                : txtCapacidadEstanque.getPromptText());
        estanque.setEstado(cbActivo.isSelected() ? Estanques.EstadoEstanque.A : Estanques.EstadoEstanque.I);
        estanque.setDensidad(!txtDensidadEstanque.getText().isBlank() ? txtDensidadEstanque.getText()
                : txtDensidadEstanque.getPromptText());
        estanque.setDensidad(estanque.getDensidad() + "/L");
        estanque.setTipo(cmbTipoEstanque.getSelectedItem());
        estanque.setHectarea(1.0);
        var clasificacion = treeview.getSelectionModel().getSelectedItem();
        if (clasificacion == null) {
            return;
        }
        estanque.setClasificacion(clasificacion.getGraphic().getUserData().toString());

        boolean noError = true;
        if (updateEstanque != null) {
            estanque.setIdEstanque(updateEstanque.getIdEstanque());
            if (EstanquesDAO.getInstance().update(estanque)) {

                System.out.println("Actualizado correctamente");
                Constants.generarNotificacion("OK", "Estanque actualizado correctamente", 2).showInformation();

            } else {
                noError = false;
                Constants.generarNotificacion("Error", "Error al actualizar el estanque", 3).showWarning();

            }
        } else {
            if (EstanquesDAO.getInstance().insert(estanque)) {
                System.out.println("Registrado correctamente");
                Constants.generarNotificacion("OK", "Estanque registrado correctamente", 2).showInformation();
            } else {
                noError = false;
                Constants.generarNotificacion("Error", "Error al registrar el estanque", 3).showWarning();

            }
        }
        if (noError)
            ((Stage) cmbTipoEstanque.getScene().getWindow()).close();
    }

    /**
     * Carga hijos recursivamente consultando el DAO por nivel
     * 
     * @param parentItem TreeItem padre donde se agregarán los hijos
     * @param padre      Clasificacion padre
     * @param nivel      nivel actual (2..5)
     */
    private void cargarHijosRecursivo(TreeItem<Clasificacion> parentItem, Clasificacion padre, int nivel) {
        if (nivel > 5)
            return;
        ArrayList<Clasificacion> lista = ClasificacionDAO.getInstance().getClasificacion(nivel);
        if (lista == null || lista.isEmpty())
            return;

        for (Clasificacion c : lista) {
            if (c.getIdPadre() == padre.getIdClasificacion()) {
                TreeItem<Clasificacion> child = new TreeItem<>(c);
                child.setGraphic(new Region());
                // Construimos la cadena de userData: padre.userData + "." + id
                Object parentUserData = parentItem.getGraphic() != null ? parentItem.getGraphic().getUserData() : null;
                String newUserData = (parentUserData != null ? parentUserData.toString()
                        : String.valueOf(padre.getIdClasificacion()))
                        + "." + c.getIdClasificacion();
                child.getGraphic().setUserData(newUserData);

                parentItem.getChildren().add(child);
                parentItem.setExpanded(true);

                // Recursión al siguiente nivel
                cargarHijosRecursivo(child, c, nivel + 1);
            }
        }
    }

    /**
     * Inicializa el TreeView de clasificaciones usando getClasificacion(nivel)
     */
    private void loadTreeView() {
        treeview.setRoot(null);
        var cla = ClasificacionDAO.getInstance().getClasificacion(1);
        TreeItem<Clasificacion> rootItem = new TreeItem<>();
        treeview.setRoot(rootItem);
        treeview.setShowRoot(false);

        if (cla == null)
            return;

        for (Clasificacion c : cla) {
            TreeItem<Clasificacion> parentItem = new TreeItem<>(c);
            parentItem.setGraphic(new Region());
            parentItem.getGraphic().setUserData(String.valueOf(c.getIdClasificacion()));
            rootItem.getChildren().add(parentItem);

            // Cargar hijos desde nivel 2
            cargarHijosRecursivo(parentItem, c, 2);
        }
    }

    /**
     * Inicializa el combobox Tipo
     */
    private void loadCmbTipo() {
        ObservableList<Estanques.TipoEstanque> lista = FXCollections.observableArrayList();
        lista.add(Estanques.TipoEstanque.H);
        lista.add(Estanques.TipoEstanque.T);
        cmbTipoEstanque.setItems(lista);
        cmbTipoEstanque.setConverter(new StringConverter<>() {
            @Override
            public String toString(Estanques.TipoEstanque tipoEstanque) {
                return (tipoEstanque != null)
                        ? tipoEstanque.name().equals("H") ? "Hiper-Intensivo" : "Estanque de tierra"
                        : "";
            }

            @Override
            public Estanques.TipoEstanque fromString(String s) {
                return null;
            }
        });
        cmbTipoEstanque.selectFirst();
    }

    /**
     * Aplica validaciones y llama a los inicializadores.
     * Aplica mascaras a los campos correspondientes
     * 
     * @param url
     * @param resourceBundle
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ValidationSupport txtNombreEstanqueVS = new ValidationSupport();
        obser.clear();
        obser.setAll(EstanquesDAO.getInstance().getData(""));
        txtNombreEstanqueVS.registerValidator(txtNombreEstanque, Validator.combine((Control c, String value) -> {
            if (value.isBlank())
                value = ((MFXTextField) c).getPromptText();
            String finalValue = value;
            boolean encontrado = obser.stream().anyMatch(x -> x.getNombre().equalsIgnoreCase(finalValue));
            if (encontrado && updateEstanque != null && updateEstanque.getNombre().equalsIgnoreCase(finalValue)) {
                encontrado = false;
            }
            return ValidationResult.fromErrorIf(c, "Este nombre ya existe", encontrado);
        }));
        listaValidacion.add(txtNombreEstanqueVS);
        loadTreeView();

        Constants.formatOnlyNumber(txtCapacidadEstanque);
        Constants.formatOnlyNumber(txtDensidadEstanque);
        loadCmbTipo();

    }

}
