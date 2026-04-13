package com.bootcamp.projectpbo.student;

import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBPendaftaranHelper;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Pendaftaran;
import com.bootcamp.projectpbo.database.data.Student;
import com.bootcamp.projectpbo.database.data.User;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class StudentScheduleController implements Initializable {

    @FXML private VBox listAllJadwal;
    
    User userIsLogin = LoginController.usernameIsLogin;
    Student studentIsLogin = DBUserHelper.getStudentFromUsername(userIsLogin.getUsername());
    
    ArrayList<Pendaftaran> allJadwal = DBPendaftaranHelper.getDataPendaftaranFromStudent(studentIsLogin.getUsername());

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listAllJadwal.getChildren().clear();
        
        for (Pendaftaran jadwal : allJadwal) {
            String jadwalAsli = jadwal.getJadwal();
            String[] parts = jadwalAsli.split(", ");
            
            Label hari = new Label(parts[0]);
            Label jam = new Label(parts[1]);
            Label kursus = new Label(jadwal.getNamaKursus());
            Label status = new Label((jadwal.getStatus().equals("1")) ? "Aktif" : "Selesai");
            
            Label[] label = {hari, jam, kursus, status};
            label[0].setPrefWidth(200);
            label[1].setPrefWidth(200);
            label[2].setPrefWidth(250);
            label[3].setPrefWidth(150);
            
            for (int j = 0; j < 4; j++) {
                label[j].setWrapText(true);
                label[j].setTextAlignment(TextAlignment.CENTER);
                label[j].setAlignment(Pos.CENTER);
                label[j].setTextFill(Color.WHITE);
                label[j].setStyle("-fx-font-size: 16px; -fx-font-family: HelveticaCE; -fx-font-weight: bold;");
            }
            
            HBox list = new HBox();
            list.setSpacing(5);
            list.setPrefWidth(890);
            list.setPrefHeight(70);
            list.setAlignment(Pos.CENTER);
            list.setStyle("-fx-border-color: #4a4a60; -fx-border-width: 0 0 1 0;");
            
            list.getChildren().addAll(label[0], label[1], label[2], label[3]);
            listAllJadwal.getChildren().add(list);
        }
    }

}