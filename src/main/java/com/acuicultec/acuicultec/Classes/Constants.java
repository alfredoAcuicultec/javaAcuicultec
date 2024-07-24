package com.acuicultec.acuicultec.Classes;

import com.acuicultec.acuicultec.Models.Alimentadores;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

public class Constants {
    public static boolean debug = true;

    public static Properties getProperties(){
        Properties properties = new Properties();
        var path = Paths.get("config.properties");
        try {
            var in = Files.newInputStream(path);
            properties.load(in);
        } catch (IOException e) {
            throw new RuntimeException(e);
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
}


