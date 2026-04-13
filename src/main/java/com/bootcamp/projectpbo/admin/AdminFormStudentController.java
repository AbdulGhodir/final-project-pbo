package com.bootcamp.projectpbo.admin;

import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Student;
import com.bootcamp.projectpbo.database.data.User;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

public class AdminFormStudentController {

    @FXML private Label dashboardButton;
    @FXML private Label kelolaAnggotaButton;
    @FXML private Label kelolaKategoriButton;
    @FXML private Label kelolaKursusButton;
    @FXML private Label kelolaPengajarButton;
    @FXML private Button logoutButton;
    @FXML private Label namaLabel;
    @FXML private TextField namaMurid;
    @FXML private PasswordField passwordMurid;
    @FXML private AnchorPane rootPane;
    @FXML private Label title;

    @FXML
    private Label usernameLabel;

    @FXML
    private TextField usernameMurid;

    Student studentInEdit = AdminStudentController.selectedStudent;
    boolean editMode = (studentInEdit != null) ? true : false;
    User usernameIsLogin = LoginController.usernameIsLogin;
    
    @FXML
    void initialize() {
        usernameLabel.setText(usernameIsLogin.getUsername());
        namaLabel.setText(usernameIsLogin.getNama());
        
        if (editMode) {
            title.setText("Edit Info Murid");
            namaMurid.setText(studentInEdit.getNama());
            usernameMurid.setText(studentInEdit.getUsername());
            passwordMurid.setText(studentInEdit.getPassword());
        }
    }
    
    @FXML
    void onSimpanButtonClick(ActionEvent event) throws IOException {
        String newNama = namaMurid.getText();
        String newUsername = usernameMurid.getText();
        String newPassword = passwordMurid.getText();
                
        if (editMode) {
            String username = studentInEdit.getUsername();
            DBUserHelper.updateUser(username, newUsername, newNama, newPassword);
        } else {
            DBUserHelper.createUser(newUsername, newNama, newPassword, "student");
        }
        
        App.setRoot("admin/adminStudentPage");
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