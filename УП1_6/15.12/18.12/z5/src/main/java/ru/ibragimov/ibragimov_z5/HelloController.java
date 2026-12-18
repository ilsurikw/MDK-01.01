package ru.ibragimov.ibragimov_z5;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField nmbOne;

    @FXML
    private Label resLbl;

    @FXML
    private Button resBtn;

    @FXML
    protected void resBtn() {
        double p = Double.parseDouble(nmbOne.getText());
        double s = 1000;
        int k = 0;

        while (s <= 1100) {
            s = s + s * p / 100;
            k++;
        }

        resLbl.setText("Месяцев (K) = " + k + "\nСумма (S) = " + s);
    }
}
