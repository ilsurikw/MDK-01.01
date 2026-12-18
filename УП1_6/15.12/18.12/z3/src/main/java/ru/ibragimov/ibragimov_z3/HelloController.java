package ru.ibragimov.ibragimov_z3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField nmbOne;

    @FXML
    private TextField nmbTwo;

    @FXML
    private Label resLbl;

    @FXML
    private Button btnRes;

    @FXML
    protected void btnRes() {
        int n = Integer.parseInt(nmbOne.getText());
        double x = Double.parseDouble(nmbTwo.getText());
        double r, d, l, s;

        switch (n) {
            case 1:
                d = 2 * x;
                l = 2 * 3.14 * x;
                s = 3.14 * x * x;
                resLbl.setText("D = " + d + "\nL = " + l + "\nS = " + s);
                break;
            case 2:
                r = x / 2;
                l = 2 * 3.14 * r;
                s = 3.14 * r * r;
                resLbl.setText("R = " + r + "\nL = " + l + "\nS = " + s);
                break;
            case 3:
                r = x / (2 * 3.14);
                d = 2 * r;
                s = 3.14 * r * r;
                resLbl.setText("R = " + r + "\nD = " + d + "\nS = " + s);
                break;
            case 4:
                r = Math.sqrt(x / 3.14);
                d = 2 * r;
                l = 2 * 3.14 * r;
                resLbl.setText("R = " + r + "\nD = " + d + "\nL = " + l);
                break;
        }
    }
}
