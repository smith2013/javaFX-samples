package com.tetra.application;

import javafx.animation.PathTransition;
import javafx.animation.PathTransition.OrientationType;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.shape.Circle;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.scene.shape.Shape;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class PathtransitionExample extends Application {

	@Override
	public void start(Stage stage) throws Exception {
		// TODO Auto-generated method stub

		Circle circle = new Circle();
		circle.setCenterX(100);
		circle.setCenterY(10);
		circle.setRadius(10);
		
		Text text = new Text("hello, I'm here");
		
		Shape shape = Shape.union(circle, text);
		
		Path path = new Path();
		MoveTo moveTo = new MoveTo(100,10);
		
		LineTo l1 = new LineTo(400,50);
		LineTo l2 = new LineTo(300,80);
		LineTo l3 = new LineTo(200,10);
		LineTo l4 = new LineTo(100,10);
		
		path.getElements().add(moveTo);
		path.getElements().addAll(l1,l2,l3,l4);
		
		PathTransition pathtrans = new PathTransition();
		pathtrans.setNode(shape);
		pathtrans.setPath(path);
		pathtrans.setDuration(javafx.util.Duration.millis(1000));
		pathtrans.setOrientation(OrientationType.ORTHOGONAL_TO_TANGENT);
		pathtrans.setCycleCount(10);
		pathtrans.play();
		
		Group group = new Group(shape,path);
		Scene scene = new Scene(group, 600,300);
		stage.setScene(scene);
		stage.show();
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch(args);
	}

}
