package com.example.keyeventexample;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    static Stage primaryStage;
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        // initialize() is called during fxmlLoader.load(), BEFORE the scene has been created.
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);

        // AFTER the scene has been created, call any Controller initialization methods that rely on the scene.
        HelloController controller = fxmlLoader.getController(); // Get the controller instance
        controller.setupHandlers();

        stage.show();
    }
}
