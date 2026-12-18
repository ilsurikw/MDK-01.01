package ru.ibragimov.ibragimov_z4;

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
        int n = Integer.parseInt(nmbOne.getText());
        double f = 1;

        while (n > 0) {
            f = f * n;
            n = n - 2;
        }

        resLbl.setText("N!! = " + f);
    }
}
