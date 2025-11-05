module com.example.joshuapratique {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.joshuapratique to javafx.fxml;
    exports com.example.joshuapratique;
}