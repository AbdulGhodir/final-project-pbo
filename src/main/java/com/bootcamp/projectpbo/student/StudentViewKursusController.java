package com.bootcamp.projectpbo.student;

import com.bootcamp.projectpbo.auth.LoginController;
import com.bootcamp.projectpbo.database.DBPendaftaranHelper;
import com.bootcamp.projectpbo.database.DBUserHelper;
import com.bootcamp.projectpbo.database.data.Kursus;
import com.bootcamp.projectpbo.database.data.Pendaftaran;
import com.bootcamp.projectpbo.database.data.Student;
import com.bootcamp.projectpbo.database.data.User;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class StudentViewKursusController implements Initializable {

    @FXML private Pane benefit;
    @FXML private Label deskripsiText;
    @FXML private Label hargaText;
    @FXML private VBox jadwal;
    @FXML private Label namaKursusText;
    @FXML private Label statusDaftar;
    @FXML private Label teacherText;
    @FXML private Label jadwalText;

    User userIsLogin = LoginController.usernameIsLogin;
    Student studentIsLogin = DBUserHelper.getStudentFromUsername(userIsLogin.getUsername());
    
    Kursus selectedKursus = KursusItemController.selectedKursus;
    boolean isRegistered = KursusItemController.statusKursus;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        tampilDetailKursus();
    }
    
    void tampilDetailKursus() {
        ArrayList<Pendaftaran> allJadwal = DBPendaftaranHelper.getDataPendaftaranFromStudent(studentIsLogin.getUsername());
        
        namaKursusText.setText(selectedKursus.getNama());
        teacherText.setText(selectedKursus.getNamaTeacher());
        deskripsiText.setText(selectedKursus.getDeskripsi());
        int harga = Integer.parseInt(selectedKursus.getHarga());
        String formatedHarga = String.format("%,d", harga);
        hargaText.setText("Rp " + formatedHarga);
                
        if (isRegistered) {
            statusDaftar.setText("Terdaftar");
            statusDaftar.setTextFill(Color.GREEN);
            
            Pendaftaran jadwalKursus = null;
            for (Pendaftaran jadwal: allJadwal) {
                if (jadwal.getId_kursus().equals(selectedKursus.getId())) {
                    jadwalKursus = jadwal;
                    break;
                }
            }

            jadwalText.setText(jadwalKursus.getJadwal());
            jadwal.setVisible(true);
            benefit.setVisible(false);
        } else {
            statusDaftar.setText("Belum Terdaftar");
            statusDaftar.setTextFill(Color.RED);
            jadwal.setVisible(false);
            benefit.setVisible(true);
        }
    }
    
    @FXML
    void onDaftarKursusButtonClick(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Konfirmasi Pendaftaran");
        alert.setHeaderText(null);
        alert.setContentText("Apakah Anda yakin ingin mendaftar kursus '" + selectedKursus.getNama() + "' dengan biaya pendaftaran sebesar Rp " + selectedKursus.getHarga() + "?");

        ButtonType confirmButton = new ButtonType("Ya");
        ButtonType cancelButton = new ButtonType("Tidak");

        alert.getButtonTypes().setAll(confirmButton, cancelButton);

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == confirmButton) {
            List<String> pilihanHari = List.of("Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Minggu");

            ChoiceDialog<String> dialog = new ChoiceDialog<>(pilihanHari.get(0), pilihanHari);
            dialog.setTitle("Atur Hari Pertemuan");
            dialog.setHeaderText(null);

            Optional<String> hasilHari = dialog.showAndWait();

            if (hasilHari.isPresent()) {
                String hariTerpilih = hasilHari.get();
                
                List<String> pilihanWaktu = List.of("00.00", "00.30", "01.00", "01.30", "02.00", "02.30", 
                                                    "03.00", "03.30", "04.00", "04.30", "05.00", "05.30", 
                                                    "06.00", "06.30", "07.00", "07.30", "08.00", "08.30", 
                                                    "09.00", "09.30", "10.00", "10.30", "11.00", "11.30", 
                                                    "12.00", "12.30", "13.00", "13.30", "14.00", "14.30", 
                                                    "15.00", "15.30", "16.00", "16.30", "17.00", "17.30", 
                                                    "18.00", "18.30", "19.00", "19.30", "20.00", "20.30", 
                                                    "21.00", "21.30", "22.00", "22.30", "23.00", "23.30"
                                                );
                
                dialog = new ChoiceDialog<>(pilihanWaktu.get(0), pilihanWaktu);
                dialog.setTitle("Atur Waktu Pertemuan");
                dialog.setHeaderText(null);
                
                Optional<String> hasilWaktu = dialog.showAndWait();
                
                if (hasilWaktu.isPresent()) {
                    String waktuTerpilih = hasilWaktu.get();
                    
                    String jadwalFix = hariTerpilih + ", pukul " + waktuTerpilih;
                    DBPendaftaranHelper.createPendaftaran(studentIsLogin.getUsername(), selectedKursus.getId(), jadwalFix);
                    isRegistered = true;

                    Alert notif = new Alert(Alert.AlertType.INFORMATION);
                    notif.setTitle("Pendaftaran Berhasil");
                    notif.setHeaderText(null);
                    notif.setContentText("Anda berhasil mendaftar di kursus " + selectedKursus.getNama());
                    notif.showAndWait();

                    tampilDetailKursus();
                }
            }
        }
    }
}