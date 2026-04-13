package com.bootcamp.projectpbo.student;

import com.bootcamp.projectpbo.teacher.*;
import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.data.User;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;

public class SideBarStudentController implements Initializable {

    @FXML private BorderPane container;
    @FXML private Label namaLabel;
    @FXML private Label usernameLabel;
    @FXML private Button berandaButton;
    @FXML private Button semuaKelasButton;
    @FXML private Button kelasSayaButton;
    @FXML private Button jadwalButton;
    
    public static BorderPane staticContainer;
    
    User usernameIsLogin = LoginController.usernameIsLogin;
    private final String styleDefault = "-fx-background-color: transparent; -fx-alignment: CENTER_LEFT; -fx-background-radius: 10; -fx-text-fill: #ffffff;";
    private final String styleActive = "-fx-background-color: #f9b17a; -fx-alignment: CENTER_LEFT; -fx-background-radius: 10; -fx-text-fill: #2d3250;";
   
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        staticContainer = container;
        
        namaLabel.setText(usernameIsLogin.getNama());
        usernameLabel.setText(usernameIsLogin.getUsername());
        
        openPage("student/dashboardPage");
    }
    
    public static void openPage(String fxml) {
        try {
            Parent page = App.loadFXML(fxml);
            
            if (staticContainer != null) {
                staticContainer.setCenter(page);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    void setActiveButton(Button selectedButton) {
        Button[] allButton = {berandaButton, semuaKelasButton, kelasSayaButton, jadwalButton};
        
        for (Button btn : allButton) {
            btn.setStyle(styleDefault);
        }
        
        selectedButton.setStyle(styleActive);
    }
    
    void setActiveButton() {
        Button[] allButton = {berandaButton, semuaKelasButton, kelasSayaButton, jadwalButton};
        
        for (Button btn : allButton) {
            btn.setStyle(styleDefault);
        }        
    }

    @FXML
    void onBerandaClick(ActionEvent event) throws IOException {
        setActiveButton(berandaButton);
        openPage("student/dashboardPage");
    }

    @FXML
    void onSemuaKelasClick(ActionEvent event) throws IOException {
        setActiveButton(semuaKelasButton);
        openPage("student/semuaKelasPage");
    }

    @FXML
    void onKelasSayaClick(ActionEvent event) throws IOException {
        setActiveButton(kelasSayaButton);
        openPage("student/kelasSayaPage");
    }

    @FXML
    void onJadwalClick(ActionEvent event) throws IOException {
        setActiveButton(jadwalButton);
        openPage("student/schedulePage");
    }

    @FXML
    void onProfileClick(MouseEvent event) throws IOException {
        setActiveButton();
        openPage("student/profilePage");
        
    }
    
    @FXML
    void onLogoutButtonClick(ActionEvent event) throws IOException {
        usernameIsLogin = null;
        App.setRoot("auth/LoginPage");
    }
}