package com.tetra.application;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class EventFilterKeyboard extends Application {
	@Override
	public void start(Stage primaryStage) throws Exception {
		// Adding Labels and TextFileds to the scene
		Label label1 = new Label("Insert Key");
		Label label2 = new Label("Event");

		label1.setTranslateX(100);
		label1.setTranslateY(100);

		label2.setTranslateX(100);
		label2.setTranslateY(150);

		TextField text1 = new TextField();
		TextField text2 = new TextField();

		text1.setTranslateX(250);
		text1.setTranslateY(100);
		text2.setTranslateX(250);
		text2.setTranslateY(150);

		// Creating EventHandler Object
		EventHandler<KeyEvent> filter = new EventHandler<KeyEvent>() {
			@Override
			public void handle(KeyEvent event) {
				text2.setText("Event : " + event.getEventType());
				text1.setText(event.getText());
				event.consume();
			}
		};

		// Registering Event Filter for the event generated on text field
		text1.addEventFilter(KeyEvent.ANY, filter);

		// Setting Group and Scene
		Group root = new Group();
		root.getChildren().addAll(label1, label2, text1, text2);
		Scene scene = new Scene(root, 500, 300);
		primaryStage.setScene(scene);
		primaryStage.setTitle("Adding Event Filter");
		primaryStage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}