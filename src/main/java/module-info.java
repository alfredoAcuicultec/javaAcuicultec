module com.acuicultec.acuicultec {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.acuicultec.acuicultec to javafx.fxml;
    exports com.acuicultec.acuicultec;
}