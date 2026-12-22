package ru.ibragimov.ibragimov_z1.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ru.ibragimov.ibragimov_z1.HelloApplication;

import java.io.IOException;

public class Controller1 {

    @FXML
    private TextField nmbN;

    @FXML
    private Label resLabel;

    @FXML
    private void resBtnOnAction(ActionEvent event) {
        int n = Math.abs(Integer.parseInt(nmbN.getText()));
        int sum = (n / 10) + (n % 10);

        if (sum % 2 == 0) {
            resLabel.setText("Да, сумма цифр четная (" + sum + ")");
        } else {
            resLabel.setText("Нет, сумма цифр нечетная (" + sum + ")");
        }
    }

    @FXML
    private void goToScene2(ActionEvent event) throws IOException {
        HelloApplication.getScene().switchTo("scene2.fxml", "Задание 2");
    }
}
