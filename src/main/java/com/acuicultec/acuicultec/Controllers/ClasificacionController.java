package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.MainApplication;
import com.acuicultec.acuicultec.Classes.Constants;
import com.acuicultec.acuicultec.Models.Clasificacion;
import com.acuicultec.acuicultec.Models.ClasificacionDAO;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.TextFieldTreeCell;
import javafx.util.StringConverter;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import com.acuicultec.acuicultec.Classes.Dialog;
//import com.acuicultec.acuicultec.MainApplication;
import javafx.scene.layout.BorderPane;

public class ClasificacionController implements Initializable {
    @FXML
    private BorderPane parentClasificacion;
    @FXML
    private TreeView<Clasificacion> treeview;
    @FXML
    private Button btnAgregar;
    @FXML
    private Button btnAgregarHijo;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnEstado;
    @FXML
    private Label lblCantidad;
    @FXML
    private Label lblEstado;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        configurarTreeView();
        cargarTreeView();
        btnAgregar.setOnAction(e -> agregarPadre());
        btnAgregarHijo.setOnAction(e -> agregarHijo());
        btnEliminar.setOnAction(e -> eliminarClasificacion());
        btnEstado.setOnAction(e -> cambiarEstado());
    }

    /** Configura TreeView: editable, cell factory y manejo de commits */
    private void configurarTreeView() {
        treeview.setEditable(true);

        // Converter que solo maneja el nombre (lo que se edita)
        StringConverter<Clasificacion> converter = new StringConverter<>() {
            @Override
            public String toString(Clasificacion c) {
                return (c == null || c.getNombre() == null) ? "" : c.getNombre();
            }

            @Override
            public Clasificacion fromString(String string) {
                Clasificacion temp = new Clasificacion();
                temp.setNombre(string);
                return temp;
            }
        };

        // Creamos TextFieldTreeCell pero sobreescribimos updateItem para mostrar sufijo
        // visual
        treeview.setCellFactory(tv -> new TextFieldTreeCell<Clasificacion>(converter) {
            @Override
            public void updateItem(Clasificacion item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                    setStyle("");
                    return;
                }

                // Si la celda está en edición, dejamos que el TextField muestre solo el nombre
                if (isEditing()) {
                    // super.updateItem ya dejó el editor con el texto del converter (solo nombre)
                    // Mantener graphic del TreeItem si existe
                    if (getTreeItem() != null && getTreeItem().getGraphic() != null) {
                        setGraphic(getTreeItem().getGraphic());
                    }
                    return;
                }

                // Cuando NO está en edición, mostramos nombre + sufijo de estado (solo visual)
                String nombre = item.getNombre() == null ? "" : item.getNombre();
                String sufijo = item.isActivo() ? " (Activo)" : " (Inactivo)";
                setText(nombre + sufijo);

                // Color según estado (opcional)
                if (item.isActivo()) {
                    setStyle("-fx-text-fill: -fx-text-base-color;");
                } else {
                    setStyle("-fx-text-fill: derive(-fx-text-base-color, -40%); -fx-opacity: 0.8;");
                }

                // Mantener graphic del TreeItem si existe (no sobrescribir)
                if (getTreeItem() != null && getTreeItem().getGraphic() != null) {
                    setGraphic(getTreeItem().getGraphic());
                } else {
                    setGraphic(null);
                }
            }
        });

        // Manejo centralizado del commit de edición en el TreeView (insert / update)
        treeview.setOnEditCommit(event -> {
            TreeItem<Clasificacion> item = event.getTreeItem();
            Clasificacion newValue = event.getNewValue();
            if (item == null || newValue == null)
                return;

            // Validación básica
            if (newValue.getNombre() == null || newValue.getNombre().isBlank()) {
                Constants.generarNotificacion("Error", "El nombre no puede estar vacío", 3).showError();
                treeview.refresh();
                return;
            }

            Clasificacion current = item.getValue();

            // Si es nuevo (id = 0) -> insert y asignar id generado al objeto del TreeItem
            if (current.getIdClasificacion() == 0) {
                Clasificacion toInsert = new Clasificacion();
                toInsert.setNombre(newValue.getNombre());
                toInsert.setActivo(current.isActivo());
                toInsert.setIdTabla(current.getIdTabla());
                toInsert.setIdPadre(current.getIdPadre());

                boolean ok = ClasificacionDAO.getInstance().insert(toInsert);
                if (ok) {
                    current.setIdClasificacion(toInsert.getIdClasificacion());
                    current.setNombre(toInsert.getNombre());
                    treeview.refresh();
                    Constants.generarNotificacion("Éxito", "Clasificación insertada correctamente", 2)
                            .showInformation();
                } else {
                    Constants.generarNotificacion("Error", "No se pudo insertar la clasificación", 3).showError();
                    cargarTreeView();
                }
                return;
            }

            // Si ya existe -> update
            current.setNombre(newValue.getNombre());
            boolean ok = ClasificacionDAO.getInstance().update(current);
            if (ok) {
                treeview.refresh();
                Constants.generarNotificacion("Éxito", "Clasificación actualizada correctamente", 2).showInformation();
            } else {
                Constants.generarNotificacion("Error", "No se pudo actualizar la clasificación", 3).showError();
                cargarTreeView();
            }
        });

        // Listener para actualizar lblEstado cuando cambia la selección
        treeview.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (lblEstado == null)
                return;
            if (newSel == null || newSel.getValue() == null) {
                lblEstado.setText("");
                lblEstado.setStyle("");
                return;
            }
            Clasificacion sel = newSel.getValue();
            if (sel.isActivo()) {
                lblEstado.setText("Estado: Activo");
                lblEstado.setStyle("-fx-text-fill: #0f9d58; -fx-font-weight: bold;");
            } else {
                lblEstado.setText("Estado: Inactivo");
                lblEstado.setStyle("-fx-text-fill: #d32f2f; -fx-font-weight: bold;");
            }
        });
    }

    /** Carga el árbol recursivamente desde la BD (nivel 1..5) */
    private void cargarTreeView() {
        treeview.setRoot(null);
        TreeItem<Clasificacion> rootItem = new TreeItem<>();
        treeview.setRoot(rootItem);
        treeview.setShowRoot(false);

        int total = 0;
        ArrayList<Clasificacion> nivel1 = ClasificacionDAO.getInstance().getClasificacion(1);
        for (Clasificacion c : nivel1) {
            TreeItem<Clasificacion> parentItem = new TreeItem<>(c);
            rootItem.getChildren().add(parentItem);
            total++;
            total += cargarHijosRecursivo(parentItem, c, 2); // cargar hijos desde nivel 2
        }

        if (lblCantidad != null)
            lblCantidad.setText(total + " clasificaciones registradas");
        // seleccionar último por usabilidad
        if (!rootItem.getChildren().isEmpty())
            treeview.getSelectionModel().select(rootItem.getChildren().getLast());
        expandirTodo();
    }

    /** Carga hijos recursivamente; devuelve cantidad de nodos añadidos */
    private int cargarHijosRecursivo(TreeItem<Clasificacion> parentItem, Clasificacion padre, int nivel) {
        if (nivel > 5)
            return 0;
        int contador = 0;
        ArrayList<Clasificacion> lista = ClasificacionDAO.getInstance().getClasificacion(nivel);
        if (lista == null || lista.isEmpty())
            return 0;

        for (Clasificacion c : lista) {
            if (c.getIdPadre() == padre.getIdClasificacion()) {
                TreeItem<Clasificacion> child = new TreeItem<>(c);
                parentItem.getChildren().add(child);
                contador++;
                contador += cargarHijosRecursivo(child, c, nivel + 1);
            }
        }
        return contador;
    }

    private void agregarPadre() {
        Clasificacion c = new Clasificacion();
        c.setIdClasificacion(0);
        c.setNombre("");
        c.setActivo(true);
        c.setIdPadre(0);
        c.setIdTabla(1);

        TreeItem<Clasificacion> temp = new TreeItem<>(c);
        // elimina si no necesitas graphic; a veces complica el renderizado
        // temp.setGraphic(new javafx.scene.layout.Region());

        TreeItem<Clasificacion> root = treeview.getRoot();
        if (root == null) {
            root = new TreeItem<>();
            treeview.setRoot(root);
            treeview.setShowRoot(false);
        }
        root.getChildren().add(temp);

        // Primera pasada: asegurar selección, foco y scroll; posponer edición
        javafx.application.Platform.runLater(() -> {
            treeview.requestFocus();
            treeview.getSelectionModel().select(temp);
            int row = treeview.getRow(temp);
            if (row >= 0) {
                treeview.scrollTo(row);
                // enfocar la fila en el focusModel
                treeview.getFocusModel().focus(row);
            }
            // Segunda pasada: editar cuando la fila ya esté renderizada
            javafx.application.Platform.runLater(() -> {
                // debug opcional:
                // System.out.println("agregarPadre -> row=" + treeview.getRow(temp) + "
                // editable=" + treeview.isEditable());
                treeview.edit(temp);
            });
        });
    }

    private void agregarHijo() {
        TreeItem<Clasificacion> seleccionado = treeview.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Constants.generarNotificacion("Aviso", "Selecciona un nodo padre primero", 3).showWarning();
            return;
        }
        Clasificacion padre = seleccionado.getValue();
        if (padre.getIdTabla() >= 5) {
            Constants.generarNotificacion("Aviso", "No se pueden agregar más niveles (máximo 5)", 3).showWarning();
            return;
        }

        Clasificacion hijo = new Clasificacion();
        hijo.setIdClasificacion(0);
        hijo.setNombre("");
        hijo.setActivo(true);
        hijo.setIdPadre(padre.getIdClasificacion());
        hijo.setIdTabla(padre.getIdTabla() + 1);

        TreeItem<Clasificacion> temp = new TreeItem<>(hijo);
        // temp.setGraphic(new javafx.scene.layout.Region());

        seleccionado.getChildren().add(temp);
        seleccionado.setExpanded(true);

        javafx.application.Platform.runLater(() -> {
            treeview.requestFocus();
            treeview.getSelectionModel().select(temp);
            int row = treeview.getRow(temp);
            if (row >= 0) {
                treeview.scrollTo(row);
                treeview.getFocusModel().focus(row);
            }
            javafx.application.Platform.runLater(() -> {
                // System.out.println("agregarHijo -> row=" + treeview.getRow(temp) + "
                // editable=" + treeview.isEditable());
                treeview.edit(temp);
            });
        });
    }

    private void eliminarClasificacion() {
        TreeItem<Clasificacion> seleccionado = treeview.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Constants.generarNotificacion("Aviso", "Selecciona una clasificación para eliminar", 3)
                    .showWarning();
            // mostrarMensaje("Aviso", "Selecciona una clasificación para eliminar",
            // Alert.AlertType.WARNING);
            return;
        }
        Clasificacion c = seleccionado.getValue();

        String texto = "¿Estás seguro que deseas eliminar la clasificación?\n\n" +
                "Nombre: " + c.getNombre() + "\n\n" +
                "Se eliminarán también sus ramificaciones.";

        Dialog.generateDialog(MainApplication.stage, parentClasificacion,
                Dialog.TypeDialog.WARNING, texto, "Confirmar eliminación",
                () -> {
                    Boolean isOk = ClasificacionDAO.getInstance().delete(c);
                    if (!isOk) {
                        // new Alert(Alert.AlertType.ERROR, "Error al eliminar!").showAndWait();
                        Constants.generarNotificacion("Error", "No se pudo eliminar la clasificación", 3)
                                .showError();
                        ;

                    } else {
                        cargarTreeView();
                        Constants.generarNotificacion("Éxito", "Clasificación eliminada correctamente", 3)
                                .showInformation();
                    }
                });
    }

    private void cambiarEstado() {
        TreeItem<Clasificacion> seleccionado = treeview.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Constants.generarNotificacion("Aviso", "Selecciona una clasificación", 3).showWarning();

            // mostrarMensaje("Aviso", "Selecciona una clasificación",
            // Alert.AlertType.WARNING);
            return;
        }
        Clasificacion c = seleccionado.getValue();
        c.setActivo(!c.isActivo());
        boolean ok = ClasificacionDAO.getInstance().update(c);
        if (ok) {
            cargarTreeView();
            Constants.generarNotificacion("Éxito", "Clasificación actualizada correctamente", 3)
                    .showInformation();

        } else {
            Constants.generarNotificacion("Error", "No se pudo actualizar la clasificación", 3)
                    .showError();
        }
        expandirTodo();
    }

    private void expandirTodo() {
        TreeItem<Clasificacion> root = treeview.getRoot();
        if (root == null)
            return;

        // Si existe al menos un nodo cerrado, expandimos todo; si todo está abierto,
        // contraemos todo.
        expandAll(root);

    }

    private void expandAll(TreeItem<?> node) {
        node.setExpanded(true);
        for (TreeItem<?> child : node.getChildren()) {
            expandAll(child);
        }
    }

    /*
     * private void mostrarMensaje(String titulo, String texto, Alert.AlertType
     * tipo) {
     * Alert alert = new Alert(tipo);
     * alert.setTitle(titulo);
     * alert.setHeaderText(null);
     * alert.setContentText(texto);
     * alert.showAndWait();
     * }
     */
}
