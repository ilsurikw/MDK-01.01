module ru.ibragimov.ibragimov_dop1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.ibragimov.ibragimov_dop1 to javafx.fxml;
    exports ru.ibragimov.ibragimov_dop1;
}