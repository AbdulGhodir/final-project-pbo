package com.bootcamp.projectpbo.admin;

import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBKategoriHelper;
import com.bootcamp.projectpbo.database.DBKursusHelper;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Kategori;
import com.bootcamp.projectpbo.database.data.Kursus;
import com.bootcamp.projectpbo.database.data.Teacher;
import com.bootcamp.projectpbo.database.data.User;

import java.io.IOException;
import java.util.ArrayList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class AdminFormKursusController {

    @FXML private Label dashboardButton;
    @FXML private TextArea deskripsiTextArea;
    @FXML private TextField hargaField;
    @FXML private ComboBox<Kategori> kategoriComboBox;
    @FXML private Label kelolaAnggotaButton;
    @FXML private Label kelolaKategoriButton;
    @FXML private Label kelolaKursusButton;
    @FXML private Label kelolaPengajarButton;
    @FXML private Button logoutButton;
    @FXML private Button logoutButton1;
    @FXML private TextField namaKursusField;
    @FXML private Label namaLabel;
    @FXML private ComboBox<User> pengajarComboBox;
    @FXML private Button simpanButton;
    @FXML private Label usernameLabel;
    @FXML private Label titleText;
    
    Kursus kursusInEdit = AdminKursusItemController.selectedKursus;
    boolean editMode = (kursusInEdit != null) ? true : false;
    User usernameIsLogin = LoginController.usernameIsLogin;
    
    @FXML
    void initialize() {
        usernameLabel.setText(usernameIsLogin.getUsername());
        namaLabel.setText(usernameIsLogin.getNama());
        
        ArrayList<Kategori> allKategori = DBKategoriHelper.getAllKategori();
        ArrayList<Teacher> allTeacher = DBUserHelper.getAllTeacher();
        
        kategoriComboBox.getItems().addAll(allKategori);
        pengajarComboBox.getItems().addAll(allTeacher);
        
        if (editMode) {
            Kategori kategori = DBKategoriHelper.getKategoriFromId(kursusInEdit.getId_kategori());
            User teacher = DBUserHelper.getUserFromUsername(kursusInEdit.getUsername_teacher());
            
            namaKursusField.setText(kursusInEdit.getNama());
            kategoriComboBox.setValue(kategori);
            pengajarComboBox.setValue(teacher);
            hargaField.setText(kursusInEdit.getHarga());
            deskripsiTextArea.setText(kursusInEdit.getDeskripsi());
            titleText.setText("Edit Kursus " + kursusInEdit.getNama());
        }
    }
    
    @FXML
    void onSimpanButtonClick(ActionEvent event) throws IOException {
        Kategori kategori = kategoriComboBox.getValue();
        User teacher = pengajarComboBox.getValue();

        String nama = namaKursusField.getText();
        String idKategori = kategori.getId_kategori();
        String usernameTeacher = teacher.getUsername();
        String deskripsi = deskripsiTextArea.getText();
        String harga = hargaField.getText();
        
        if (editMode) {
            String id = kursusInEdit.getId();
            DBKursusHelper.updateKursus(id, nama, idKategori, usernameTeacher, deskripsi, harga);
        } else {
            DBKursusHelper.createKursus(nama, idKategori, usernameTeacher, deskripsi, harga);
        }
        
        App.setRoot("admin/adminKursusPage");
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