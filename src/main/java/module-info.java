module com.acuicultec.acuicultec {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.ikonli.core;
    requires org.kordamp.ikonli.javafx;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires MaterialFX;
    requires jdk.compiler;

    opens com.acuicultec.acuicultec to javafx.fxml;
    exports com.acuicultec.acuicultec;
    exports com.acuicultec.acuicultec.Controllers;
    opens com.acuicultec.acuicultec.Controllers to javafx.fxml;
}