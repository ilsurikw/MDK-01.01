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
    private TextField nmbB;

    @FXML
    private Label resLabel;

    @FXML
    private void resBtnOnAction(ActionEvent event) {
        double x = Double.parseDouble(nmbX.getText());
        double b = Double.parseDouble(nmbB.getText());

        double z = x * x + b * b;
        double chisl = Math.pow(x, 6) + Math.cbrt(z * Math.pow(x, 4) + Math.cos(x + z));
        double znam = Math.log10(Math.abs(x + z));
        double a = chisl / znam;

        resLabel.setText(String.format("a = %.4f", a));
    }

    @FXML
    private void goToScene1(ActionEvent event) throws IOException {
        HelloApplication.getScene().switchTo("scene1.fxml", "Задание 1");
    }
}