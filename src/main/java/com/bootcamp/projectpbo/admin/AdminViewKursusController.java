package com.bootcamp.projectpbo.admin;

import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Kategori;
import com.bootcamp.projectpbo.database.data.Kursus;
import com.bootcamp.projectpbo.database.data.User;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.input.MouseEvent;

public class AdminViewKursusController {

    @FXML private Label dashboardButton;
    @FXML private Label kelolaKursusButton;
    @FXML private Label kelolaPengajarButton;
    @FXML private Label kelolaAnggotaButton;
    @FXML private Label kelolaKategoriButton;
    @FXML private Button logoutButton;
    @FXML private Label namaLabel;
    @FXML private Label usernameLabel;
    @FXML private Label namaKursusText;
    @FXML private Label teacherText;
    @FXML private Label deskripsiText;
    @FXML private Label hargaText;
    @FXML private Button editKursusButton;

    Kursus kursusInView = AdminKursusItemController.selectedKursus;
    User usernameIsLogin = LoginController.usernameIsLogin;
    
    @FXML
    void initialize() {
        usernameLabel.setText(usernameIsLogin.getUsername());
        namaLabel.setText(usernameIsLogin.getNama());
        
        namaKursusText.setText(kursusInView.getNama());
        teacherText.setText("Pengajar " + kursusInView.getNamaTeacher());
        deskripsiText.setText(kursusInView.getDeskripsi());
        int harga = Integer.parseInt(kursusInView.getHarga());
        String formatedHarga = String.format("%,d", harga);
        hargaText.setText("Rp " + formatedHarga);
    }
    
    @FXML
    void onEditKursusButtonClick(ActionEvent event) throws IOException {
        App.setRoot("admin/adminFormKursusPage");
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