package ru.ibragimov.ibragimov_z6;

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
        boolean f = false;

        while (n > 0) {
            if (n % 10 == 5) {
                f = true;
            }
            n = n / 10;
        }

        resLbl.setText("" + f);
    }
}
