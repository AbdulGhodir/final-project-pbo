package com.bootcamp.projectpbo.teacher;

import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBKursusHelper;
import com.bootcamp.projectpbo.database.data.Kursus;
import com.bootcamp.projectpbo.database.data.User;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TeacherClassController implements Initializable {

    @FXML private VBox listKursus;

    User userIsLogin = LoginController.usernameIsLogin;
    ArrayList<Kursus> allKursus = DBKursusHelper.getKususFromTeacher(userIsLogin.getUsername());
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        int size = allKursus.size();
        int loop = (size + 2) / 3;
        int index = 0;
        
        listKursus.getChildren().clear();
        for (int i = 0; i < loop; i++) {
            HBox list = new HBox();
            list.setSpacing(20);
            list.setPrefWidth(930);
            list.setPrefWidth(200);

            for (int j = 0; j < 3; j++) {
                if (index > allKursus.size() - 1) break;
                Kursus kursus = allKursus.get(index);
                Label nama = new Label(kursus.getNama());
                nama.setPrefWidth(250);
                nama.setWrapText(true);
                nama.setStyle("-fx-text-fill: #fff; -fx-font-size: 20px; -fx-font-family: HelveticaCE; -fx-font-weight: bold;");
                
                
                Label kategori = new Label(kursus.getNamaKategori());
                kategori.setStyle("-fx-text-fill: #000; -fx-font-size: 15px; -fx-font-family: HelveticaCE; -fx-font-weight: bold; -fx-background-color: #f9b17a; -fx-background-radius: 5; -fx-text-fill: #000; -fx-padding: 5 10 5 10;");
                
                
                Label deskripsi = new Label(kursus.getDeskripsi());
                deskripsi.setPrefWidth(250);
                deskripsi.setPrefHeight(40);
                deskripsi.setWrapText(true);
                deskripsi.setAlignment(Pos.TOP_LEFT);
                deskripsi.setStyle("-fx-text-fill: #b9b9b9; -fx-font-size: 10px; -fx-font-family: Helvetica;");
                
                VBox vbox = new VBox();
                vbox.setLayoutX(20);
                vbox.setLayoutY(25);
                vbox.setSpacing(20);
                vbox.getChildren().addAll(kategori, nama, deskripsi);

                AnchorPane pane = new AnchorPane();
                pane.getChildren().add(vbox);
                pane.setPrefWidth(300);
                pane.setPrefHeight(200);
                pane.setStyle("-fx-background-color: #2d3250; -fx-background-radius: 20;");
    
                list.getChildren().add(pane);
                index++;
            }
            
            listKursus.getChildren().add(list);
        }
    }

}