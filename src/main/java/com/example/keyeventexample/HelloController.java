package com.example.keyeventexample;

import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.security.Key;

public class HelloController {

    @FXML
    private Label keyEventText;

    public void initialize() {
        System.out.println("HelloController initialize()");
    }

    public void setupHandlers() {
        System.out.println("HelloController setupHandlers()");
        Scene scene = keyEventText.getScene();
        scene.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent keyEvent) {
                handleEvent(keyEvent);
            }
        });

        scene.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                handleEvent(mouseEvent);
            }
        });
    }

    @FXML
    public void handleEvent(Event event) {
        if (event.getClass() == KeyEvent.class) {
            KeyEvent keyEvent = (KeyEvent) event;
            System.out.println("Key Pressed: " + keyEvent);
            keyEventText.setText("Key: " + keyEvent.getText());
        }

        if (event.getClass() == MouseEvent.class) {
            MouseEvent mouseEvent = (MouseEvent) event;
            System.out.println("Mouse Clicked: " + mouseEvent);
            keyEventText.setText("Mouse: x=" + mouseEvent.getX() + " y=" + mouseEvent.getY());
        }
    }
}
