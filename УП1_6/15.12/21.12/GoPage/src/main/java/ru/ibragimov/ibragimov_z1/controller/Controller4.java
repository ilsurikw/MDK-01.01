package ru.ibragimov.ibragimov_z1.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ru.ibragimov.ibragimov_z1.HelloApplication;

import java.io.IOException;

public class Controller4 {

    @FXML
    private TextField nmbX;

    @FXML
    private Label resLabel;

    @FXML
    private void resBtnOnAction(ActionEvent event) {
        double x = Double.parseDouble(nmbX.getText());
        double y;

        if (x < 0) {
            y = Math.pow(x, 5) - 10 - Math.pow(Math.PI + x, 0.25);
        } else if (x < 1) {
            y = Math.pow(Math.pow(x, 3) + 3, 3) - Math.sqrt(0.5 * Math.PI + x);
        } else {
            y = x * (Math.pow(x, 4) + 3 * x) + Math.log(Math.PI + x);
        }

        resLabel.setText(String.format("y = %.4f", y));
    }

    @FXML
    private void goToScene5(ActionEvent event) throws IOException {
        HelloApplication.getScene().switchTo("scene5.fxml", "Задание 5");
    }
}
