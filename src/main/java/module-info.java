module com.example.evidenceknizek {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.evidenceknizek to javafx.fxml;
    exports com.example.evidenceknizek;
}