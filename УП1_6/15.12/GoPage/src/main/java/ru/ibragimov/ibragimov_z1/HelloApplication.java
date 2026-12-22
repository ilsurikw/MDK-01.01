package ru.ibragimov.ibragimov_z1;

import javafx.application.Application;
import javafx.stage.Stage;
import ru.ibragimov.ibragimov_z1.util.Manager;

import java.io.IOException;

public class HelloApplication extends Application {
    private static Manager s;

    @Override
    public void start(Stage stage) throws IOException {
        s = new Manager(stage);
        s.switchTo("scene1.fxml", "Задание 1");
    }

    public static Manager getScene() {
        return s;
    }

    public static void main(String[] args) {
        launch();
    }
}
