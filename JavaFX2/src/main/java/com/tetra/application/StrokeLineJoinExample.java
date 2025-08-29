package com.tetra.application;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.StrokeLineJoin;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class StrokeLineJoinExample extends Application {
	@Override
	public void start(Stage stage) {
		// Creating a Triangle
		Polygon triangle = new Polygon();

		// Adding coordinates to the polygon
		triangle.getPoints().addAll(new Double[] { 100.0, 50.0, 170.0, 150.0, 100.0, 250.0, });
		triangle.setFill(Color.BLUE);
		triangle.setStroke(Color.BLACK);
		triangle.setStrokeWidth(7.0);
		triangle.setStrokeLineJoin(StrokeLineJoin.BEVEL);
//		StrokeLineJoin.ROUND,StrokeLineJoin.MITER

		// Creating a Group object
		Group root = new Group(triangle);

		// Creating a scene object
		Scene scene = new Scene(root, 300, 300);

		// Setting title to the Stage
		stage.setTitle("Drawing a Triangle");

		// Adding scene to the stage
		stage.setScene(scene);

		// Displaying the contents of the stage
		stage.show();
	}

	public static void main(String args[]) {
		launch(args);
	}
}