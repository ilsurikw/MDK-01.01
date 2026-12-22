package ru.ibragimov.ibragimov_z1.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ru.ibragimov.ibragimov_z1.HelloApplication;

import java.io.IOException;

public class Controller3 {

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

        double min = a;
        if (b < min) min = b;
        if (c < min) min = c;

        double max = a;
        if (b > max) max = b;
        if (c > max) max = c;

        resLabel.setText("Наименьшее: " + min + "Наибольшее:" + max);
    }

    @FXML
    private void goToScene4(ActionEvent event) throws IOException {
        HelloApplication.getScene().switchTo("scene4.fxml", "Задание 4");
    }
}
