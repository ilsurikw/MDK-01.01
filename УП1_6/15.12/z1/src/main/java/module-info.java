module ru.ibragimov.ibragimov_task1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.ibragimov.ibragimov_task1 to javafx.fxml;
    exports ru.ibragimov.ibragimov_task1;
}