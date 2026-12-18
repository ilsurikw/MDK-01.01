module ru.ibragimov.ibragimov_z4 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.ibragimov.ibragimov_z4 to javafx.fxml;
    exports ru.ibragimov.ibragimov_z4;
}