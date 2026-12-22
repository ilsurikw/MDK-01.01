package ru.ibragimov.ibragimov_z1.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ru.ibragimov.ibragimov_z1.HelloApplication;

import java.io.IOException;

public class Controller7 {

    @FXML
    private TextField nmbN;

    @FXML
    private Label resLabel;

    @FXML
    private void resBtnOnAction(ActionEvent event) {
        int n = Integer.parseInt(nmbN.getText());
        String res = "";

        if (n % 2 == 0) {
            res = "четное ";
        } else {
            res = "нечетное ";
        }

        if (n < 10) {
            res = res + "однозначное число";
        } else if (n < 100) {
            res = res + "двузначное число";
        } else {
            res = res + "трехзначное число";
        }

        resLabel.setText(res);
    }

    @FXML
    private void goToScene1(ActionEvent event) throws IOException {
        HelloApplication.getScene().switchTo("scene1.fxml", "Задание 1");
    }
}
