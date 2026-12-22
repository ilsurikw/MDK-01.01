package ru.ibragimov.ibragimov_z1.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ru.ibragimov.ibragimov_z1.HelloApplication;

import java.io.IOException;

public class Controller6 {

    @FXML
    private TextField nmbN;

    @FXML
    private Label resLabel;

    @FXML
    private void resBtnOnAction(ActionEvent event) {
        int n = Integer.parseInt(nmbN.getText());

        if (n == 0) {
            resLabel.setText("нулевое число");
        } else {
            String res = "";
            if (n > 0) {
                res = "положительное ";
            } else {
                res = "отрицательное ";
            }
            if (n % 2 == 0) {
                res = res + "четное число";
            } else {
                res = res + "нечетное число";
            }
            resLabel.setText(res);
        }
    }

    @FXML
    private void goToScene7(ActionEvent event) throws IOException {
        HelloApplication.getScene().switchTo("scene7.fxml", "Доп. задание 2");
    }
}
