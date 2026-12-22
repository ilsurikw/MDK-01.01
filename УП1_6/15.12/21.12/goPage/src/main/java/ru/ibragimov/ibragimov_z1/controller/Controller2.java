package ru.ibragimov.ibragimov_z1.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ru.ibragimov.ibragimov_z1.HelloApplication;

import java.io.IOException;

public class Controller2 {

    @FXML
    private TextField nmbX1;

    @FXML
    private TextField nmbY1;

    @FXML
    private TextField nmbX2;

    @FXML
    private TextField nmbY2;

    @FXML
    private Label resLabel;

    @FXML
    private void resBtnOnAction(ActionEvent event) {
        double x1 = Double.parseDouble(nmbX1.getText());
        double y1 = Double.parseDouble(nmbY1.getText());
        double x2 = Double.parseDouble(nmbX2.getText());
        double y2 = Double.parseDouble(nmbY2.getText());

        double a = Math.abs(x2 - x1);
        double b = Math.abs(y2 - y1);
        double s = a * b;
        double p = 2 * (a + b);

        resLabel.setText("S = " + s + "   P = " + p);
    }

    @FXML
    private void goToScene3(ActionEvent event) throws IOException {
        HelloApplication.getScene().switchTo("scene3.fxml", "Задание 3");
    }
}