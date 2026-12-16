package ru.ibragimov.ibragimov_z5;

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
    void resBtn(ActionEvent event) {
        double x = Double.parseDouble(nmbOne.getText());
        double y = Double.parseDouble(nmbTwo.getText());

        double r2 = x * x + y * y;

        if (r2 > 100 || y < -x) {
            resLbl.setText("Нет");
        } else if (r2 == 100 || y == -x) {
            resLbl.setText("На границе");
        } else {
            resLbl.setText("Да");
        }
    }
}
