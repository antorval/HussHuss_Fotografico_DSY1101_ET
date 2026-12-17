package com.example.examen_transversal_dsy;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("husshussMain-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1203, 727);
        stage.setTitle("Huss Huss PhotoStudio");
        stage.setScene(scene);
        stage.show();
    }
}
