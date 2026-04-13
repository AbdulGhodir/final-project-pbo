package com.bootcamp.projectpbo.student;

import com.bootcamp.projectpbo.database.data.Kursus;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

public class KursusItemController {

    @FXML private Button daftarButton;
    @FXML private Label deskripsi;
    @FXML private Label harga;
    @FXML private Label kategori;
    @FXML private Label namaKursus;
    @FXML private Label pengajar;
    
    public static Kursus selectedKursus;
    public static boolean statusKursus;
    
    public void setProperty(Kursus kursus, boolean registered) {
        statusKursus = registered;
        namaKursus.setText(kursus.getNama());
        kategori.setText(kursus.getNamaKategori());
        pengajar.setText(kursus.getNamaTeacher());
        deskripsi.setText(kursus.getDeskripsi());
        
        if (registered) {
            daftarButton.setText("Lihat Kursus");
            daftarButton.setStyle("-fx-background-color: GREEN; -fx-text-fill: white; -fx-background-radius: 5; -fx-cursor: hand;");
            
            harga.setText("Terdaftar");
            harga.setTextFill(Color.GREEN);
            
        } else {
            harga.setText("Rp " + kursus.getHarga());
        }
        
        daftarButton.setOnAction(event -> {
            try {
                viewKursus(kursus, registered);
            } catch (IOException ex) {
                Logger.getLogger(KursusItemController.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
    }
    
    void viewKursus(Kursus kursus, boolean registered) throws IOException {
        selectedKursus = kursus;
        statusKursus = registered;
        SideBarStudentController.openPage("student/viewKursusPage");
    }

}