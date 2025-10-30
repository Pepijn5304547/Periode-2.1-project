module org.example.project21 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires com.almasb.fxgl.all;
    requires java.desktop;

    opens org.example.project21 to javafx.fxml;
    exports org.example.project21;
}