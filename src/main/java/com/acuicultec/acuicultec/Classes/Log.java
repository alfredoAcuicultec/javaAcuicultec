package com.acuicultec.acuicultec.Classes;

//import java.awt.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class Log {

    private Log(){
        String currentDir = System.getProperty("user.dir");
        File dir = new File(currentDir + "/logs");
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    private static Log instance;

    public static Log getInstance(){
        if (instance == null)
            instance = new Log();
        return instance;
    }

    public void write(String texto){
        String nombreArchivo = "script_" + LocalDate.now() + ".sql";
        try {
            File archivo = new File("logs/" + nombreArchivo);
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
            FileWriter fileWriter = new FileWriter(archivo, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.write(texto + ";\n");
            bufferedWriter.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
