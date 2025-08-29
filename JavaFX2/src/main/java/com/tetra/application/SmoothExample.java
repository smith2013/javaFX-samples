package com.tetra.application;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.shape.Circle;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class SmoothExample extends Application {
	@Override
	public void start(Stage stage) {
		// Creating a Circle
		Circle circle = new Circle(150.0, 150.0, 100.0);

		circle.setFill(Color.BLUE);
		circle.setStroke(Color.YELLOW);
		circle.setStrokeWidth(5.0);
		circle.setSmooth(true);

		// Creating a Group object
		Group root = new Group(circle);

		// Creating a scene object
		Scene scene = new Scene(root, 300, 300);

		// Setting title to the Stage
		stage.setTitle("Drawing a Circle");

		// Adding scene to the stage
		stage.setScene(scene);

		// Displaying the contents of the stage
		stage.show();
	}

	public static void main(String args[]) {
		launch(args);
	}
}