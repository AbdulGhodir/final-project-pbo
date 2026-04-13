package com.bootcamp.projectpbo.admin;

import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Student;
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
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class AdminStudentController {

    @FXML private Label dashboardButton;
    @FXML private Label kelolaAnggotaButton;
    @FXML private Label kelolaKategoriButton;
    @FXML private Label kelolaKursusButton;
    @FXML private Label kelolaPengajarButton;
    @FXML private Button logoutButton;
    @FXML private Label namaLabel;
    @FXML private Label usernameLabel;
    @FXML private VBox listAllStudent;
    @FXML private Label textDelete;
    @FXML private StackPane deletePopUp;
    
    ArrayList<Student> allStudent = DBUserHelper.getAllStudent();
    public static Student selectedStudent;
    User usernameIsLogin = LoginController.usernameIsLogin;
    
    @FXML
    void initialize(){
        usernameLabel.setText(usernameIsLogin.getUsername());
        namaLabel.setText(usernameIsLogin.getNama());
        
        listAllStudent.getChildren().clear();
        
        Image viewImage = new Image(getClass().getResourceAsStream("/com/bootcamp/projectpbo/images/view.png"), 40, 40, false, false);
        Image deleteImage = new Image(getClass().getResourceAsStream("/com/bootcamp/projectpbo/images/delete.png"), 40, 40, false, false);
        Image editImage = new Image(getClass().getResourceAsStream("/com/bootcamp/projectpbo/images/edit.png"), 40, 40, false, false);
        
        String nama, username, jumlahKursus;
        
        for(int i=0 ; i<allStudent.size(); i++){
            int index = i;
            nama = allStudent.get(i).getNama();
            username = allStudent.get(i).getUsername();
            jumlahKursus = allStudent.get(i).getJumlahKursus();
            
            Label labelNama = new Label(nama);
            Label labelUsername = new Label(username);
            Label labelJumlahKursus = new Label(jumlahKursus);
            
            Label[] label = {labelNama, labelUsername, labelJumlahKursus};
            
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
                    openViewPage(allStudent.get(index));
                } catch (IOException ex) {
                    Logger.getLogger(AdminKursusController.class.getName()).log(Level.SEVERE, null, ex);
                }
            });
            
            delete.setCursor(Cursor.HAND);
            delete.setOnMouseClicked (event -> {
                deleteStudent(allStudent.get(index));
            });
            
            
            edit.setCursor(Cursor.HAND);
            edit.setOnMouseClicked (event -> {
                try {
                    openEditPage(allStudent.get(index));
                } catch (IOException ex) {
                    Logger.getLogger(AdminKursusController.class.getName()).log(Level.SEVERE, null, ex);
                }
            });
            
            HBox barisMurid = new HBox();
            barisMurid.setSpacing(10);
            barisMurid.setPrefWidth(900);
            barisMurid.setPrefHeight(70);
            barisMurid.setAlignment(Pos.CENTER);
            barisMurid.setStyle("-fx-border-color: #4a4a60; -fx-border-width: 0 0 1 0;");
       
            barisMurid.getChildren().addAll(label[0], label[1], label[2], view, delete, edit);
            listAllStudent.getChildren().add(barisMurid);
        }
    }
    
    @FXML
    void onTambahMuridButtonClick(ActionEvent event) throws IOException {
        selectedStudent = null;
        App.setRoot("admin/adminFormStudentPage");
    }
        
    @FXML
    void openViewPage(Student student) throws IOException {
        selectedStudent = student;
        App.setRoot("admin/adminViewStudentPage");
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
    
    void openEditPage(Student student) throws IOException {
        selectedStudent = student;
        App.setRoot("admin/adminFormStudentPage");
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
