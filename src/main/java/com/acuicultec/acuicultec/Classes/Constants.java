package com.acuicultec.acuicultec.Classes;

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
}
