package ru.ibragimov.ibragimov_z4;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField numberInput;

    @FXML
    private Label resLabel;

    @FXML
    void checkEvenSum(ActionEvent event) {
        double x = Double.parseDouble(numberInput.getText());
        double y;

        if (x < 0) {
            if (Math.PI + x < 0) {
                resLabel.setText("Ошибка: под корнем отрицательное число!");
                return;
            }
            y = Math.pow(x, 5) - 10 - Math.pow(Math.PI + x, 0.25);
        } else if (x < 1) {
            y = Math.pow(Math.pow(x, 3) + 3, 3) - Math.sqrt(0.5 * Math.PI + x);
        } else {
            y = x * (Math.pow(x, 4) + 3 * x) + Math.log(Math.PI + x);
        }

        resLabel.setText(String.format("y = %.4f", y));
    }
}
