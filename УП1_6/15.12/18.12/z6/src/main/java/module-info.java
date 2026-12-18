module ru.ibragimov.ibragimov_z6 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.ibragimov.ibragimov_z6 to javafx.fxml;
    exports ru.ibragimov.ibragimov_z6;
}