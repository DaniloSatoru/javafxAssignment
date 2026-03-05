module org.example.homework {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens org.example.homework to javafx.fxml;
    exports org.example.homework;
}