package ru.ibragimov.ibragimov_z1;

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
        double l = Double.parseDouble(nmbTwo.getText());
        double m = 0;

        switch (n) {
            case 1:
                m = l * 0.1;
                break;
            case 2:
                m = l * 1000;
                break;
            case 3:
                m = l;
                break;
            case 4:
                m = l * 0.001;
                break;
            case 5:
                m = l * 0.01;
                break;
        }

        resLbl.setText("Длина в метрах: " + m);
    }
}

