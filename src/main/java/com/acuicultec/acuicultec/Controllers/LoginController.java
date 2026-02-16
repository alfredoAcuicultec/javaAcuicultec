package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import com.acuicultec.acuicultec.Classes.Constants;
import com.acuicultec.acuicultec.MainApplication;
import io.github.palexdev.materialfx.controls.MFXButton;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.util.Duration;

//import java.awt.*;
import java.net.URL;
//import java.sql.ResultSet;
import java.util.Properties;
import java.util.ResourceBundle;
import javafx.scene.control.Label;


/**
 * Controlador para la pantalla de inicio de sesión.
 * Implementa la interfaz Initializable para inicializar los componentes de la
 * interfaz gráfica.
 */
public class LoginController implements Initializable {

    @FXML
    private TextField username;

    @FXML
    private PasswordField passwd;

    @FXML
    private MFXButton button;

    @FXML
    private CheckBox cmbRemember;

    @FXML
    private Text lblIncorrect;
    @FXML
    private StackPane rootStack; // opcional, si lo declaraste en FXML
    @FXML
    private AnchorPane loadingOverlay;
    @FXML
    private ProgressIndicator progressIndicator;
    @FXML
    private Label lblLoading;

    /**
     * Método para realizar el inicio de sesión.
     * Verifica las credenciales ingresadas y establece la conexión con la base de
     * datos.
     *
     * @return true si las credenciales son correctas, false en caso contrario.
     */
    private boolean login() {
        if (ConnectionBD.getConexion(username.getText(), passwd.getText()) == null) {
            return false;
        }
        return true;
    }

    /**
     * Maneja el evento de clic en el botón de inicio de sesión.
     * Si las credenciales son correctas y la opción "Recordar" está seleccionada,
     * guarda las credenciales.
     * Si las credenciales son incorrectas, muestra un mensaje de error
     * temporalmente.
     */
    @FXML
    private void handleButtonClick() {
        if (login()) {
            if (cmbRemember.isSelected())
                Constants.updateCredentials(username.getText(), passwd.getText());
            else
                Constants.deleteCredentials();

            // Mostrar overlay en la misma escena
            if (loadingOverlay != null) {
                lblLoading.setText("Cargando dashboard...");
                loadingOverlay.setVisible(true);
                loadingOverlay.toFront();
            }

            // Ejecutar el cambio de escena en el hilo de la UI, pero dejando que el overlay
            // se renderice primero
            new Thread(() -> {
                try {
                    // breve pausa para asegurar renderizado del overlay (opcional)
                    Thread.sleep(50);
                } catch (InterruptedException ignored) {
                }

                javafx.application.Platform.runLater(() -> {
                    try {
                        MainApplication.changeScene("dashboard.fxml");
                    } catch (Exception ex) {
                        // Si ocurre error al cambiar escena, ocultar overlay y notificar
                        if (loadingOverlay != null)
                            loadingOverlay.setVisible(false);
                        Constants.generarNotificacion("Error", "No se pudo cargar el dashboard: " + ex.getMessage(), 3)
                                .showError();
                    }
                });
            }).start();

        } else {
            Timeline timeline = new Timeline(
                    new KeyFrame(Duration.ZERO, e -> {
                        lblIncorrect.setVisible(true);
                    }),
                    new KeyFrame(Duration.seconds(2), e -> {
                        lblIncorrect.setVisible(false);
                    }));
            timeline.setCycleCount(1);
            timeline.play();
        }
    }

    /**
     * Inicializa los componentes de la interfaz gráfica.
     * Carga las credenciales almacenadas previamente, si existen, y las muestra en
     * los campos correspondientes.
     *
     * @param url            URL de la ubicación del archivo FXML.
     * @param resourceBundle Recursos internacionales para la localización.
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Properties props = Constants.getProperties();
        if (props.getProperty("database.username") != null) {
            username.setText(props.getProperty("database.username"));
            passwd.setText(props.getProperty("database.password", ""));
            cmbRemember.setSelected(true);
        }

    }
}