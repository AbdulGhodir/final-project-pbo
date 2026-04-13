package com.bootcamp.projectpbo.auth;

import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.User;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label loginInvalidLabel;
    @FXML private Button loginButton;

    private String username;
    public static User usernameIsLogin = DBUserHelper.getUserFromUsername("skizoo");
    
    @FXML
    void onLoginButtonClick(ActionEvent event) throws IOException {
        username = usernameField.getText();
        String password = passwordField.getText();
        
        User user = DBUserHelper.getUserFromUsername(username);

        if (user != null && user.getPassword().equals(password)) {
            usernameIsLogin = user;
            
            if (user.getRole().equals("admin")) {
                App.setRoot("admin/adminDashboardPage");
            } else if (user.getRole().equals("teacher")) {
                App.setRoot("teacher/sideBarTeacher");
            } else if (user.getRole().equals("student"))
                App.setRoot("student/sideBarStudent");
            
            loginInvalidLabel.setVisible(false);
        } else {
            loginInvalidLabel.setVisible(true);
        }
    }

    @FXML
    void goToRegisterClick(ActionEvent event) throws IOException {
        App.setRoot("auth/registerPage");
    }

}