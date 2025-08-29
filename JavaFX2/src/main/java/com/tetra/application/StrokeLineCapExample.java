package com.tetra.application;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class StrokeLineCapExample extends Application {
	@Override
	public void start(Stage stage) {
		// Creating a Triangle
		Rectangle rect = new Rectangle(50.0, 50.0, 200.0, 70.0);

		rect.setFill(Color.BLUE);
		rect.setStroke(Color.RED);
		rect.setStrokeWidth(7.0);
		rect.setStrokeLineCap(StrokeLineCap.ROUND);

		// Creating a Group object
		Group root = new Group(rect);

		// Creating a scene object
		Scene scene = new Scene(root, 300, 300);

		// Setting title to the Stage
		stage.setTitle("Drawing a Rectangle");

		// Adding scene to the stage
		stage.setScene(scene);

		// Displaying the contents of the stage
		stage.show();
	}

	public static void main(String args[]) {
		launch(args);
	}
}