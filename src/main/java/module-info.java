module com.jeremy {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.jeremy to javafx.fxml;
    exports com.jeremy;
}
