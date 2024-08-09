package com.acuicultec.acuicultec.Classes;

import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialog;
import io.github.palexdev.materialfx.dialogs.MFXGenericDialogBuilder;
import io.github.palexdev.materialfx.dialogs.MFXStageDialog;
import io.github.palexdev.materialfx.enums.ScrimPriority;
import io.github.palexdev.mfxresources.fonts.MFXFontIcon;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.web.WebView;
import java.util.Map;

public class Dialog {
    public static  enum TypeDialog {
        WARNING, GENERIC, ERROR, INFORMATION
    }


    private static void openInfo(MFXGenericDialog dialogContent, String title) {
        MFXFontIcon infoIcon = new MFXFontIcon("fas-circle-info", 18);
        dialogContent.setHeaderIcon(infoIcon);
        dialogContent.setHeaderText(title.isEmpty() ? "Informacion" : title);
        convertDialogTo("mfx-info-dialog", dialogContent );

    }


    private static void openWarning(MFXGenericDialog dialogContent, String title) {
        MFXFontIcon warnIcon = new MFXFontIcon("fas-circle-exclamation", 18);
        dialogContent.setHeaderIcon(warnIcon);
        dialogContent.setHeaderText(title.isEmpty() ? "ADVERTENCIA" : title);
        convertDialogTo("mfx-warn-dialog", dialogContent);

    }


    private static void openError( MFXGenericDialog dialogContent, String title) {
        MFXFontIcon errorIcon = new MFXFontIcon("fas-circle-xmark", 18);
        dialogContent.setHeaderIcon(errorIcon);
        dialogContent.setHeaderText(title.isEmpty() ? "¡ERROR!" : title);
        convertDialogTo("mfx-error-dialog", dialogContent);

    }

    private static void convertDialogTo(String styleClass, MFXGenericDialog dialogContent) {
        dialogContent.getStyleClass().removeIf(
                s -> s.equals("mfx-info-dialog") || s.equals("mfx-warn-dialog") || s.equals("mfx-error-dialog")
        );

        if (styleClass != null)
            dialogContent.getStyleClass().add(styleClass);
    }

    private static void openGeneric(MFXGenericDialog dialogContent, String title) {
        dialogContent.setHeaderIcon(null);
        dialogContent.setHeaderText(title.isEmpty() ? "" : title);
        convertDialogTo(null, dialogContent);


    }

    public static void generateDialog(Stage stage, Pane owner, TypeDialog tipo, String text, String title, Runnable callback){

        WebView webView = new WebView();
//        String htmlContent = """
//            Texto <b>en negritas</b>, <i>en cursiva</i>, <u>subrayado</u>,
//            y en <span style="color: red;">rojo</span>.
//            """;

        // Cargar el contenido HTML en el WebView
        webView.getEngine().loadContent(text);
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
                Map.entry(new MFXButton("Cancelar"), event -> dialog.close())
        );

        dialogContent.setHeaderText(title);
        dialogContent.getContent().setStyle("-fx-font-size: 14");
        switch (tipo){
            case TypeDialog.WARNING -> openWarning(dialogContent, title);
            case TypeDialog.GENERIC -> openGeneric(dialogContent, title);
            case TypeDialog.ERROR -> openError(dialogContent, title);
            case TypeDialog.INFORMATION -> openInfo(dialogContent, title);
        }

        dialogContent.setMaxSize(300, 200);
        dialog.showDialog();
    }

    public static void generateDialogDelete(Stage stage, Pane owner, TypeDialog tipo, String text, String title, boolean forzado, Runnable callback){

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
                })
        );

        dialogContent.setHeaderText(title);
        dialogContent.getContent().setStyle("-fx-font-size: 14");
        switch (tipo){
            case TypeDialog.WARNING -> openWarning(dialogContent, title);
            case TypeDialog.GENERIC -> openGeneric(dialogContent, title);
            case TypeDialog.ERROR -> openError(dialogContent, title);
            case TypeDialog.INFORMATION -> openInfo(dialogContent, title);
        }

        dialogContent.setMaxSize(300, 200);
        dialog.showDialog();
    }

}
