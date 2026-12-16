package ru.ibragimov.ibragimov_z3;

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
    private TextField nmbThree;

    @FXML
    private Label resLbl;

    @FXML
    void btnRes(ActionEvent event) {
        double a = Double.parseDouble(nmbOne.getText());
        double b = Double.parseDouble(nmbTwo.getText());
        double c = Double.parseDouble(nmbThree.getText());

        double min = a;
        if (b < min) {
            min = b;
        }
        if (c < min) {
            min = c;
        }

        double max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }

        resLbl.setText("Наименьшее: " + min + ", наибольшее: " + max);
    }
}
