package com.bootcamp.projectpbo.student;

import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBKursusHelper;
import com.bootcamp.projectpbo.database.DBPendaftaranHelper;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Kursus;
import com.bootcamp.projectpbo.database.data.Pendaftaran;
import com.bootcamp.projectpbo.database.data.Student;
import com.bootcamp.projectpbo.database.data.User;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

public class StudentDashboardController implements Initializable {

    @FXML private Label jadwalKelasTerdekat;
    @FXML private Label namaKelasTerdekat;
    @FXML private Label totalInvestasi;
    @FXML private Label totalKursus;
    @FXML private Label welcomeText;
    @FXML private VBox listJadwalTerdekat;

    User userIsLogin = LoginController.usernameIsLogin;
    Student studentIsLogin = DBUserHelper.getStudentFromUsername(userIsLogin.getUsername());
    ArrayList<Pendaftaran> allSchedule = DBPendaftaranHelper.getDataPendaftaranFromStudent(studentIsLogin.getUsername());
    Pendaftaran jadwalTerdekat;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        if (!allSchedule.isEmpty()) {
            jadwalTerdekat = allSchedule.get(0);
            welcomeText.setText("Halo, " + studentIsLogin.getNama());
            totalKursus.setText(studentIsLogin.getJumlahKursus());

            int nilai = 0;

            for (Pendaftaran jadwal : allSchedule) {
                Kursus kursus = DBKursusHelper.getKursusFromId(jadwal.getId_kursus());
                nilai += Integer.parseInt(kursus.getHarga());
            }

            String total;
            try {
                if (nilai >= 1_000_000) {
                    double hasil = (double) nilai / 1_000_000;
                    if (hasil % 1 == 0) {
                        total = (long) hasil + " Juta";
                    } else {
                        total = String.format("%.1f Juta", hasil);
                    }
                } else if (nilai >= 1_000) {
                    long hasil = nilai / 1_000;
                    total = hasil + " Ribu";
                } else if (nilai == 0) {
                    total = "Gratis";
                } else {
                    total = String.valueOf(nilai);
                }
            } catch (NumberFormatException e) {
                total = "Rp -";
            }

            totalInvestasi.setText(total);

            listJadwalTerdekat.getChildren().clear();
            HBox header = new HBox();
            header.setPrefWidth(970);
            header.setPrefHeight(60);
            header.setAlignment(Pos.CENTER);
            header.setStyle("-fx-border-color: #4a4a60; -fx-border-width: 0 0 1 0;");
            Label headerNama = new Label("Nama Kursus");
            headerNama.setPrefWidth(485);
            headerNama.setWrapText(true);
            headerNama.setTextAlignment(TextAlignment.CENTER);
            headerNama.setAlignment(Pos.CENTER);
            headerNama.setTextFill(Color.WHITE);
            headerNama.setStyle("-fx-font-size: 18px; -fx-font-family: HelveticaCE; -fx-font-weight: bold;");

            Label headerJadwal = new Label("Jadwal");
            headerJadwal.setPrefWidth(485);
            headerJadwal.setWrapText(true);
            headerJadwal.setTextAlignment(TextAlignment.CENTER);
            headerJadwal.setAlignment(Pos.CENTER);
            headerJadwal.setTextFill(Color.WHITE);
            headerJadwal.setStyle("-fx-font-size: 18px; -fx-font-family: HelveticaCE; -fx-font-weight: bold;");


            header.getChildren().addAll(headerNama, headerJadwal);
            listJadwalTerdekat.getChildren().add(header);

            for (int i = 0; i < 3; i++) {
                if (i > allSchedule.size() - 1) break;
                Pendaftaran jadwal = allSchedule.get(i);
                Label labelJadwal = new Label(jadwal.getJadwal());
                Label kursus = new Label(jadwal.getNamaKursus());

                Label[] label = {kursus, labelJadwal};

                for (int j = 0; j < 2; j++) {
                    label[j].setPrefWidth(485);
                    label[j].setWrapText(true);
                    label[j].setTextAlignment(TextAlignment.CENTER);
                    label[j].setAlignment(Pos.CENTER);
                    label[j].setTextFill(Color.WHITE);
                    label[j].setStyle("-fx-font-size: 18px; -fx-font-family: HelveticaCE; -fx-font-weight: bold;");
                }

                HBox list = new HBox();
                list.setPrefWidth(970);
                list.setPrefHeight(60);
                list.setAlignment(Pos.CENTER);
                list.setStyle("-fx-border-color: #4a4a60; -fx-border-width: 0 0 1 0;");

                list.getChildren().addAll(label[0], label[1]);
                listJadwalTerdekat.getChildren().add(list);
            }

            namaKelasTerdekat.setText(jadwalTerdekat.getNamaKursus());
            jadwalKelasTerdekat.setText(jadwalTerdekat.getJadwal());
        }
        
    }
    
    @FXML
    void onLihatDetailButton(ActionEvent event) {
        Kursus kursus = DBKursusHelper.getKursusFromId(jadwalTerdekat.getId_kursus());
        KursusItemController.selectedKursus = kursus;
        KursusItemController.statusKursus = true;
        
        SideBarStudentController.openPage("student/viewKursusPage");
    }
    
}