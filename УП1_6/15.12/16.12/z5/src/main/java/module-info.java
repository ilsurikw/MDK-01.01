module ru.ibragimov.ibragimov_z5 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.ibragimov.ibragimov_z5 to javafx.fxml;
    exports ru.ibragimov.ibragimov_z5;
}