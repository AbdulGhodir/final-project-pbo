package com.bootcamp.projectpbo.teacher;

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
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

public class SideBarTeacherController implements Initializable {

    @FXML private BorderPane container;
    @FXML private Label namaLabel;
    @FXML private Label usernameLabel;
    @FXML private Button berandaButton;
    @FXML private Button kelasButton;
    @FXML private Button muridButton;
    @FXML private Button jadwalButton;
    
    User usernameIsLogin = LoginController.usernameIsLogin;
    private final String styleDefault = "-fx-background-color: transparent; -fx-alignment: CENTER_LEFT; -fx-background-radius: 10; -fx-text-fill: #ffffff;";
    private final String styleActive = "-fx-background-color: #f9b17a; -fx-alignment: CENTER_LEFT; -fx-background-radius: 10; -fx-text-fill: #2d3250;";
   
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        namaLabel.setText(usernameIsLogin.getNama());
        usernameLabel.setText(usernameIsLogin.getUsername());
        
        try {
            openPage("teacher/teacherDashboardPage");
        } catch (IOException ex) {
            Logger.getLogger(SideBarTeacherController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    void openPage(String fxml) throws IOException {
        Parent page = App.loadFXML(fxml);
        
        container.setCenter(page);
    }
    
    void setActiveButton(Button selectedButton) {
        Button[] allButton = {berandaButton, kelasButton, muridButton, jadwalButton};
        
        for (Button btn : allButton) {
            btn.setStyle(styleDefault);
        }
        
        selectedButton.setStyle(styleActive);
    }
    
    void setActiveButton() {
        Button[] allButton = {berandaButton, kelasButton, muridButton, jadwalButton};
        
        for (Button btn : allButton) {
            btn.setStyle(styleDefault);
        }        
    }

    @FXML
    void onBerandaClick(ActionEvent event) throws IOException {
        setActiveButton(berandaButton);
        openPage("teacher/teacherDashboardPage");
    }

    @FXML
    void onKelasSayaClick(ActionEvent event) throws IOException {
        setActiveButton(kelasButton);
        openPage("teacher/teacherClassPage");
    }

    @FXML
    void onMuridClick(ActionEvent event) throws IOException {
        setActiveButton(muridButton);
        openPage("teacher/teacherStudentPage");
    }

    @FXML
    void onJadwalClick(ActionEvent event) throws IOException {
        setActiveButton(jadwalButton);
        openPage("teacher/teacherSchedulePage");
    }

    @FXML
    void onProfileClick(MouseEvent event) throws IOException {
        setActiveButton();
        openPage("teacher/teacherProfilePage");
        
    }
    
    @FXML
    void onLogoutButtonClick(ActionEvent event) throws IOException {
        usernameIsLogin = null;
        App.setRoot("auth/LoginPage");
    }
}