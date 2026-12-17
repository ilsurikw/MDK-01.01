package ru.ibragimov.ibragimov_z1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField nmbOne;

    @FXML
    private Button resBtn;

    @FXML
    private Label resLbl;

    @FXML
    void resBtn(ActionEvent event) {
        int number = Integer.parseInt(nmbOne.getText());
        int tens = number / 10;
        int units = number % 10;
        resLbl.setText("Десятки: " + tens + ", Единицы: " + units);
    }
}
