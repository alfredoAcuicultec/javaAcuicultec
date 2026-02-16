package com.acuicultec.acuicultec.Classes;

import com.acuicultec.acuicultec.Controllers.DashboardController;
import com.acuicultec.acuicultec.MainApplication;
import io.github.palexdev.materialfx.controls.MFXTableView;
import io.github.palexdev.materialfx.controls.MFXTextField;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.TextFormatter;
import javafx.util.Duration;
import javafx.util.converter.DefaultStringConverter;
//import lombok.Getter;
//import lombok.Setter;
import org.controlsfx.control.Notifications;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;

/**
 * Esta clase proporciona métodos para gestionar las propiedades relacionadas
 * con las credenciales de la base de datos y el formato de los campos de texto.
 * Incluye métodos para recuperar, actualizar y borrar credenciales de base de
 * datos almacenadas en un archivo de propiedades.
 * También contiene métodos para convertir valores enum de cadenas, formatear
 * direcciones MAC y restringir campos de texto para que sólo acepten números.
 */
public class Constants {
    public static boolean debug = true;

    private static boolean onlyLocal = false;

    public static boolean isOnlyLocal() {
        return onlyLocal;
    }

    public static void setOnlyLocal(boolean data) {
        onlyLocal = data;
        DashboardController.cbOnlyLocalStatic.setSelected(data);
        generarNotificacion("Cambios en WEB",
                !data ? "Los cambios se realizarán tambien en la nube"
                        : "Los cambios solo se haran en local\nSe generará un log de las transacciones",
                5).showInformation();
    }

    /**
     * Obtiene la informacion del archivo <code>config.properties</code> que está
     * relacionado a la conexion de la BD
     * 
     * @return retorna la clase Properties con los valores almacenados
     */
    public static Properties getProperties() {
        Properties properties = new Properties();
        var path = Paths.get("config.properties");
        try {
            var in = Files.newInputStream(path);
            properties.load(in);
        } catch (IOException e) {
            properties.setProperty("database.username", "root");
            properties.setProperty("database.password", "1234");
            properties.setProperty("database.port", "3306");
            properties.setProperty("database.host", "localhost");
            OutputStream in = null;
            try {
                in = Files.newOutputStream(path);
                properties.store(in, null);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }

        }
        return properties;
    }

    /**
     * actualiza las crendenciales almacenadas en el archivo
     * <code>config.properties</code>
     * 
     * @param username usuario de inicio de sesion
     * @param password contraseña para el inicio de sesion
     */
    public static void updateCredentials(String username, String password) {
        Properties props = getProperties();
        props.setProperty("database.username", username);
        props.setProperty("database.password", password);
        try {
            var path = Paths.get("config.properties");
            var in = Files.newOutputStream(path);
            props.store(in, null);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Elimina las credenciales almacenadas (al estar destildado la opcion
     * <code>Recuerdame</code>)
     */
    public static void deleteCredentials() {
        Properties props = getProperties();
        props.remove("database.username");
        props.remove("database.password");
        try {
            var path = Paths.get("config.properties");
            var in = Files.newOutputStream(path);
            props.store(in, null);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Busca la clase enum dependiendo del texto proporcionado
     * 
     * @param enumClass Clase super del enum
     * @param name      texto a buscar en la clase enum
     * @param <T>       cualquier clase de tipo Enum
     * @return retona si se encuentra o nó
     */
    public static <T extends Enum<T>> T fromString(Class<T> enumClass, String name) {
        try {
            return Enum.valueOf(enumClass, name);
        } catch (IllegalArgumentException | NullPointerException e) {
            return null;
        }
    }

    /**
     * Mascara para solo permitir desde <code>[a-fA-F0-9]* </code>, util para MAC
     * 
     * @param control
     */
    public static void formatMAC(MFXTextField control) {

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

    /**
     * Solo permitir introducir números en <code>MFXTextField</code>
     * 
     * @param texfield campo que quieres aplicar la mascara
     */
    public static void formatOnlyNumber(MFXTextField texfield) {
        TextFormatter<String> formatter = new TextFormatter<>(change -> {
            String newText = change.getControlNewText();
            if (newText.matches("\\d*")) {
                return change;
            }
            return null;
        });
        texfield.delegateSetTextFormatter(formatter);
    }

    public static void moveSelectecion(MFXTableView<?> tabla, boolean next) {
        var selection = tabla.getSelectionModel().getSelection();
        if (selection == null)
            return;

        try {
            int actualIndex = selection.keySet().iterator().next();
            if (next)
                actualIndex += 1;
            else
                actualIndex -= 1;
            if (actualIndex < 0 || actualIndex >= tabla.getItems().size())
                return;
            tabla.getSelectionModel().selectIndex(actualIndex);
            tabla.scrollTo(actualIndex);
            tabla.requestFocus();
        } catch (NoSuchElementException e) {
            System.err.println(e.getMessage());
        }
    }

    public static Notifications generarNotificacion(String title, String text, Node graphic, int duration, Pos position,
            Consumer<String> onAction) {
        return Notifications.create()
                .title(title)
                .text(text)
                .graphic(graphic)
                .hideAfter(Duration.seconds(duration))
                .owner(MainApplication.stage)
                .position(position)
                .onAction(e -> onAction.accept("hola"))
                .threshold(5,
                        Notifications.create().title("Threshold Notification"));
    }

    public static Notifications generarNotificacion(String title, String text, int duration) {
        return Notifications.create()
                .title(title)
                .text(text)
                .graphic(null)
                .hideAfter(Duration.seconds(duration))
                .owner(MainApplication.stage)
                .position(Pos.BOTTOM_RIGHT)
                .threshold(5,
                        Notifications.create().title("Threshold Notification"));
    }

    public static Notifications generarNotificacion(String title, String text, int duration,
            Consumer<String> onAction) {
        return Notifications.create()
                .title(title)
                .text(text)
                .graphic(null)
                .hideAfter(Duration.seconds(duration))
                .owner(MainApplication.stage)
                .position(Pos.BOTTOM_RIGHT)
                .onAction(e -> onAction.accept("OK"))
                .threshold(5,
                        Notifications.create().title("Threshold Notification"));
    }

}
