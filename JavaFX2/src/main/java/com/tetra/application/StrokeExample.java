package com.tetra.application;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.StrokeType;
import javafx.stage.Stage;

public class StrokeExample extends Application {

	@Override
	public void start(Stage arg0) throws Exception {
		// TODO Auto-generated method stub
		Polygon triangle = new Polygon();
		
		triangle.getPoints().addAll(new Double[] {
				100.0,50.0, 200.0,100.0,100.0,250.0
		});
		
		triangle.setFill(Color.RED);
		triangle.setStroke(Color.BLACK);
		triangle.setStrokeType(StrokeType.CENTERED);
		triangle.setStrokeWidth(7.0);
		
		Group root = new Group(triangle);
		Scene scene = new Scene(root,600,300);
		arg0.setScene(scene);
		arg0.show();

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch(args);
	}

}
