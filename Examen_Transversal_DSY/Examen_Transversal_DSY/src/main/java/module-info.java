module com.example.examen_transversal_dsy {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens com.example.examen_transversal_dsy to javafx.fxml;
    opens com.example.examen_transversal_dsy.Controller to javafx.fxml;
    exports com.example.examen_transversal_dsy;
}