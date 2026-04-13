package com.bootcamp.projectpbo.admin;

import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Teacher;
import com.bootcamp.projectpbo.database.data.User;
import java.io.IOException;
import java.util.ArrayList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

public class AdminFormTeacherController {

    @FXML private Label dashboardButton;
    @FXML private Label kelolaAnggotaButton;
    @FXML private Label kelolaKategoriButton;
    @FXML private Label kelolaKursusButton;
    @FXML private Label kelolaPengajarButton;
    @FXML private Button logoutButton;
    @FXML private TextField namaField;
    @FXML private Label namaLabel;
    @FXML private PasswordField passwordField;
    @FXML private AnchorPane rootPane;
    @FXML private Label title;
    @FXML private TextField usernameField;
    @FXML private Label usernameLabel;
    
    Teacher teacherInEdit = AdminTeacherController.selectedTeacher;
    boolean editMode = (teacherInEdit != null) ? true : false;
    User usernameIsLogin = LoginController.usernameIsLogin;
    
    @FXML
    void initialize() {
        usernameLabel.setText(usernameIsLogin.getUsername());
        namaLabel.setText(usernameIsLogin.getNama());
        
        if (editMode) {
            title.setText("Edit Info Pengajar");
            namaField.setText(teacherInEdit.getNama());
            usernameField.setText(teacherInEdit.getUsername());
            passwordField.setText(teacherInEdit.getPassword());
        }
    }
    
    @FXML
    void onSimpanButtonClick(ActionEvent event) throws IOException {
        String newNama = namaField.getText();
        String newUsername = usernameField.getText();
        String newPassword = passwordField.getText();
                
        if (editMode) {
            String username = teacherInEdit.getUsername();
            DBUserHelper.updateUser(username, newUsername, newNama, newPassword);
        } else {
            DBUserHelper.createUser(newUsername, newNama, newPassword, "teacher");
        }
        
        App.setRoot("admin/adminTeacherPage");
    }
    
    @FXML
    void dashboardClick(MouseEvent event) throws IOException {
        App.setRoot("admin/adminDashboardPage");
    }

    @FXML
    void kelolaKursusClick(MouseEvent event) throws IOException {
        App.setRoot("admin/adminKursusPage");
    }

    @FXML
    void kelolaKategoriClick(MouseEvent event) throws IOException {
        App.setRoot("admin/adminKategoriPage");
    }

    @FXML
    void kelolaPengajarClick(MouseEvent event) throws IOException {
        App.setRoot("admin/adminTeacherPage");
    }

    @FXML
    void kelolaAnggotaClick(MouseEvent event) throws IOException {
        App.setRoot("admin/adminStudentPage");
    }

    @FXML
    void onLogoutButtonClick(ActionEvent event) throws IOException {
        usernameIsLogin = null;
        App.setRoot("auth/loginPage");
    }
}