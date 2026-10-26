module com.example.calculatorjfxapi {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.calculatorjfxapi to javafx.fxml;
    exports com.example.calculatorjfxapi;
}