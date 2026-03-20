module utez.edu.mx.examen {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens utez.edu.mx.examen to javafx.fxml;
    exports utez.edu.mx.examen;
}