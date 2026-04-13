package com.bootcamp.projectpbo.admin;

import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBKursusHelper;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Kursus;
import com.bootcamp.projectpbo.database.data.User;

import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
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

public class AdminKursusController {

    @FXML private Label dashboardButton;
    @FXML private Label kelolaAnggotaButton;
    @FXML private Label kelolaKategoriButton;
    @FXML private Label kelolaKursusButton;
    @FXML private Label kelolaPengajarButton;
    @FXML private VBox listAllKursus;
    @FXML private Button logoutButton;
    @FXML private Label namaLabel;
    @FXML private TextField searchField;
    @FXML private Button tambahKursusButton;
    @FXML private Label usernameLabel;
    @FXML private Group popUpDelete;
    @FXML private Label deleteText;
    
    ArrayList<Kursus> allKursus = DBKursusHelper.getAllKursus();
    public static Kursus deletedKursus = null;
    ArrayList<Kursus> filteredKursus = AdminKategoriController.filteredKursus;
    User usernameIsLogin = LoginController.usernameIsLogin;
    
    public static Label deleteTextStatic;
    public static Group popUpDeleteStatic;
    
    @FXML
    void initialize() {
        deleteTextStatic = deleteText;
        popUpDeleteStatic = popUpDelete;
        
        usernameLabel.setText(usernameIsLogin.getNama());
        namaLabel.setText(usernameIsLogin.getNama());
        
        tampilListKursus();
    }
    
    void tampilListKursus() {
        if (filteredKursus != null) {
            allKursus = filteredKursus;
        }

        int size = allKursus.size();
        int loop = (size + 2) / 3;
        int index = 0;
        
        listAllKursus.getChildren().clear();
        
        for (int i = 0; i < loop; i++) {
            HBox list = new HBox();
            list.setSpacing(10);
            list.setPrefWidth(970);
            try {
                for (int j = 0; j < 3; j++) {
                    if (index > allKursus.size() - 1) break;
                    Kursus kursus = allKursus.get(index);
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/bootcamp/projectpbo/admin/kursusItem.fxml"));

                    AnchorPane kursusItem = loader.load();

                    AdminKursusItemController itemController = loader.getController();
                    itemController.setProperty(kursus);

                    list.getChildren().add(kursusItem);
                    index++;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        
            listAllKursus.getChildren().add(list);
            filteredKursus = null;
        }
    }
    
    @FXML
    void onTambahKursusButtonClick(ActionEvent event) throws IOException {
        AdminKursusItemController.selectedKursus = null;
        App.setRoot("admin/adminFormKursusPage");
    }
    
    @FXML
    void onCariButtonClick(ActionEvent event) {
        String key = searchField.getText();
        allKursus = DBKursusHelper.getSearchKursus(key);
        
        tampilListKursus();
    }
    
    public static void deleteKursus(Kursus kursus) {
        deletedKursus = kursus;
        deleteTextStatic.setText("Apakah anda yakin ingin menghapus kursus yang bernama " + kursus.getNama() + " di kategori " + kursus.getNamaKategori() + "?");
        popUpDeleteStatic.setVisible(true);
    }
    
    @FXML
    void onDeleteConfirm(ActionEvent event) {
        DBKursusHelper.deleteKursus(deletedKursus.getId());
        popUpDelete.setVisible(false);
        
        allKursus = DBKursusHelper.getAllKursus();
        tampilListKursus();
    }
    
    @FXML
    void onDeleteCancel(ActionEvent event) {
        deletedKursus = null;
        popUpDelete.setVisible(false);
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
