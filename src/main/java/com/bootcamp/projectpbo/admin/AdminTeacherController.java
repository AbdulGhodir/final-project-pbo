package com.bootcamp.projectpbo.admin;

import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBKursusHelper;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Kursus;
import com.bootcamp.projectpbo.database.data.Teacher;
import com.bootcamp.projectpbo.database.data.User;
import java.io.IOException;

import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class AdminTeacherController {

    @FXML private Label dashboardButton;
    @FXML private Label kelolaAnggotaButton;
    @FXML private Label kelolaKategoriButton;
    @FXML private Label kelolaKursusButton;
    @FXML private Label kelolaPengajarButton;
    @FXML private VBox listAllTeacher;
    @FXML private Button logoutButton;
    @FXML private Label namaLabel;
    @FXML private AnchorPane rootPane;
    @FXML private Button tambahPengajarButton;
    @FXML private Label usernameLabel;
    @FXML private StackPane deletePopUp;
    @FXML private ComboBox<Teacher> alokasiTeacherComboBox;
    @FXML private Label deleteText;
    @FXML private Group textComboBox;
    
    ArrayList<Teacher> allTeacher = DBUserHelper.getAllTeacher();
    public static Teacher selectedTeacher;
    ArrayList<Kursus> kursusTeacher;
    User usernameIsLogin = LoginController.usernameIsLogin;
    
    @FXML
    void initialize() {
        usernameLabel.setText(usernameIsLogin.getUsername());
        namaLabel.setText(usernameIsLogin.getNama());
        
        tampilListTeacher();
    }
    
    void tampilListTeacher() {
        
        listAllTeacher.getChildren().clear();
        
        Image viewImage = new Image(getClass().getResourceAsStream("/com/bootcamp/projectpbo/images/view.png"), 40, 40, false, false);
        Image deleteImage = new Image(getClass().getResourceAsStream("/com/bootcamp/projectpbo/images/delete.png"), 40, 40, false, false);
        Image editImage = new Image(getClass().getResourceAsStream("/com/bootcamp/projectpbo/images/edit.png"), 40, 40, false, false);
        
        for (Teacher teacher : allTeacher) {
            String nama, username, jumlah;
            
            nama = teacher.getNama();
            username = teacher.getUsername();
            jumlah = teacher.getJumlahKursus();
            
            Label labelNama = new Label(nama);
            Label labelKategori = new Label(username);
            Label labelTeacher = new Label(jumlah);
            
            Label[] label = {labelNama, labelKategori, labelTeacher};
            
            for (int j = 0; j < 3; j++) {
                label[j].setPrefWidth(250);
                label[j].setWrapText(true);
                label[j].setTextAlignment(TextAlignment.CENTER);
                label[j].setAlignment(Pos.CENTER);
                label[j].setTextFill(Color.WHITE);
                label[j].setStyle("-fx-font-size: 16px; -fx-font-family: HelveticaCE; -fx-font-weight: bold;");
            }
            
            ImageView view = new ImageView(viewImage);
            ImageView delete = new ImageView(deleteImage);
            ImageView edit = new ImageView(editImage);
            
            view.setCursor(Cursor.HAND);
            view.setOnMouseClicked (event -> {
                try {
                    openViewPage(teacher);
                } catch (IOException ex) {
                    Logger.getLogger(AdminTeacherController.class.getName()).log(Level.SEVERE, null, ex);
                }
            });
            
            delete.setCursor(Cursor.HAND);
            delete.setOnMouseClicked (event -> {
                deleteTeacher(teacher);
            });
            
            edit.setCursor(Cursor.HAND);
            edit.setOnMouseClicked (event -> {
                try {
                    openEditPage(teacher);
                } catch (IOException ex) {
                    Logger.getLogger(AdminTeacherController.class.getName()).log(Level.SEVERE, null, ex);
                }
            });
            
            HBox list = new HBox();
            list.setSpacing(10);
            list.setPrefWidth(900);
            list.setPrefHeight(70);
            list.setAlignment(Pos.CENTER);
            list.setStyle("-fx-border-color: #4a4a60; -fx-border-width: 0 0 1 0;");

            list.getChildren().addAll(label[0], label[1], label[2], view, delete, edit);
            listAllTeacher.getChildren().add(list);
        }
    }
    
    void openViewPage(Teacher teacher) throws IOException {
        selectedTeacher = teacher;
        App.setRoot("admin/adminViewTeacherPage");
    }
    
    void openEditPage(Teacher teacher) throws IOException {
        selectedTeacher = teacher;
        App.setRoot("admin/adminFormTeacherPage");
    }
    
    void deleteTeacher(Teacher teacher) {
        selectedTeacher = teacher;
        kursusTeacher = DBKursusHelper.getKususFromTeacher(selectedTeacher.getUsername());
        String textDelete;
        ArrayList<Teacher> alokasiTeacher = new ArrayList<>(allTeacher);
        
        if (kursusTeacher.isEmpty()) {
            textDelete = "Apakah anda yakin ingin menghapus pengajar " + selectedTeacher.getNama();
            deleteText.setText(textDelete);
            textComboBox.setVisible(false);
        } else {
            deleteText.setVisible(true);
            textComboBox.setVisible(true);
            textDelete = "Pengajar dalam kursus tidak boleh kosong. Alokasikan pengajar untuk menggantikan ";
            textDelete += selectedTeacher.getNama();
            textDelete += " di kursus ";
            alokasiTeacher.remove(selectedTeacher);
            alokasiTeacherComboBox.getItems().clear();
            alokasiTeacherComboBox.getItems().addAll(alokasiTeacher);

            for (Kursus k : kursusTeacher) {
                textDelete += k.getNama() + ", ";
            }
            
            textDelete += "di bawah ini:";
            deleteText.setText(textDelete);
        }
        
        deletePopUp.setVisible(true);
        
    }
    
    @FXML
    void onDeleteConfirm(ActionEvent event) {
        ArrayList<Kursus> kursusTeacher = DBKursusHelper.getKususFromTeacher(selectedTeacher.getUsername());

        deletePopUp.setVisible(false);
        alokasiTeacherComboBox.setVisible(false);
        Teacher newTeacher = alokasiTeacherComboBox.getValue();
        
        allTeacher = DBUserHelper.getAllTeacher();
        tampilListTeacher();

        for (Kursus k : kursusTeacher) {
            DBKursusHelper.updateKursus(k.getId(), k.getNama(), k.getId_kategori(), newTeacher.getUsername(), k.getDeskripsi(), k.getHarga());
        }
        
        DBUserHelper.deleteUser(selectedTeacher.getUsername());
        
        selectedTeacher = null;
        allTeacher = DBUserHelper.getAllTeacher();
        tampilListTeacher();
    }
    
    @FXML
    void onDeleteCancel(ActionEvent event) {
        selectedTeacher = null;
        deletePopUp.setVisible(false);
    }
    
    @FXML
    void onTambahPengajarButtonClick(ActionEvent event) throws IOException {
        selectedTeacher = null;
        App.setRoot("admin/adminFormTeacherPage");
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
