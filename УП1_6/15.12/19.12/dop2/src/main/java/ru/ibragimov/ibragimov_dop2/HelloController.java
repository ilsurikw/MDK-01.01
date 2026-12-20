package ru.ibragimov.ibragimov_dop2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField nmbOne;

    @FXML
    private Label resLbl;

    @FXML
    void btnRes() {
        double eps = Double.parseDouble(nmbOne.getText());
        double s = 0;
        int i = 1;
        double a = 1.0 / (Math.pow(4, i) + Math.pow(5, i + 2));

        while (Math.abs(a) >= eps) {
            s = s + a;
            i++;
            a = 1.0 / (Math.pow(4, i) + Math.pow(5, i + 2));
        }

        resLbl.setText(String.valueOf(s));
    }
}
