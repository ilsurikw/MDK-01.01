package ru.ibragimov.z4;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML private TextField xField;
    @FXML private TextField bField;
    @FXML private Label resultLabel;

    @FXML
    private void onCalculateAction() {
        double x = Double.parseDouble(xField.getText());
        double b = Double.parseDouble(bField.getText());

        double z = x * x + b * b;

        double numerator = Math.pow(x, 6)
                + Math.cbrt(z * Math.pow(x, 4))
                + Math.cos(x + z);
        double a = numerator / Math.log10(Math.abs(x + z));

        resultLabel.setText("a = " + a);
    }
}