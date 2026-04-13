package com.bootcamp.projectpbo.admin;

import com.bootcamp.projectpbo.App;
import com.bootcamp.projectpbo.database.DBKursusHelper;
import com.bootcamp.projectpbo.database.data.Kursus;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class AdminKursusItemController {

    @FXML private Label harga;
    @FXML private Label kategori;
    @FXML private Label namaKursus;
    @FXML private Label pengajar;
    @FXML private Button viewButton;
    @FXML private Button deleteButton;
    @FXML private Button editButton;
    
    public static Kursus selectedKursus;
    
    public void setProperty(Kursus kursus) {
        namaKursus.setText(kursus.getNama());
        kategori.setText(kursus.getNamaKategori());
        pengajar.setText(kursus.getNamaTeacher());
        harga.setText(kursus.getHarga());
        
        String total = harga.getText();
        int nilai = Integer.parseInt(total);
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
        
        harga.setText("Rp " + total);
        
        viewButton.setOnAction(event -> {
            try {
                openViewPage(kursus);
            } catch (IOException ex) {
                Logger.getLogger(AdminKursusItemController.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
        
        deleteButton.setOnAction(event -> {
            AdminKursusController.deleteKursus(kursus);
        });
        
        editButton.setOnAction(event -> {
            try {
                openEditPage(kursus);
            } catch (IOException ex) {
                Logger.getLogger(AdminKursusItemController.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
    }
    
    void openViewPage(Kursus kursus) throws IOException {
        selectedKursus = kursus;
        App.setRoot("admin/adminViewKursusPage");
    }
    
    void openEditPage(Kursus kursus) throws IOException {
        selectedKursus = kursus;
        App.setRoot("admin/adminFormKursusPage");
    }

}