package com.tetra.application;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class AnotherApp extends Application {

	@SuppressWarnings("unused")
	@Override
	public void start(Stage primaryStage) {
		try {
			primaryStage.setTitle("Java FX Title");

			Button btn = new Button("click me");
			
			btn.setOnAction(event -> {
				System.out.println("Java Version: " + System.getProperty("java.version"));
				System.out.println("JavaFX Version: " + System.getProperty("javafx.version"));
			});

			StackPane layout = new StackPane(btn);
			ObservableList<Node> list = layout.getChildren();
			
			for (Node node : list) {
				System.out.println(node.getClass().getName());
			}
			Scene scene = new Scene(layout, 300, 200);

			primaryStage.setScene(scene);
			primaryStage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
}
