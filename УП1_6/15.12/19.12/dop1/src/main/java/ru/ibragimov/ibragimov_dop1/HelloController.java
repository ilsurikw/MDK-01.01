package ru.ibragimov.ibragimov_dop1;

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
        int n = Integer.parseInt(nmbOne.getText());
        int k = Integer.parseInt(nmbTwo.getText());
        double s = 0;

        for (int i = 1; i <= n; i++) {
            double a = Math.pow(i, k);
            s = s + a;
        }

        resLbl.setText(String.valueOf(s));
    }
}
