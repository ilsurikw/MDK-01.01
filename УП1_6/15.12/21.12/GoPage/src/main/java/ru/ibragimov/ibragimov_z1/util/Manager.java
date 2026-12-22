package ru.ibragimov.ibragimov_z1.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ru.ibragimov.ibragimov_z1.HelloApplication;

import java.io.IOException;

public class Manager {

    private final Stage stage;

    public Manager(Stage stage) {
        this.stage = stage;
    }

    public void switchTo(String fxml, String title) throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(fxml));
        Scene scene = new Scene(loader.load());
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }
}
