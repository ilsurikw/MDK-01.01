package ru.ibragimov.z2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML private TextField x1Field;
    @FXML private TextField y1Field;
    @FXML private TextField x2Field;
    @FXML private TextField y2Field;
    @FXML private Label areaLabel;
    @FXML private Label perimeterLabel;

    @FXML
    private void onCalculateAction() {
        double x1 = Double.parseDouble(x1Field.getText());
        double y1 = Double.parseDouble(y1Field.getText());
        double x2 = Double.parseDouble(x2Field.getText());
        double y2 = Double.parseDouble(y2Field.getText());

        double a = Math.abs(x2 - x1);
        double b = Math.abs(y2 - y1);

        areaLabel.setText("Площадь: " + a * b);
        perimeterLabel.setText("Периметр: " + 2 * (a + b));
    }
}