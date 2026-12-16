package ru.ibragimov.ibragimov_z2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import javafx.event.ActionEvent;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField nmbOne;

    @FXML
    private TextField nmbTwo;

    @FXML
    private Label resLbl;

    @FXML
    void btnRes(ActionEvent event) {
        double a = Double.parseDouble(nmbOne.getText());
        double b = Double.parseDouble(nmbTwo.getText());

        if (a > b) {
            resLbl.setText("Большее число: " + a);
        } else if (b > a) {
            resLbl.setText("Большее число: " + b);
        } else {
            resLbl.setText("Числа равны");
        }
    }
}

