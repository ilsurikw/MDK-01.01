package ru.ibragimov.ibragimov_z4;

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
        double x = Double.parseDouble(nmbOne.getText());
        int n = Integer.parseInt(nmbTwo.getText());

        double s = 1.0;
        double p = 1.0;
        double f = 1.0;

        for (int i = 1; i <= n; i++) {
            p = p * x;
            f = f * i;
            s = s + (p / f);
        }

        resLbl.setText(String.valueOf(s));
    }
}
