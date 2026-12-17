package ru.ibragimov.ibragimov_dop2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField nmbOne;

    @FXML
    private Button resBtn;

    @FXML
    private Label resLbl;

    @FXML
    void resBtn(ActionEvent event) {
        int a = Integer.parseInt(nmbOne.getText());
        int b = (a - 1) / 100 + 1;
        resLbl.setText("Столетие: " + b);
    }
}

