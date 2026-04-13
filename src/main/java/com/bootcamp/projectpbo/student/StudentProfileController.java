package com.bootcamp.projectpbo.student;

import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Student;
import com.bootcamp.projectpbo.database.data.User;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

public class StudentProfileController implements Initializable {

    @FXML private Label nama;
    @FXML private Label username;
    @FXML private Label role;
    @FXML private Label jumlahKursus;

    User userIsLogin = LoginController.usernameIsLogin;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Student teacherInLogin = DBUserHelper.getStudentFromUsername(userIsLogin.getUsername());
        
        nama.setText(teacherInLogin.getNama());
        username.setText(teacherInLogin.getUsername());
        role.setText(teacherInLogin.getRole());
        jumlahKursus.setText(teacherInLogin.getJumlahKursus());
    }

    
}