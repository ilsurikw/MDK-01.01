package ru.ibragimov.ibragimov_z5;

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
        int n = Integer.parseInt(nmbOne.getText());

        double u1 = 0;
        double u2 = 0;
        double v1 = 1;
        double v2 = 1;

        double u = 0;
        double v = 0;

        for (int i = 3; i <= n; i++) {
            u = (u2 - u1 * v2 - v1) / (1 + u2 * u2 + v2 * v2);
            v = (u2 - v2) / (Math.abs(u1 + v2) + 2);

            u1 = u2;
            u2 = u;
            v1 = v2;
            v2 = v;
        }

        resLbl.setText(String.valueOf(v));
    }
}
