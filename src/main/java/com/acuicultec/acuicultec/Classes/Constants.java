package com.acuicultec.acuicultec.Classes;


import io.github.palexdev.materialfx.controls.MFXTextField;
import javafx.scene.control.TextFormatter;
import javafx.util.converter.DefaultStringConverter;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;
import java.util.function.UnaryOperator;

public class Constants {
    public static boolean debug = true;

    public static Properties getProperties()  {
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

    public static void updateCredentials(String username, String password){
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

    public static void deleteCredentials(){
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

    public static <T extends Enum<T>> T fromString(Class<T> enumClass, String name) {
        try {
            return Enum.valueOf(enumClass, name);
        } catch (IllegalArgumentException | NullPointerException e) {
            return null;
        }
    }

    public static void formatMAC(MFXTextField control){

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

    public static void formatOnlyNumber(MFXTextField texfield){
        TextFormatter<String> formatter = new TextFormatter<>(change -> {
            String newText = change.getControlNewText();
            if (newText.matches("\\d*")) {
                return change;
            }
            return null;
        });
        texfield.delegateSetTextFormatter(formatter);
    }
}


