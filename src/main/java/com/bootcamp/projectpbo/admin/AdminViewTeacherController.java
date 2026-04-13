package com.bootcamp.projectpbo.admin;

import com.bootcamp.projectpbo.App;
import static com.bootcamp.projectpbo.admin.AdminTeacherController.selectedTeacher;
import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBKursusHelper;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Kursus;
import com.bootcamp.projectpbo.database.data.Teacher;
import com.bootcamp.projectpbo.database.data.User;
import java.io.IOException;
import java.util.ArrayList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class AdminViewTeacherController {

    @FXML private Label dashboardButton;
    @FXML private Label kelolaAnggotaButton;
    @FXML private Label kelolaKategoriButton;
    @FXML private Label kelolaKursusButton;
    @FXML private Label kelolaPengajarButton;
    @FXML private VBox listKursusTeacher;
    @FXML private Button logoutButton;
    @FXML private Label nama;
    @FXML private Label namaLabel;
    @FXML private AnchorPane rootPane;
    @FXML private Label totalKursusTeacher;
    @FXML private Label username;
    @FXML private Label usernameLabel;
    @FXML private StackPane deletePopUp;
    @FXML private ComboBox<Teacher> alokasiTeacherComboBox;
    @FXML private Label deleteText;
    @FXML private Group textComboBox;
    
    Teacher selectedTeacher = AdminTeacherController.selectedTeacher;
    ArrayList<Kursus> kursusTeacher = DBKursusHelper.getKususFromTeacher(selectedTeacher.getUsername());
    ArrayList<Teacher> allTeacher = DBUserHelper.getAllTeacher();
    User usernameIsLogin = LoginController.usernameIsLogin;
    
    @FXML
    void initialize() {
        usernameLabel.setText(usernameIsLogin.getUsername());
        namaLabel.setText(usernameIsLogin.getNama());
        
        username.setText(selectedTeacher.getUsername());
        nama.setText(selectedTeacher.getNama());
        totalKursusTeacher.setText(selectedTeacher.getJumlahKursus());
        
        listKursusTeacher.getChildren().clear();
        
        for (Kursus k : kursusTeacher) {
            Label labelNama = new Label(k.getNama());
            Label labelKategori = new Label(k.getNamaKategori());
            
            Label[] label = new Label[] {labelNama, labelKategori};
            
            label[0].setStyle("-fx-font-size: 16px; -fx-font-family: HelveticaCE; -fx-font-weight: bold;");
            label[1].setStyle("-fx-font-size: 10px; -fx-font-family: HelveticaCE; -fx-font-weight: bold; -fx-background-color: #ffb48a; -fx-background-radius: 10; -fx-label-padding: 0 10 0 10;");

            for (int i = 0; i < 2; i++) {
                label[i].setTextAlignment(TextAlignment.CENTER);
                label[i].setAlignment(Pos.CENTER);
                label[i].setTextFill(Color.WHITE);
            }
            
            VBox list = new VBox();
            list.setSpacing(5);
            list.getChildren().addAll(label[0], label[1]);
            listKursusTeacher.getChildren().add(list);
        }
    }
    
    @FXML
    void onEditButtonClick(ActionEvent event) throws IOException {
        App.setRoot("admin/adminFormTeacherPage");
    }

    @FXML
    void onHapusButtonClick(ActionEvent event) {
        deleteTeacher(selectedTeacher);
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
            alokasiTeacher.removeIf(t -> t.getUsername().equals(selectedTeacher.getUsername()));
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
    void onDeleteConfirm(ActionEvent event) throws IOException {
        ArrayList<Kursus> kursusTeacher = DBKursusHelper.getKususFromTeacher(selectedTeacher.getUsername());
        
        deletePopUp.setVisible(false);
        alokasiTeacherComboBox.setVisible(false);
        Teacher newTeacher = alokasiTeacherComboBox.getValue();
        
        for (Kursus k : kursusTeacher) {
            DBKursusHelper.updateKursus(k.getId(), k.getNama(), k.getId_kategori(), newTeacher.getUsername(), k.getDeskripsi(), k.getHarga());
        }
        
        DBUserHelper.deleteUser(selectedTeacher.getUsername());
        
        selectedTeacher = null;
        App.setRoot("admin/adminTeacherPage");
    }
    
    @FXML
    void onDeleteCancel(ActionEvent event) {
        selectedTeacher = null;
        deletePopUp.setVisible(false);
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
