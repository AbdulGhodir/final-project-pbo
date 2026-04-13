package com.bootcamp.projectpbo.admin;

import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBKategoriHelper;
import com.bootcamp.projectpbo.database.DBKursusHelper;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Kategori;
import com.bootcamp.projectpbo.database.data.Kursus;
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
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class AdminKategoriController {

    @FXML private Label dashboardButton;
    @FXML private Label kelolaAnggotaButton;
    @FXML private Label kelolaKategoriButton;
    @FXML private Label kelolaKursusButton;
    @FXML private Label kelolaPengajarButton;
    @FXML private VBox listKategori;
    @FXML private Button logoutButton;
    @FXML private Label namaLabel;
    @FXML private AnchorPane rootPane;
    @FXML private Label usernameLabel;
    @FXML private Group popUpTambahKategori;
    @FXML private TextField namaKategoriField;
    @FXML private Group popUpHapusKategori;
    @FXML private Label deleteText;
    @FXML private Group popUpEditKategori;
    @FXML private TextField namaKategoriEditField;
    
    
    ArrayList<Kategori> allKategori = DBKategoriHelper.getAllKategori();
    Kategori selectedKategori = null;
    public static ArrayList<Kursus> filteredKursus = null;
    User usernameIsLogin = LoginController.usernameIsLogin;
    
    @FXML
    void initialize() {
        usernameLabel.setText(usernameIsLogin.getUsername());
        namaLabel.setText(usernameIsLogin.getNama());
        
        tampilListKategori();
    }
    
    void tampilListKategori() {
        listKategori.getChildren().clear();
        
        Image deleteImage = new Image(getClass().getResourceAsStream("/com/bootcamp/projectpbo/images/delete.png"), 35, 35, false, false);
        Image editImage = new Image(getClass().getResourceAsStream("/com/bootcamp/projectpbo/images/edit.png"), 35, 35, false, false); 
        
        int size = allKategori.size();
        int loop = (size + 3) / 4;
        int index = 0;
        
        for (int i = 0; i < loop; i++) {
            HBox list = new HBox();
            list.setSpacing(20);
            list.setPrefHeight(200);
            list.setAlignment(Pos.CENTER);
            
            for (int j = 0; j < 4; j++) {
                if (index > size - 1) break;
                Kategori kategoriTemp = allKategori.get(index);
                        
                Label label = new Label(kategoriTemp.getNama());
                label.setLayoutX(13);
                label.setPrefWidth(200);
                label.setPrefHeight(200);
                label.setWrapText(true);
                label.setAlignment(Pos.CENTER);
                label.setTextAlignment(TextAlignment.CENTER);
                label.setTextFill(Color.WHITE);
                label.setStyle("-fx-font-size: 20px; -fx-font-family: HelveticaCE; -fx-font-weight: bold;");        
                
                AnchorPane btn = new AnchorPane(label);
                
                btn.setPrefWidth(225);
                btn.setPrefHeight(200);
                btn.setCursor(Cursor.HAND);
                btn.setStyle("-fx-background-color:  #2d3250; -fx-background-radius:  25;");        
                
                ImageView delete = new ImageView(deleteImage);
                delete.setLayoutX(175);
                delete.setLayoutY(13);

                btn.setOnMouseClicked(event -> {
                    try {
                        viewKursus(kategoriTemp);
                    } catch (IOException ex) {
                        Logger.getLogger(AdminKategoriController.class.getName()).log(Level.SEVERE, null, ex);
                    }
                });
                
                delete.setCursor(Cursor.HAND);
                delete.setOnMouseClicked (event -> {
                    event.consume();
                    
                    deleteKategori(kategoriTemp);
                });
                
                ImageView edit = new ImageView(editImage);
                edit.setLayoutX(15);
                edit.setLayoutY(13);
                
                edit.setCursor(Cursor.HAND);
                edit.setOnMouseClicked (event -> {
                    event.consume();
                    
                    editKategori(kategoriTemp);
                });
                
                btn.getChildren().add(delete);
                btn.getChildren().add(edit);
                
                list.getChildren().add(btn);
                index++;
            }
            listKategori.getChildren().add(list);
        }
    }
    
    @FXML
    void onTambahButtonClick(ActionEvent event) {
        popUpTambahKategori.setVisible(true);
    }
    
    @FXML
    void onTambahClick(ActionEvent event) {
        DBKategoriHelper.createKategori(namaKategoriField.getText());
        namaKategoriField.clear();
        
        allKategori = DBKategoriHelper.getAllKategori();
        tampilListKategori();
        popUpTambahKategori.setVisible(false);
    }
    
    @FXML
    void onBatalClick(ActionEvent event) {
        namaKategoriField.clear();
        popUpTambahKategori.setVisible(false);
    }
    
    void viewKursus(Kategori kategori) throws IOException {
        filteredKursus = DBKursusHelper.getKususFromKategori(kategori.getId_kategori());
        App.setRoot("admin/adminKursusPage");
    }
    
    void deleteKategori(Kategori kategori) {
        selectedKategori = kategori;
        popUpHapusKategori.setVisible(true);
        deleteText.setText("Apakah anda yakin ingin menghapus kategori " + kategori.getNama() + "? Perhatikan lagi! dengan meng-klik 'Ya' anda akan menghapus kategori beserta kelas yang ada didalamnya!");
    }
    
    @FXML
    void onDeleteConfirm(ActionEvent event) {
        DBKategoriHelper.deleteKategori(selectedKategori.getId_kategori());
        
        allKategori = DBKategoriHelper.getAllKategori();
        tampilListKategori();
        popUpHapusKategori.setVisible(false);
        selectedKategori = null;
    }
    
    @FXML
    void onDeleteCancel(ActionEvent event) {
        selectedKategori = null;
        popUpHapusKategori.setVisible(false);
    }
    
    void editKategori(Kategori kategori) {
        namaKategoriEditField.setText(kategori.getNama());
        
        selectedKategori = kategori;
        popUpEditKategori.setVisible(true);
    }

    @FXML
    void onEditConfirm(ActionEvent event) {
        DBKategoriHelper.updateKategori(selectedKategori.getId_kategori(), namaKategoriEditField.getText());
        
        allKategori = DBKategoriHelper.getAllKategori();
        tampilListKategori();
        popUpEditKategori.setVisible(false);
        namaKategoriEditField.clear();
        selectedKategori = null;
    }
    
    @FXML
    void onEditCancel(ActionEvent event) {
        namaKategoriEditField.clear();
        popUpEditKategori.setVisible(false);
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
