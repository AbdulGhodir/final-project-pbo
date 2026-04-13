package com.bootcamp.projectpbo.auth;

import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.User;

import java.io.IOException;
import java.sql.SQLException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class RegisterController {
    @FXML private Group registerMenu;
    @FXML private Group registerRole;
    @FXML private Label titleLabel;
    @FXML private TextField namaField;
    @FXML private Label namaInvalid;
    @FXML private TextField usernameField;
    @FXML private Label usernameInvalid;
    @FXML private PasswordField passwordField;
    @FXML private Label passwordInvalid;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label confirmPasswordInvalid;
    @FXML private Button registerButton;
    
    private String role = null;
    
    @FXML
    void onRegisterButtonClick(ActionEvent event) throws IOException, SQLException {
        String username = usernameField.getText();
        String nama = namaField.getText();
        String password = passwordField.getText();
                
        namaInvalid.setVisible(false);
        usernameInvalid.setVisible(false);
        passwordInvalid.setVisible(false);
        
        boolean check = false;
        if (nama.isEmpty()) {
            check = false;
            namaInvalid.setVisible(true);
        } else {
            check = true;
            if (username.isEmpty()) {
                check = false;
                usernameInvalid.setText("Username tidak boleh kosong");
                usernameInvalid.setVisible(true);
            } else {
                check = true;
                if (password.isEmpty()) {
                    check = false;
                    passwordInvalid.setVisible(true);
                } else {
                    check = true;
                }
            }
        }
        
        if (check) {
                if (username.contains(" ")) {
                usernameInvalid.setText("Username tidak boleh ada spasi");
                usernameInvalid.setVisible(true);
                if (!password.equals(confirmPasswordField.getText())){
                    confirmPasswordInvalid.setVisible(true);
                } else {
                    confirmPasswordInvalid.setVisible(false);
                }
            } else if (DBUserHelper.getUserFromUsername(username) != null) {
                usernameInvalid.setText("Username sudah dipakai");
                usernameInvalid.setVisible(true);
                if (!password.equals(confirmPasswordField.getText())){
                    confirmPasswordInvalid.setVisible(true);
                } else {
                    confirmPasswordInvalid.setVisible(false);
                }
            } else {
                    usernameInvalid.setVisible(false);
                if (password.equals(confirmPasswordField.getText())) {
                    DBUserHelper.createUser(username, nama, password, role);
                    App.setRoot("auth/loginPage");
                    confirmPasswordInvalid.setVisible(false);
                } else {
                    usernameInvalid.setVisible(false);
                    confirmPasswordInvalid.setVisible(true);
                }
            }
        }
    }
    
    @FXML
    void onMouseInRegisterButton(MouseEvent event) {
        registerButton.setOpacity(0.8);
    }

    @FXML
    void onMouseOutRegisterButton(MouseEvent event) {
        registerButton.setOpacity(1);
    }

    @FXML
    void goToLoginClick(ActionEvent event) throws IOException {
        App.setRoot("auth/loginPage");
    }
    
    @FXML
    void onRoleStudentClick(MouseEvent event) {
        registerMenu.setVisible(true);
        registerRole.setVisible(false);
        titleLabel.setText("Buat Akun Murid");
        role = "student";
    }

    @FXML
    void onRoleTeacherClick(MouseEvent event) {
        registerMenu.setVisible(true);
        registerRole.setVisible(false);
        titleLabel.setText("Buat Akun Pengajar");
        role = "teacher";
    }

}