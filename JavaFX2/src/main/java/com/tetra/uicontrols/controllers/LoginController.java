package com.tetra.uicontrols.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class LoginController {

	@FXML 
	private TextField emailField;
	@FXML
	private PasswordField passwordField;
	@FXML 
	private Button submitButton;
	@FXML
	private Button clearButton;
	@FXML
	private GridPane gridPane;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	
	 @FXML
    private void handleSubmitButtonAction() {
        System.out.println("Email: " + emailField.getText());
        System.out.println("Password: " + passwordField.getText());
        // 로그인 처리 로직 추가
    }

    @FXML
    private void handleClearButtonAction() {
        emailField.clear();
        passwordField.clear();
    }
}
