package com.tetra.application;

import javafx.application.Application;
import javafx.stage.Stage;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;

import javafx.scene.robot.Robot;

public class RobotExample extends Application {
    @Override
    public void start(Stage stage) {
        Button button = new Button("Click me");
        button.setOnAction(e -> button.setText("Clicked!"));

        stage.setScene(new Scene(new StackPane(button), 200, 100));
        stage.show();

//        // Robot 사용
//        Robot robot = new Robot();
//        robot.mouseMove(220, 50);
//        robot.mouseClick();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
