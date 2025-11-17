module com.desarrollodeinterfaces.libreria {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.desarrollodeinterfaces.libreria to javafx.fxml;
    exports com.desarrollodeinterfaces.libreria;
}
