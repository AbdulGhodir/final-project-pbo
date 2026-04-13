package com.bootcamp.projectpbo.admin;

import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBKursusHelper;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Kursus;
import com.bootcamp.projectpbo.database.data.Student;
import com.bootcamp.projectpbo.database.data.User;
import java.io.IOException;
import java.util.ArrayList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class AdminViewStudentController {

    @FXML private Label dashboardButton;
    @FXML private Label kelolaAnggotaButton;
    @FXML private Label kelolaKategoriButton;
    @FXML private Label kelolaKursusButton;
    @FXML private Label kelolaPengajarButton;
    @FXML private Button logoutButton;
    @FXML private Label namaLabel;
    @FXML private Label usernameLabel;
    @FXML private AnchorPane rootPane;
    @FXML private Label totalKursusStudent;
    @FXML private Label nama;
    @FXML private Label username;
    @FXML private VBox listKursusStudent;
    @FXML private StackPane deletePopUp;
    @FXML private Label textDelete;
    
    Student selectedStudent = AdminStudentController.selectedStudent;
    ArrayList<Kursus> kursusStudent = DBKursusHelper.getKususFromStudent(selectedStudent.getUsername());
    ArrayList<Student> allStudent = DBUserHelper.getAllStudent();
    User usernameIsLogin = LoginController.usernameIsLogin;
    
    @FXML
    void initialize() {
        usernameLabel.setText(usernameIsLogin.getUsername());
        namaLabel.setText(usernameIsLogin.getNama());
        
        username.setText(selectedStudent.getUsername());
        nama.setText(selectedStudent.getNama());
        totalKursusStudent.setText(selectedStudent.getJumlahKursus());
        
        listKursusStudent.getChildren().clear();
        
        for (Kursus k : kursusStudent) {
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
            listKursusStudent.getChildren().add(list);
        }
    }
    
    @FXML
    void onEditButtonClick(ActionEvent event) throws IOException {
        App.setRoot("admin/adminFormStudentPage");
    }

    @FXML
    void onHapusButtonClick(ActionEvent event) {
        deleteStudent(selectedStudent);
    }
    
    void deleteStudent(Student student) {
        selectedStudent = student;
        textDelete.setText("Apakah anda yakin ingin menghapus murid bernama " + selectedStudent.getNama() + "? Semua data dan akses yang ada di akun ini akan dihapus");
        
        deletePopUp.setVisible(true);
    }
    
    @FXML
    void onDeleteConfirm(ActionEvent event) throws IOException {
        DBUserHelper.deleteUser(selectedStudent.getUsername());
        
        selectedStudent = null;
        App.setRoot("admin/adminStudentPage");
    }
    
    @FXML
    void onDeleteCancel(ActionEvent event) {
        selectedStudent = null;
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
