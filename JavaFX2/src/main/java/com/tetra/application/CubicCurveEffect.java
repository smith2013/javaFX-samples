package com.tetra.application;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.effect.DropShadow;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.shape.CubicCurve;

public class CubicCurveEffect extends Application {
	@Override
	public void start(Stage stage) {
		// Drawing a cubic curve
		CubicCurve cubicCurve = new CubicCurve();

		// Setting properties to cubic curve
		cubicCurve.setStartX(50.0f);
		cubicCurve.setStartY(100.0f);
		cubicCurve.setControlX1(200.0f);
		cubicCurve.setControlY1(40.0f);
		cubicCurve.setControlX2(150.0f);
		cubicCurve.setControlY2(200.0f);
		cubicCurve.setEndX(200.0f);
		cubicCurve.setEndY(50.0f);

		cubicCurve.setFill(Color.RED);

		// Instantiating the DropShadow class
		DropShadow ds = new DropShadow();

		// Applying DropShadow effect to cubicCurve
		cubicCurve.setEffect(ds);

		// Creating a Group object
		Group root = new Group(cubicCurve);

		// Creating a scene object
		Scene scene = new Scene(root, 300, 300);

		// Setting title to the Stage
		stage.setTitle("Drawing a cubic curve");

		// Adding scene to the stage
		stage.setScene(scene);

		// Displaying the contents of the stage
		stage.show();
	}

	public static void main(String args[]) {
		launch(args);
	}
}