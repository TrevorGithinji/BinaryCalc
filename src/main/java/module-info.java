module com.calculator.Calc {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.calculator.binarycalculator to javafx.fxml;
    exports com.calculator.binarycalculator;
}