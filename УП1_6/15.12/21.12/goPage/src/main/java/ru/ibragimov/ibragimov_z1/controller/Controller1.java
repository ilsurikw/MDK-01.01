package ru.ibragimov.ibragimov_z1.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ru.ibragimov.ibragimov_z1.HelloApplication;

import java.io.IOException;

public class Controller1 {

    @FXML
    private TextField nmbA;

    @FXML
    private TextField nmbB;

    @FXML
    private TextField nmbC;

    @FXML
    private Label resLabel;

    @FXML
    private void resBtnOnAction(ActionEvent event) {
        double a = Double.parseDouble(nmbA.getText());
        double b = Double.parseDouble(nmbB.getText());
        double c = Double.parseDouble(nmbC.getText());

        double v = a * b * c;
        double s = 2 * (a * b + b * c + a * c);

        resLabel.setText("V = " + v + "   S = " + s);
    }

    @FXML
    private void goToScene2(ActionEvent event) throws IOException {
        HelloApplication.getScene().switchTo("scene2.fxml", "Задание 2");
    }
}