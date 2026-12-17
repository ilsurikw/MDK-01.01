package ru.ibragimov.ibragimov_z3;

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
        int b = a % 7;

        switch (b) {
            case 0:
                resLbl.setText("0 - воскресенье");
                break;
            case 1:
                resLbl.setText("1 - понедельник");
                break;
            case 2:
                resLbl.setText("2 - вторник");
                break;
            case 3:
                resLbl.setText("3 - среда");
                break;
            case 4:
                resLbl.setText("4 - четверг");
                break;
            case 5:
                resLbl.setText("5 - пятница");
                break;
            case 6:
                resLbl.setText("6 - суббота");
                break;
        }
    }
}


