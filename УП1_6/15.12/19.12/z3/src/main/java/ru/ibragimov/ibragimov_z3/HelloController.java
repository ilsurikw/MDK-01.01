package ru.ibragimov.ibragimov_z3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField nmbOne;

    @FXML
    private TextField nmbTwo;

    @FXML
    private Label resLbl;

    @FXML
    void btnRes() {
        int a = Integer.parseInt(nmbOne.getText());
        int b = Integer.parseInt(nmbTwo.getText());
        int s = 0;

        for (int i = a; i <= b; i++) {
            s = s + i;
        }

        resLbl.setText(String.valueOf(s));
    }
}
