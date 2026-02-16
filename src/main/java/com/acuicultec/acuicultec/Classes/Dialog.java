package com.acuicultec.acuicultec.Classes;

import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialog;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialogBuilder;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
import io.github.palexdev.materialfx.enums.ScrimPriority;
import io.github.palexdev.mfxresources.fonts.MFXFontIcon;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
//import javafx.scene.input.KeyCombination;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.web.WebView;
import java.util.Map;

/**
 * Define una clase de utilidad para crear diferentes tipos de diálogos con
 * iconos y estilos específicos.
 * Incluye métodos para abrir diálogos de información, advertencia, error y
 * genéricos, así como para convertir estilos de diálogo.
 * Proporciona funcionalidad para generar diálogos con contenido, título,
 * acciones y apariencia personalizables basados en el tipo de diálogo.
 */
public class Dialog {

    public static enum TypeDialog {
        WARNING, GENERIC, ERROR, INFORMATION, SUCCESS
    }

    /**
     * Ventana de dialogo con icologia de informacion
     * 
     * @param dialogContent Ventana a la que se le aplicará el estilo
     * @param title         titulo de la ventana
     */
    private static void openInfo(MFXGenericDialog dialogContent, String title) {
        MFXFontIcon infoIcon = new MFXFontIcon("fas-circle-info", 18);
        dialogContent.setHeaderIcon(infoIcon);
        dialogContent.setHeaderText(title.isEmpty() ? "Informacion" : title);
        convertDialogTo("mfx-info-dialog", dialogContent);

    }

    /**
     * Ventana de dialogo con icologia de warning
     * 
     * @param dialogContent Ventana a la que se le aplicará el estilo
     * @param title         Titulo de la ventana
     */
    private static void openWarning(MFXGenericDialog dialogContent, String title) {
        MFXFontIcon warnIcon = new MFXFontIcon("fas-circle-exclamation", 18);
        dialogContent.setHeaderIcon(warnIcon);
        dialogContent.setHeaderText(title.isEmpty() ? "ADVERTENCIA" : title);
        convertDialogTo("mfx-warn-dialog", dialogContent);

    }

    /**
     * Ventana de dialogo con iconologia de error
     * 
     * @param dialogContent Ventana a la que se le aplicará el estilo
     * @param title         Titulo de la ventana
     */
    private static void openError(MFXGenericDialog dialogContent, String title) {
        MFXFontIcon errorIcon = new MFXFontIcon("fas-circle-xmark", 18);
        dialogContent.setHeaderIcon(errorIcon);
        dialogContent.setHeaderText(title.isEmpty() ? "¡ERROR!" : title);
        convertDialogTo("mfx-error-dialog", dialogContent);

    }

    /**
     * Clase que convierte una clase de estilo a otra
     * 
     * @param styleClass
     * @param dialogContent
     */
    private static void convertDialogTo(String styleClass, MFXGenericDialog dialogContent) {
        dialogContent.getStyleClass().removeIf(
                s -> s.equals("mfx-info-dialog") || s.equals("mfx-warn-dialog") || s.equals("mfx-error-dialog"));

        if (styleClass != null)
            dialogContent.getStyleClass().add(styleClass);
    }
    /**
     * Ventana de dialogo con icologia de exito
     * 
     * @param dialogContent Ventana a la que se le aplicará el estilo
     * @param title         titulo de la ventana
     */
    private static void openSuccess(MFXGenericDialog dialogContent, String title) {
        MFXFontIcon infoIcon = new MFXFontIcon("fas-circle-check", 18);
        dialogContent.setHeaderIcon(infoIcon);
        dialogContent.setHeaderText(title.isEmpty() ? "Exito" : title);
        convertDialogTo("mfx-success-dialog", dialogContent);

    }
    /**
     * Ventana de dialogo genérica
     * 
     * @param dialogContent Ventana a la que se le aplicará el estilo
     * @param title         Titulo de la ventana
     */
    private static void openGeneric(MFXGenericDialog dialogContent, String title) {
        dialogContent.setHeaderIcon(null);
        dialogContent.setHeaderText(title.isEmpty() ? "" : title);
        convertDialogTo(null, dialogContent);
    }

    /**
     * Genera una ventana de diálogo con contenido, título, acciones y apariencia
     * personalizables según el tipo de diálogo especificado.
     * El diálogo puede mostrar información, advertencias, errores o mensajes
     * genéricos.
     * Soporta el uso de WebView para cargar y mostrar contenido HTML dentro del
     * diálogo.
     *
     * @param stage    El stage al que se adjuntará el diálogo
     * @param owner    El panel owner del diálogo
     * @param tipo     El tipo de diálogo que se mostrará (WARNING, GENERIC, ERROR,
     *                 INFORMATION)
     * @param text     El texto o contenido HTML que se mostrará en el diálogo
     * @param title    El título de la ventana de diálogo
     * @param callback La función callback que se ejecutará cuando el usuario
     *                 interactúe con el diálogo
     */
    public static void generateDialog(Stage stage, Pane owner, TypeDialog tipo, String text, String title,
            Runnable callback) {

        WebView webView = new WebView();
        String contenidoTexto = """
                  <style>
                    body {
                        font-family: 'Segoe UI', sans-serif;
                                    font-size: 15px;
                                }
                            </style>
                """ + text;
        webView.getEngine().loadContent(contenidoTexto);
        // Cargar el contenido HTML en el WebView
        webView.getEngine().loadContent(contenidoTexto);
        StackPane root = new StackPane();
        root.getChildren().add(webView);

        MFXGenericDialog dialogContent;
        MFXStageDialog dialog;
        dialogContent = MFXGenericDialogBuilder.build()
                .setContent(root)
                .get();
        dialog = MFXGenericDialogBuilder.build(dialogContent)
                .toStageDialogBuilder()
                .initOwner(stage)
                .initModality(Modality.APPLICATION_MODAL)
                .setDraggable(true)
                .setTitle("Dialogo")
                .setOwnerNode(owner)
                .setScrimPriority(ScrimPriority.WINDOW)
                .setScrimOwner(true)
                .get();

        dialogContent.addActions(
                Map.entry(new MFXButton("Confirmar"), event -> {
                    callback.run();
                    dialog.close();
                }),
                Map.entry(new MFXButton("Cancelar"), event -> dialog.close()));

        dialog.getScene().getAccelerators().put(new KeyCodeCombination(KeyCode.ENTER), () -> {
            callback.run();
            dialog.close();
        });
        dialog.getScene().getAccelerators().put(new KeyCodeCombination(KeyCode.ESCAPE), dialog::close);
        dialogContent.setHeaderText(title);
        dialogContent.getContent().setStyle("-fx-font-size: 14");
        checkType(tipo, title, dialogContent, dialog);
    }

    /**
     * Genera una ventana de diálogo para borrar con contenido, título, acciones y
     * apariencia personalizables en función del tipo de diálogo especificado.
     * Soporta la visualización de diálogos de advertencia, genéricos, de error o de
     * información.
     * Utiliza un WebView para cargar y mostrar contenido HTML dentro del diálogo.
     *
     * @param stage    El escenario al que adjuntar el diálogo
     * @param owner    El panel propietario del diálogo
     * @param tipo     El tipo de diálogo a mostrar (WARNING, GENERIC, ERROR,
     *                 INFORMATION)
     * @param text     El texto o contenido HTML a mostrar en el diálogo
     * @param title    Título de la ventana de diálogo
     * @param forzado  Indica si el borrado es forzado
     * @param callback La función callback a ejecutar cuando el usuario interactúe
     *                 con el diálogo
     */
    public static void generateDialogDelete(Stage stage, Pane owner, TypeDialog tipo, String text, String title,
            boolean forzado, Runnable callback) {

        WebView webView = new WebView();
        String contenidoTexto = """
                  <style>
                    body {
                        font-family: 'Segoe UI', sans-serif;
                                    font-size: 15px;
                                }
                            </style>
                """ + text;
        webView.getEngine().loadContent(contenidoTexto);
        StackPane root = new StackPane();
        root.getChildren().add(webView);

        MFXGenericDialog dialogContent;
        MFXStageDialog dialog;
        dialogContent = MFXGenericDialogBuilder.build()
                .setContent(root)
                .get();
        dialog = MFXGenericDialogBuilder.build(dialogContent)
                .toStageDialogBuilder()
                .initOwner(stage)
                .initModality(Modality.APPLICATION_MODAL)
                .setDraggable(true)
                .setTitle("Dialogo")
                .setOwnerNode(owner)
                .setScrimPriority(ScrimPriority.WINDOW)
                .setScrimOwner(true)
                .get();

        MFXButton btnCancelar = new MFXButton("Cancelar");
        btnCancelar.setStyle("-fx-text-fill: #0a7ec9;");
        MFXButton btnEliminar = new MFXButton("Eliminar" + (forzado ? " Forzado" : ""));
        btnEliminar.setStyle("-fx-text-fill: #bb1414;");
        dialogContent.addActions(
                Map.entry(btnCancelar, event -> {
                    dialog.close();
                }),
                Map.entry(btnEliminar, event -> {
                    callback.run();
                    dialog.close();
                }));
        dialog.getScene().getAccelerators().put(new KeyCodeCombination(KeyCode.ENTER), () -> {
            callback.run();
            dialog.close();
        });
        dialog.getScene().getAccelerators().put(new KeyCodeCombination(KeyCode.ESCAPE), dialog::close);

        dialogContent.setHeaderText(title);
        checkType(tipo, title, dialogContent, dialog);
    }

    private static void checkType(TypeDialog tipo, String title, MFXGenericDialog dialogContent,
            MFXStageDialog dialog) {
        switch (tipo) {
            case TypeDialog.WARNING -> openWarning(dialogContent, title);
            case TypeDialog.GENERIC -> openGeneric(dialogContent, title);
            case TypeDialog.ERROR -> openError(dialogContent, title);
            case TypeDialog.INFORMATION -> openInfo(dialogContent, title);
            case TypeDialog.SUCCESS -> openSuccess(dialogContent, title);
        }

        dialogContent.setMaxSize(300, 200);

        dialog.showDialog();
        dialogContent.requestFocus();
    }

}
