package com.tetra.application;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.effect.Bloom;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.shape.QuadCurve;

public class QuadCurveEffect extends Application {
	@Override
	public void start(Stage stage) {
		// Creating a QuadCurve
		QuadCurve quadCurve = new QuadCurve();

		// Adding properties to the Quad Curve
		quadCurve.setStartX(100.0);
		quadCurve.setStartY(220.0f);
		quadCurve.setEndX(300.0f);
		quadCurve.setEndY(220.0f);
		quadCurve.setControlX(250.0f);
		quadCurve.setControlY(0.0f);

		quadCurve.setFill(Color.RED);

		// Instantiating the Bloom class
		Bloom bloom = new Bloom();

		// setting threshold for bloom
		bloom.setThreshold(0.0);

		// Applying bloom effect to quadCurve
		quadCurve.setEffect(bloom);

		// Creating a Group object
		Group root = new Group(quadCurve);

		// Creating a scene object
		Scene scene = new Scene(root, 400, 300);

		// Setting title to the Stage
		stage.setTitle("Drawing a Quad curve");

		// Adding scene to the stage
		stage.setScene(scene);

		// Displaying the contents of the stage
		stage.show();
	}

	public static void main(String args[]) {
		launch(args);
	}
}