package com.tetra.uicontrols;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RegistrationPage extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // FXML 파일 로드
        Parent root = FXMLLoader.load(getClass().getResource("/com/tetra/uicontrols/fxml/Registration.fxml"));
        
        // Scene 생성
        Scene scene = new Scene(root);
        
        // Stage 설정
        stage.setTitle("Registration Example");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}