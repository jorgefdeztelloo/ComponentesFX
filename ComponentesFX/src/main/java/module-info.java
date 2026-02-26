module com.mycompany.componentesfx {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.componentesfx to javafx.fxml;
    exports com.mycompany.componentesfx;
}
