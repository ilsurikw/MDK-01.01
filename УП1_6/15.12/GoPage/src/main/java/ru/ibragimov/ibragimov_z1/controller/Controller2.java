package ru.ibragimov.ibragimov_z1.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ru.ibragimov.ibragimov_z1.HelloApplication;

import java.io.IOException;

public class Controller2 {

    @FXML
    private TextField nmbA;

    @FXML
    private TextField nmbB;

    @FXML
    private Label resLabel;

    @FXML
    private void resBtnOnAction(ActionEvent event) {
        double a = Double.parseDouble(nmbA.getText());
        double b = Double.parseDouble(nmbB.getText());

        if (a > b) {
            resLabel.setText("Большее число: " + a);
        } else if (b > a) {
            resLabel.setText("Большее число: " + b);
        } else {
            resLabel.setText("Числа равны: " + a);
        }
    }

    @FXML
    private void goToScene3(ActionEvent event) throws IOException {
        HelloApplication.getScene().switchTo("scene3.fxml", "Задание 3");
    }
}

