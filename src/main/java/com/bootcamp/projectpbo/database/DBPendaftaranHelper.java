package com.bootcamp.projectpbo.database;

import com.bootcamp.projectpbo.database.data.Pendaftaran;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DBPendaftaranHelper {
    public static void createPendaftaran(String username, String id_kursus, String jadwal) {
        String query = "INSERT INTO pendaftaran (username, id_kursus, jadwal) VALUES (?, ?, ?)";
        Connection conn = DatabaseConnection.getConnection();

        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, username);
            perintah.setString(2, id_kursus);
            perintah.setString(3, jadwal);

            perintah.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static ArrayList getDataPendaftaranFromTeacher(String usernameTeacher) {
        String query = "SELECT u.username, u.nama AS nama_murid, k.id AS id_kursus, k.nama AS nama_kursus, kt.id AS id_kategori, kt.nama_kategori, up.nama AS nama_pengajar, p.jadwal, p.status " +
                       "FROM pendaftaran p JOIN kursus k ON p.id_kursus = k.id JOIN kategori kt ON k.id_kategori = kt.id JOIN user u ON p.username = u.username JOIN user up ON up.username = k.username_teacher WHERE k.username_teacher = ?" +
                       "ORDER BY CASE WHEN p.jadwal LIKE 'Senin%' THEN 1 WHEN p.jadwal LIKE 'Selasa%' THEN 2 WHEN p.jadwal LIKE 'Rabu%' THEN 3 WHEN p.jadwal LIKE 'Kamis%' THEN 4 WHEN p.jadwal LIKE 'Jumat%' THEN 5 " +
                       "WHEN p.jadwal LIKE 'Sabtu%' THEN 6 WHEN p.jadwal LIKE 'Minggu%' THEN 7 ELSE 8 END ASC, STR_TO_DATE(SUBSTRING_INDEX(p.jadwal, ' ', -1), '%H:%i') ASC";
        Connection conn = DatabaseConnection.getConnection();
        
        ArrayList data = new ArrayList<>();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, usernameTeacher);
            ResultSet dataRaw = perintah.executeQuery();
            
            while (dataRaw.next()) {
                String usernameStudent = dataRaw.getString("username");
                String namaStudent = dataRaw.getString("nama_murid");
                String id_kursus = dataRaw.getString("id_kursus");
                String namaKursus = dataRaw.getString("nama_kursus");
                String id_kategori = dataRaw.getString("id_kategori");
                String kategoriKursus = dataRaw.getString("nama_kategori");
                String namaTeacher = dataRaw.getString("nama_pengajar");
                String jadwal = dataRaw.getString("jadwal");
                String status = dataRaw.getString("status");

                Pendaftaran list = new Pendaftaran(usernameStudent, namaStudent, id_kursus, namaKursus, id_kategori, kategoriKursus, usernameTeacher, namaTeacher, jadwal, status);
                data.add(list);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return data;
    }
    
    public static ArrayList getDataPendaftaranFromStudent(String usernameStudent) {
        String query = "SELECT u.nama AS nama_murid, k.id AS id_kursus, k.nama AS nama_kursus, kt.id AS id_kategori, kt.nama_kategori, up.username AS username_pengajar, up.nama AS nama_pengajar, p.jadwal, p.status " +
                       "FROM pendaftaran p JOIN kursus k ON p.id_kursus = k.id JOIN kategori kt ON k.id_kategori = kt.id JOIN user u ON p.username = u.username JOIN user up ON up.username = k.username_teacher WHERE p.username = ?" +
                       "ORDER BY CASE WHEN p.jadwal LIKE 'Senin%' THEN 1 WHEN p.jadwal LIKE 'Selasa%' THEN 2 WHEN p.jadwal LIKE 'Rabu%' THEN 3 WHEN p.jadwal LIKE 'Kamis%' THEN 4 WHEN p.jadwal LIKE 'Jumat%' THEN 5 " +
                       "WHEN p.jadwal LIKE 'Sabtu%' THEN 6 WHEN p.jadwal LIKE 'Minggu%' THEN 7 ELSE 8 END ASC, STR_TO_DATE(SUBSTRING_INDEX(p.jadwal, ' ', -1), '%H:%i') ASC";
        Connection conn = DatabaseConnection.getConnection();
        
        ArrayList data = new ArrayList<>();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, usernameStudent);
            ResultSet dataRaw = perintah.executeQuery();
            
            while (dataRaw.next()) {
                String namaStudent = dataRaw.getString("nama_murid");
                String id_kursus = dataRaw.getString("id_kursus");
                String namaKursus = dataRaw.getString("nama_kursus");
                String id_kategori = dataRaw.getString("id_kategori");
                String kategoriKursus = dataRaw.getString("nama_kategori");
                String usernameTeacher = dataRaw.getString("username_pengajar");
                String namaTeacher = dataRaw.getString("nama_pengajar");
                String jadwal = dataRaw.getString("jadwal");
                String status = dataRaw.getString("status");

                Pendaftaran list = new Pendaftaran(usernameStudent, namaStudent, id_kursus, namaKursus, id_kategori, kategoriKursus, usernameTeacher, namaTeacher, jadwal, status);
                data.add(list);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return data;
    }
    
    public static String totalStudentOnTeacher(String username) {
        String query = "SELECT COUNT(DISTINCT p.username) AS total_murid FROM pendaftaran p JOIN kursus k ON p.id_kursus = k.id WHERE k.username_teacher = ?;";
        
        Connection conn = DatabaseConnection.getConnection();

        String total = "0";
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, username);
            ResultSet dataRaw = perintah.executeQuery();
            
            if (dataRaw.next()) {
                total = dataRaw.getString("total_murid");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return total;
    }
}
