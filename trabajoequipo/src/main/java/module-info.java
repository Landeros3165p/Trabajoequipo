module com.example.trabajoequipo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.trabajoequipo to javafx.fxml;
    exports com.example.trabajoequipo;
}