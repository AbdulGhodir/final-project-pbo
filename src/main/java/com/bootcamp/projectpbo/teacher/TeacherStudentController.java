package com.bootcamp.projectpbo.teacher;

import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.User;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class TeacherStudentController implements Initializable {

    @FXML private VBox listAllStudent;

    User userInLogin = LoginController.usernameIsLogin;
    ArrayList<User> allStudent = DBUserHelper.getAllStudent(userInLogin.getUsername());
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listAllStudent.getChildren().clear();
        
        int number = 1;
        for (User student : allStudent) {
            Label nama = new Label(student.getNama());
            Label username = new Label(student.getUsername());
            String nomor = String.valueOf(number);
            Label no = new Label(nomor);
            number++;
            
            Label[] label = {no, nama, username};
            
            for (int j = 0; j < 3; j++) {
                label[j].setPrefWidth(300);
                label[j].setWrapText(true);
                label[j].setTextAlignment(TextAlignment.CENTER);
                label[j].setAlignment(Pos.CENTER);
                label[j].setTextFill(Color.WHITE);
                label[j].setStyle("-fx-font-size: 16px; -fx-font-family: HelveticaCE; -fx-font-weight: bold;");
            }
            
            label[0].setPrefWidth(50);
            
            HBox list = new HBox();
            list.setSpacing(5);
            list.setPrefWidth(890);
            list.setPrefHeight(70);
            list.setAlignment(Pos.CENTER);
            list.setStyle("-fx-border-color: #4a4a60; -fx-border-width: 0 0 1 0;");
            
            list.getChildren().addAll(label[0], label[1], label[2]);
            listAllStudent.getChildren().add(list);
        }
    }

}