module com.acuicultec.acuicultec {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.ikonli.core;
    requires org.kordamp.ikonli.javafx;

    requires net.synedra.validatorfx;
    requires MaterialFX;
    requires jdk.compiler;
    requires java.sql;
    requires mysql.connector.j;
    requires static lombok;

    opens com.acuicultec.acuicultec to javafx.fxml;
    exports com.acuicultec.acuicultec;
    exports com.acuicultec.acuicultec.Controllers;
    opens com.acuicultec.acuicultec.Controllers to javafx.fxml;
    exports com.acuicultec.acuicultec.Classes;
    opens com.acuicultec.acuicultec.Classes to javafx.fxml;
}