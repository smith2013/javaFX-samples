package com.tetra.application;


import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
public class EventFilterMouse extends Application {

	@Override
	public void start(Stage arg0) throws Exception {
		// TODO Auto-generated method stub
		Circle circle = new Circle();
		circle.setCenterX(100);
		circle.setCenterY(100);
		circle.setRadius(10);
		circle.setFill(Color.RED);
		circle.setStrokeWidth(5);
		
		EventHandler<MouseEvent> mouseFilter = new EventHandler<MouseEvent>() {

			@Override
			public void handle(MouseEvent event) {
				// TODO Auto-generated method stub
				System.out.println("Mouse Clicked");
				circle.setFill(Color.MAGENTA);
			}
		};
		
		circle.addEventFilter(MouseEvent.MOUSE_CLICKED, mouseFilter);
		
		Group group = new Group(circle);
		Scene scene = new Scene(group,600,300);
		arg0.setScene(scene);
		arg0.show();

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch(args);
	}

}
