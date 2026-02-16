module com.acuicultec.acuicultec {
    requires javafx.controls;
    requires javafx.fxml;
    requires MaterialFX;
    requires jdk.compiler;
    requires java.sql;
    //requires mysql.connector.j;
    requires static lombok;
    requires org.controlsfx.controls;
    requires javafx.web;

    opens com.acuicultec.acuicultec to javafx.fxml;
    exports com.acuicultec.acuicultec;
    exports com.acuicultec.acuicultec.Controllers;
    opens com.acuicultec.acuicultec.Controllers to javafx.fxml;
    exports com.acuicultec.acuicultec.Classes;
    opens com.acuicultec.acuicultec.Classes to javafx.fxml;
}