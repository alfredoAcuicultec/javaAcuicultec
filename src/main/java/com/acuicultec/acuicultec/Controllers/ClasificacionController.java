package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Classes.ClasificacionTreeCell;
import com.acuicultec.acuicultec.Classes.Dialog;
import com.acuicultec.acuicultec.MainApplication;
import com.acuicultec.acuicultec.Models.Clasificacion;
import com.acuicultec.acuicultec.Models.ClasificacionDAO;
import com.acuicultec.acuicultec.Models.Estanques;
import com.acuicultec.acuicultec.Models.EstanquesDAO;
import io.github.palexdev.materialfx.controls.MFXButton;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import org.controlsfx.control.PopOver;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Clase controladora para manejar un TreeView de objetos Clasificacion con varias funcionalidades como agregar, borrar y actualizar items.
 * Soporta acciones de menú contextual como añadir un nuevo elemento, añadir un elemento hijo, eliminar un elemento y actualizar el estado del elemento.
 * Utiliza una implementación TreeCell personalizada para editar el nombre de los objetos de clasificación dentro del TreeView.
 */
public class ClasificacionController implements Initializable {

    @FXML private Label lblCantidad;
    @FXML private TreeView<Clasificacion> treeview;
    @FXML private BorderPane parentClasificacion;

    PopOver contextMenu = new PopOver();
    AtomicReference<Clasificacion> selected = new AtomicReference<>();
    AtomicReference<TreeItem<Clasificacion>> treeItemSelected = new AtomicReference<>();
    int totalRegistros = 0;


    private void hijo(Clasificacion root, TreeItem<Clasificacion> treeItem){
        for (Clasificacion c: root.getHijos()){
            treeItem.setExpanded(true);
            TreeItem<Clasificacion> tree = new TreeItem<>(c);
            treeItem.getChildren().add(tree);
            totalRegistros++;
            hijo(c, tree);
        }
        lblCantidad.setText(totalRegistros + " clasificaciones registradas");

    }

    private void loadTreeView(){
        treeview.setRoot(null);
        totalRegistros = 0;
        var cla = ClasificacionDAO.getInstance().getClasificacion(1);
        TreeItem<Clasificacion> rootItem = new TreeItem<>();
        treeview.setRoot(rootItem);
        treeview.setShowRoot(false);
        for (Clasificacion c : cla){
            TreeItem<Clasificacion> parentItem = new TreeItem<>(c);
            rootItem.getChildren().add(parentItem);
            totalRegistros++;
            hijo(c, parentItem);
        }
        treeview.requestFocus();
        treeview.getSelectionModel().select(rootItem.getChildren().get(0));
    }

    private void deleteClasificacion(){
        if (selected.get() != null){
            Clasificacion clasificacion = selected.get();
            if(ClasificacionDAO.getInstance().delete(clasificacion)){
                System.out.println("Eliminado correctamente");
                loadTreeView();

            }else{
                StringBuilder nombreEstanques = new StringBuilder();
                for(Estanques e : EstanquesDAO.getInstance().getEstanquesByClasficacion(clasificacion.getIdTabla(), clasificacion.getIdClasificacion())){
                    nombreEstanques.append(e.getNombre()).append(", ");
                }
                String texto = """
                        La clasificación <b>%s</b> no se puede eliminar debido a que está asignado
                        al estanque <span style="color: red;">%s</span>. 
                        Cambia los estanques de clasificación o eliminalos.
                        """.formatted(clasificacion.getNombre(), nombreEstanques);
                Dialog.generateDialogDelete(MainApplication.stage, parentClasificacion, Dialog.TypeDialog.WARNING
                        , texto, "Error al eliminar", false, () -> {
                            System.out.println("hola");
                        });
            };
            contextMenu.hide();
        }
    }
    private void insertClasificacion(boolean children){
        var treeItem = treeItemSelected.get();
        if (treeItem == null) return;
        var clasiTre = treeItem.getValue();
        if (!children){
            Clasificacion clasificacion = new Clasificacion();
            clasificacion.setNombre("");
            clasificacion.setPadre(clasiTre.getPadre());
            clasificacion.setHermanos(clasiTre.getHermanos());
            clasificacion.setIdTabla(clasiTre.getIdTabla());
            clasificacion.setIdPadre(clasiTre.getIdPadre());
            TreeItem<Clasificacion> temp = new TreeItem<>(clasificacion);
            treeItem.getParent().getChildren().add(temp);
            treeview.edit(temp);
        }else{
            Clasificacion clasificacion = new Clasificacion();
            clasificacion.setNombre("");
            clasificacion.setPadre(clasiTre);
            clasificacion.setIdTabla(clasiTre.getIdTabla() + 1);
            clasificacion.setHermanos(new ArrayList<>());
            clasificacion.setIdPadre(clasiTre.getIdClasificacion());
            TreeItem<Clasificacion> temp = new TreeItem<>(clasificacion);
            treeItem.getChildren().add(temp);
            treeItem.setExpanded(true);
            treeview.edit(temp);
        }
        contextMenu.hide();

    }

    private void updateEstado(){
        if (selected.get() != null){
            Clasificacion clasificacion = selected.get();
            clasificacion.setActivo(!clasificacion.isActivo());
            if(ClasificacionDAO.getInstance().update(clasificacion)){
                System.out.println("Estado actualizado correctamente");
                loadTreeView();
            }
            contextMenu.hide();
        }
    }
    private void initTreeView(){
        treeview.setEditable(true);

        VBox box = new VBox();
        box.setSpacing(5d);
        box.setPadding(new Insets(5, 5, 5, 5));
        MFXButton itemAgregar = new MFXButton("Agregar");
        MFXButton itemAgregarHijo = new MFXButton("Agregar hijo");
        MFXButton itemEliminar = new MFXButton("Eliminar");
        MFXButton itemEstado = new MFXButton("");


        itemEliminar.setOnAction(event -> {
         deleteClasificacion();
        });

        itemEstado.setOnAction(event -> {
         updateEstado();
        });

        itemAgregar.setOnAction(event -> {
            insertClasificacion(false);
        });
        itemAgregarHijo.setOnAction(event -> {
            insertClasificacion(true);
        });
        box.getChildren().addAll(itemAgregar, itemEliminar, itemAgregarHijo, itemEstado);
        contextMenu.setContentNode(box);

        treeview.setCellFactory(tv -> new ClasificacionTreeCell(){
            @Override
            protected void updateBounds() {
                super.updateBounds();

                setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.SECONDARY && !isEmpty()) {
                        if (getItem().getIdTabla() == 5)
                            box.getChildren().remove(itemAgregarHijo);
                        else if(!box.getChildren().contains(itemAgregarHijo))
                            box.getChildren().add(itemAgregarHijo);
                        contextMenu.show(this, event.getScreenX(), event.getScreenY());
                        selected.set(getItem());
                        treeItemSelected.set(getTreeItem());
                        itemEstado.setText(getItem().isActivo() ? "Desactivar" : "Activar");
                    }
                });

            }

            @Override
            public void updateItem(Clasificacion clasificacion, boolean b) {
                super.updateItem(clasificacion, b);
                if (clasificacion != null){
                    setText(clasificacion.getNombre());
                    if (!clasificacion.isActivo()){
                        setStyle("-fx-text-fill: grey; -fx-font-style: italic;");
                    }else{
                        setStyle("");
                    }
                } else {
                    setText(null);
                }

            }

            @Override
            public void updateSelected(boolean b) {
                super.updateSelected(b);
                selected.set(getItem());
                treeItemSelected.set(getTreeItem());
            }
        });

        AtomicReference<String> cas = new AtomicReference<>("");
        treeview.setOnEditStart(event -> {
            cas.set(event.getOldValue().getNombre());
        });

        treeview.setOnEditCancel(event ->{
            if (event.getTreeItem().getValue().getIdClasificacion() == 0)
                event.getTreeItem().getParent().getChildren().remove(event.getTreeItem());
        });
        treeview.setOnEditCommit(event -> {
            Clasificacion temp = event.getNewValue();
            boolean isDuplicate = temp.getHermanos().stream().anyMatch(c -> c != temp && c.getNombre().equalsIgnoreCase(temp.getNombre()));
            if (temp.getIdClasificacion() == 0){
                if (isDuplicate || temp.getNombre().isBlank())
                    event.getTreeItem().getParent().getChildren().remove(event.getTreeItem());
                else { //insert
                    if(ClasificacionDAO.getInstance().insert(temp)){
                        System.out.println("INSERTADO");
                        loadTreeView();
                    }
                }
            }
            if (isDuplicate || temp.getNombre().isBlank()){
                event.getNewValue().setNombre(cas.get());
            }else{ //update
                if (ClasificacionDAO.getInstance().update(temp))
                    loadTreeView();
            }

        });
        loadTreeView();
        treeview.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            switch (event.getCode()){
                case KeyCode.DELETE -> deleteClasificacion();
                case KeyCode.INSERT -> insertClasificacion(false);
                case KeyCode.END -> {
                    event.consume();
                    insertClasificacion(true);
                }
            }
        });

    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
     initTreeView();



    }
}
