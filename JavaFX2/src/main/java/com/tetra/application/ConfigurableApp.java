package com.tetra.application;

import java.util.List;
import java.util.Map;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class ConfigurableApp extends Application {
    private int windowWidth = 600;
    private int windowHeight = 400;
    private String windowTitle = "Default Title";
    private String initialFile = null;
    
    @Override
    public void init() throws Exception {
        // start() 메서드 호출 전에 인수 처리
        Parameters params = getParameters();
        List<String> unnamed = params.getUnnamed();
        Map<String, String> namedParams = params.getNamed();
        
        // 이름 있는 매개변수 처리
        if (namedParams.containsKey("width")) {
            windowWidth = Integer.parseInt(namedParams.get("width"));
        }
        if (namedParams.containsKey("height")) {
            windowHeight = Integer.parseInt(namedParams.get("height"));
        }
        if (namedParams.containsKey("title")) {
            windowTitle = namedParams.get("title");
        }
        
        // 무인수 매개변수 처리 (일반적으로 파일 경로 등)
        if (!unnamed.isEmpty()) {
            initialFile = unnamed.get(0);
        }
    }
    
    @Override
    public void start(Stage primaryStage) {
        // 처리된 인수로 UI 설정
        primaryStage.setTitle(windowTitle);
        primaryStage.setWidth(windowWidth);
        primaryStage.setHeight(windowHeight);
        
        Label infoLabel = new Label();
        infoLabel.setText("Window Size: " + windowWidth + "x" + windowHeight + 
                         "\nTitle: " + windowTitle +
                         "\nInitial File: " + (initialFile != null ? initialFile : "None"));
        
        Scene scene = new Scene(new StackPane(infoLabel), windowWidth, windowHeight);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }

	
}