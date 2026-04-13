package com.bootcamp.projectpbo.admin;

import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBKursusHelper;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Kursus;
import com.bootcamp.projectpbo.database.data.User;

import java.io.IOException;
import java.util.ArrayList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class AdminDashboardController {
    @FXML private Label dashboardButton;
    @FXML private Label dashboardKelolaAnggota;
    @FXML private Label dashboardKelolaKategori;
    @FXML private Label dashboardKelolaKursus;
    @FXML private Label dashboardKelolaPengajar;
    @FXML private Button logoutButton;
    @FXML private Label namaLabel;
    @FXML private Label usernameLabel;
    @FXML private VBox listKursusPopuler;
    @FXML private Label totalStudent;
    @FXML private Label totalTeacher;
    @FXML private Label totalKursus;
    
    User usernameIsLogin = LoginController.usernameIsLogin;
    
    @FXML
    void initialize() {
        usernameLabel.setText(usernameIsLogin.getUsername());
        namaLabel.setText(usernameIsLogin.getNama());

        totalStudent.setText(DBUserHelper.totalStudent());
        totalTeacher.setText(DBUserHelper.totalTeacher());
        totalKursus.setText(DBKursusHelper.totalKursus());
        
        ArrayList<Kursus> kursusPopuler = DBKursusHelper.getKursusPopoler();
        
        listKursusPopuler.getChildren().clear();
        int size = kursusPopuler.size();
        
        for (int i = 0; i < 5; i++) {
            String nama, kategori, teacher, jumlahAnggota;
            
            if (i < size) {
                nama = kursusPopuler.get(i).getNama();
                kategori = kursusPopuler.get(i).getNamaKategori();
                teacher = kursusPopuler.get(i).getNamaTeacher();
                jumlahAnggota = kursusPopuler.get(i).getJumlahPendaftar();
            } else {
                nama = "-";
                kategori = "-";
                teacher = "-";
                jumlahAnggota = "-";
            }
            
            Label labelNama = new Label(nama);
            Label labelKategori = new Label(kategori);
            Label labelTeacher = new Label(teacher);
            Label labelJumlah = new Label(jumlahAnggota);
            
            Label[] label = {labelNama, labelKategori, labelTeacher, labelJumlah};
            
            for (int j = 0; j < 4; j++) {
                label[j].setPrefWidth(220);
                label[j].setWrapText(true);
                label[j].setTextAlignment(TextAlignment.CENTER);
                label[j].setAlignment(Pos.CENTER);
                label[j].setTextFill(Color.WHITE);
                label[j].setStyle("-fx-font-size: 16px; -fx-font-family: HelveticaCE; -fx-font-weight: bold;");
            }
            
            HBox list = new HBox();
            list.setPrefHeight(70);
            list.setAlignment(Pos.CENTER);
            list.setStyle("-fx-border-color: #4a4a60; -fx-border-width: 0 0 1 0;");

            
            list.getChildren().addAll(label[0], label[1], label[2], label[3]);
            listKursusPopuler.getChildren().add(list);
        }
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
