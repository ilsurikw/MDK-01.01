module ru.ibragimov.ibragimov_dop2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.ibragimov.ibragimov_dop2 to javafx.fxml;
    exports ru.ibragimov.ibragimov_dop2;
}