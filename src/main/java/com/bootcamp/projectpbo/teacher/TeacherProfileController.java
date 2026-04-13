package com.bootcamp.projectpbo.teacher;

import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Teacher;
import com.bootcamp.projectpbo.database.data.User;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

public class TeacherProfileController implements Initializable {

    @FXML private Label nama;
    @FXML private Label username;
    @FXML private Label role;
    @FXML private Label jumlahKursus;

    User userIsLogin = LoginController.usernameIsLogin;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Teacher teacherInLogin = DBUserHelper.getTeacherFromUsername(userIsLogin.getUsername());
        
        nama.setText(teacherInLogin.getNama());
        username.setText(teacherInLogin.getUsername());
        role.setText(teacherInLogin.getRole());
        jumlahKursus.setText(teacherInLogin.getJumlahKursus());
    }

    
}