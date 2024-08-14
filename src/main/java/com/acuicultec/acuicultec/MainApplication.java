package com.acuicultec.acuicultec;
import io.github.palexdev.materialfx.theming.JavaFXThemes;
import io.github.palexdev.materialfx.theming.MaterialFXStylesheets;
import io.github.palexdev.materialfx.theming.UserAgentBuilder;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.stage.StageStyle;
import javafx.stage.Window;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Clase principal que representa la aplicación de Acuicultec.
 * Esta clase maneja la inicialización de la aplicación, incluyendo la configuración de la escena raíz y el cambio de escenas.
 * También gestiona el arrastre de la ventana.
 */
public class MainApplication extends Application {

    public static Stage stage;
    public static Scene rootScene;

    @Override
    public void start(Stage stage) throws IOException, SQLException {
        MainApplication.stage = stage;
        stage.initStyle(StageStyle.UNDECORATED);
        changeScene("login.fxml");
    }
    
    public static void main(String[] args) {
        launch(args);
    }

    public static void changeScene(String fxml) {
        try {
            Parent root = FXMLLoader.load(MainApplication.class.getResource("fxml/" + fxml));
            rootScene = new Scene(root);
            rootScene.getStylesheets().add(MainApplication.class.getResource("css/stylesheet.css").toExternalForm());
            handleWindowDragging(rootScene);
            stage.setScene(rootScene);
            stage.centerOnScreen();
            stage.setTitle("Acuicultec App");
            stage.show();
            UserAgentBuilder.builder()
                    .themes(JavaFXThemes.MODENA) // Optional if you don't need JavaFX's default theme, still recommended though
                    .themes(MaterialFXStylesheets.forAssemble(true)) // Adds the MaterialFX's default theme. The boolean argument is to include legacy controls
                    .setDeploy(true) // Whether to deploy each theme's assets on a temporary dir on the disk
                    .setResolveAssets(true) // Whether to try resolving @import statements and resources urls
                    .build() // Assembles all the added themes into a single CSSFragment (very powerful class check its documentation)
                    .setGlobal(); // Finally, sets the produced stylesheet as the global User-Agent stylesheet
            if (!fxml.equals("login.fxml"))
                stage.setMaximized(true);
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("ERROR" + e.getMessage());
        }
    }


    private static double xOffset = 0;
    private static double yOffset = 0;
    
    private static void handleWindowDragging(Scene scene) {
        scene.setOnMousePressed(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                xOffset = stage.getX() - event.getScreenX();
                yOffset = stage.getY() - event.getScreenY();
            }
        });

        scene.setOnMouseDragged(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                stage.setX(event.getScreenX() + xOffset);
                stage.setY(event.getScreenY() + yOffset);
            }
        });
    }

}