package com.tetra.application;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;
import javafx.stage.Stage;

public class SVGCurveExample extends Application {
	@Override
	public void start(Stage stage) {
		// Creating a SVGPath object
		SVGPath svgPath = new SVGPath();

		String path = "M 70 110 C 70 180, 210 180, 210 90";

		// Setting the SVGPath in the form of string
		svgPath.setContent(path);

		// Setting the stroke and fill of the path
		svgPath.setStroke(Color.BLACK);
		svgPath.setFill(Color.ORANGE);

		// Creating a Group object
		Group root = new Group(svgPath);

		// Creating a scene object
		Scene scene = new Scene(root, 300, 300);

		// Setting title to the Stage
		stage.setTitle("Drawing a Bezier Curve");

		// Adding scene to the stage
		stage.setScene(scene);

		// Displaying the contents of the stage
		stage.show();
	}

	public static void main(String args[]) {
		launch(args);
	}
}