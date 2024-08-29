package com.acuicultec.acuicultec.Controllers;

import com.acuicultec.acuicultec.Classes.ConnectionBD;
import com.acuicultec.acuicultec.Classes.Constants;
import io.github.palexdev.materialfx.controls.MFXTextField;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class ConfigurationController implements Initializable {

    @FXML private MFXTextField txtDatabase;

    private int idRegistro = 0;

    @FXML
    private void onHandleClose(){
        try{
            String sql = idRegistro != 0 ? "UPDATE acceso SET codigobd = ? WHERE idacceso = " + idRegistro : "INSERT INTO acceso(codigobd) values(?)";
            PreparedStatement ps = ConnectionBD.getConexion().prepareStatement(sql);
            ps.setString(1, txtDatabase.getText());
            ps.executeUpdate();
            ConnectionBD.getConexion().commit();
            Constants.generarNotificacion("", "Base de datos registrada correctamente.", 3).show();
            ((Stage) txtDatabase.getScene().getWindow()).close();
        }catch(SQLException e){
            Constants.generarNotificacion("Error", "Error al registrar la base de datos web", 4).showError();
            System.out.println(e.getMessage());
        }

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try(ResultSet rs = ConnectionBD.Consulta("SELECT * from acceso limit 1")) {
           if (!rs.next()) return;
            idRegistro = rs.getInt("idacceso");
            txtDatabase.setText(rs.getString("codigobd"));
        }catch (SQLException e) {
            System.out.println("Error alla base de datos, " + e.getMessage());
        }
    }
}
