package ru.ibragimov.ibragimov_z1.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ru.ibragimov.ibragimov_z1.HelloApplication;

import java.io.IOException;

public class Controller3 {

    @FXML
    private TextField nmbX;

    @FXML
    private TextField nmbA;

    @FXML
    private TextField nmbY;

    @FXML
    private TextField nmbB;

    @FXML
    private Label resLabel;

    @FXML
    private void resBtnOnAction(ActionEvent event) {
        double x = Double.parseDouble(nmbX.getText());
        double a = Double.parseDouble(nmbA.getText());
        double y = Double.parseDouble(nmbY.getText());
        double b = Double.parseDouble(nmbB.getText());

        double chocPrice = a / x;
        double irisPrice = b / y;
        double ratio = chocPrice / irisPrice;

        resLabel.setText(String.format("1 кг шок: %.2f р., 1 кг ирис: %.2f р., дороже в %.2f раз", chocPrice, irisPrice, ratio));
    }

    @FXML
    private void goToScene4(ActionEvent event) throws IOException {
        HelloApplication.getScene().switchTo("scene4.fxml", "Задание 4");
    }
}