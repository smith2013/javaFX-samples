package com.tetra.uicontrols.controllers;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import com.tetra.common.model.User;
import com.tetra.common.services.UserService;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;

public class RegistrationController implements Initializable {

	Logger logger = LoggerFactory.getLogger(getClass());
	@FXML
	ListView<String> listView;
	
    @FXML
    private CheckBox chkDotnet;

    @FXML
    private CheckBox chkJava;

    @FXML
    private ChoiceBox<?> choiceBoxLoc;

    @FXML
    private DatePicker datePicker;

    @FXML
    private ToggleGroup genderGroup;

    
    @FXML
    private TextField nameField;

    @FXML
    private ToggleGroup reserveGroup;

    @FXML
    private ToggleButton toggleBtnNo;

    @FXML
    private ToggleButton toggleBtnYes;

    @FXML
    void mouseClickedEvent(MouseEvent event) {
    		String selectedItem = listView.getSelectionModel().getSelectedItem().toString();
    	    System.out.println("선택된 항목: " + selectedItem);

    	    // 멀티 선택일 경우
    	    System.out.println("전체 선택 항목: " + listView.getSelectionModel().getSelectedItems());
    }
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		// TODO Auto-generated method stub
		listView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		ObservableList<String> names = FXCollections.observableArrayList("Engineering", "MCA", "MBA", "Graduation", "MTECH", "Mphil", "Phd");
		listView.getItems().addAll(names);
		 UserService userService = new UserService();

	        // 모든 사용자 조회
	        System.out.println("=== 모든 사용자 ===");
	        List<User> users = userService.getAllUsers();
	        for (User user : users) {
	            System.out.println(user);
	        }

	        // 특정 사용자 조회
	        System.out.println("\n=== ID 1인 사용자 ===");
	        User user = userService.getUserById(1);
	        System.out.println(user);

//	        // 새 사용자 추가
//	        System.out.println("\n=== 새 사용자 추가 ===");
//	        User newUser = new User();
//	        newUser.setName("홍길동");
//	        newUser.setAge(30);
//	        userService.addUser(newUser);
//	        System.out.println("추가된 사용자 ID: " + newUser.getId());
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
