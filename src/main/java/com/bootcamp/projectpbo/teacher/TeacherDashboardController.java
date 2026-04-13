package com.bootcamp.projectpbo.teacher;

import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBKursusHelper;
import com.bootcamp.projectpbo.database.DBPendaftaranHelper;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Kursus;
import com.bootcamp.projectpbo.database.data.Pendaftaran;
import com.bootcamp.projectpbo.database.data.Teacher;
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

public class TeacherDashboardController implements Initializable {

    @FXML private VBox jadwalMendatang;
    @FXML private Label kursusPopuler;
    @FXML private Label totalKursus;
    @FXML private Label totalStudent;
    
    User userInLogin = LoginController.usernameIsLogin;
    ArrayList<Pendaftaran> allJadwal = DBPendaftaranHelper.getDataPendaftaranFromTeacher(userInLogin.getUsername());
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Teacher teacherInLogin = DBUserHelper.getTeacherFromUsername(userInLogin.getUsername());
        totalKursus.setText(teacherInLogin.getJumlahKursus());
        totalStudent.setText(DBPendaftaranHelper.totalStudentOnTeacher(teacherInLogin.getUsername()));
        
        Kursus kursusTerpopuler = DBKursusHelper.getKursusPopulerInTeacher(teacherInLogin.getUsername());
        kursusPopuler.setText(kursusTerpopuler.getNama());
        
        jadwalMendatang.getChildren().clear();
        for (int i = 0; i < 3; i++) {
            if (i > allJadwal.size() - 1) break;
            Pendaftaran jadwal = allJadwal.get(i);
            Label labelJadwal = new Label(jadwal.getJadwal());
            Label student = new Label(jadwal.getNamaStudent());
            Label kursus = new Label(jadwal.getNamaKursus());
            Label status = new Label((jadwal.getStatus().equals("1")) ? "Aktif" : "Selesai");
            
            Label[] label = {labelJadwal, kursus, student, status};
            label[0].setPrefWidth(250);
            label[1].setPrefWidth(200);
            label[2].setPrefWidth(200);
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
            list.setPrefWidth(900);
            list.setPrefHeight(100);
            list.setAlignment(Pos.CENTER);
            list.setStyle("-fx-border-color: #4a4a60; -fx-border-width: 0 0 1 0;");
            
            list.getChildren().addAll(label[0], label[1], label[2], label[3]);
            jadwalMendatang.getChildren().add(list);
        }
        
    }

}
