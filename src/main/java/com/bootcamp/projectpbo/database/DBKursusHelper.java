package com.bootcamp.projectpbo.database;

import com.bootcamp.projectpbo.database.data.Kursus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DBKursusHelper {
    
    public static void createKursus(String nama, String id_kategori, String username_teacher, String deskripsi, String harga) {
       String query = "INSERT INTO kursus (nama, id_kategori, username_teacher, deskripsi, harga) VALUES (?, ?, ?, ?, ?)";
       Connection conn = DatabaseConnection.getConnection();
       
       try (PreparedStatement perintah = conn.prepareStatement(query)) {
           perintah.setString(1, nama);
           perintah.setString(2, id_kategori);
           perintah.setString(3, username_teacher);
           perintah.setString(4, deskripsi);
           perintah.setString(5, harga);
           
           perintah.executeUpdate();
       } catch (SQLException e) {
           e.printStackTrace();
       }
    }
        
    public static ArrayList<Kursus> getAllKursus() {
        String query = "SELECT kursus.*, kategori.nama_kategori as kategori, user.nama as teacher " +
                       "FROM kursus JOIN kategori ON kursus.id_kategori=kategori.id JOIN user ON kursus.username_teacher=user.username";
        Connection conn = DatabaseConnection.getConnection();
        
        ArrayList data = new ArrayList<>();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            ResultSet dataRaw = perintah.executeQuery();
            
            while (dataRaw.next()) {
                String id = dataRaw.getString("id");
                String nama = dataRaw.getString("nama");
                String id_kategori = dataRaw.getString("id_kategori");
                String namaKategori = dataRaw.getString("kategori");
                String username_teacher = dataRaw.getString("username_teacher");
                String namaTeacher = dataRaw.getString("teacher");
                String deskripsi = dataRaw.getString("deskripsi");
                String harga = dataRaw.getString("harga");

                Kursus kursus = new Kursus(id, nama, id_kategori, namaKategori, username_teacher, namaTeacher, deskripsi, harga);
                data.add(kursus);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return data;
    }
    
    public static Kursus getKursusFromId(String id) {
        String query = "SELECT kursus.*, kategori.nama_kategori, user.nama AS teacher FROM kursus JOIN kategori ON kategori.id = kursus.id_kategori JOIN user ON user.username = kursus.username_teacher WHERE kursus.id = ?";
        Connection conn = DatabaseConnection.getConnection();

        Kursus kursus = null;
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, id);
            ResultSet dataRaw = perintah.executeQuery();
            
            if (dataRaw.next()) {
                String nama = dataRaw.getString("nama");
                String id_kategori = dataRaw.getString("id_kategori");
                String namaKategori = dataRaw.getString("nama_kategori");
                String username_teacher = dataRaw.getString("username_teacher");
                String namaTeacher = dataRaw.getString("teacher");
                String deskripsi = dataRaw.getString("deskripsi");
                String harga = dataRaw.getString("harga");

                kursus = new Kursus(id, nama, id_kategori, namaKategori, username_teacher, namaTeacher, deskripsi, harga);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return kursus;
    }
    
    public static ArrayList<Kursus> getKursusPopoler() {
        String query = "SELECT kursus.nama as nama_kursus, kategori.nama_kategori as kategori, user.nama as teacher, " +
                       "(SELECT COUNT(pendaftaran.id_kursus) FROM pendaftaran WHERE pendaftaran.id_kursus=kursus.id) as jumlah_anggota " +
                       "FROM kursus JOIN kategori ON kursus.id_kategori=kategori.id JOIN user ON kursus.username_teacher=user.username " +
                       "ORDER BY jumlah_anggota DESC LIMIT 5";
        
        Connection conn = DatabaseConnection.getConnection();
        ArrayList data = new ArrayList<>();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            ResultSet dataRaw = perintah.executeQuery();
            
            while (dataRaw.next()) {
                String nama = dataRaw.getString("nama_kursus");
                String kategori = dataRaw.getString("kategori");
                String teacher = dataRaw.getString("teacher");
                String jumlahAnggota = dataRaw.getString("jumlah_anggota");
                
                Kursus kursus = new Kursus(nama, kategori, teacher, jumlahAnggota);
                data.add(kursus);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return data;
    }
    
    public static Kursus getKursusPopulerInTeacher(String username) {
        String query = "SELECT k.nama AS nama_kursus , COUNT(p.username) AS jumlah_murid FROM kursus k JOIN pendaftaran p ON k.id = p.id_kursus WHERE k.username_teacher = ? GROUP BY k.id, k.nama ORDER BY jumlah_murid DESC";
        Connection conn = DatabaseConnection.getConnection();
        
        Kursus kursus = new Kursus();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, username);
            ResultSet dataRaw = perintah.executeQuery();
            
            if (dataRaw.next()) {
                String nama = dataRaw.getString("nama_kursus");
                
                kursus.setNama(nama);
            }
            
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return kursus;
    }
    
    public static ArrayList<Kursus> getKususFromKategori(String id_kategori) {
        String query = "SELECT kursus.*, kategori.nama_kategori as kategori, user.nama as teacher " +
                       "FROM kursus JOIN kategori ON kursus.id_kategori=kategori.id JOIN user ON kursus.username_teacher=user.username " +
                       "WHERE kursus.id_kategori = ?";
        Connection conn = DatabaseConnection.getConnection();
        
        ArrayList data = new ArrayList<>();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, id_kategori);
            ResultSet dataRaw = perintah.executeQuery();
            
            while (dataRaw.next()) {
                String id = dataRaw.getString("id");
                String nama = dataRaw.getString("nama");
                String namaKategori = dataRaw.getString("kategori");
                String username_teacher = dataRaw.getString("username_teacher");
                String namaTeacher = dataRaw.getString("teacher");
                String deskripsi = dataRaw.getString("deskripsi");
                String harga = dataRaw.getString("harga");

                Kursus kursus = new Kursus(id, nama, id_kategori, namaKategori, username_teacher, namaTeacher, deskripsi, harga);
                data.add(kursus);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return data;
    }
    
    public static ArrayList<Kursus> getKususFromTeacher(String username) {
        String query = "SELECT kursus.*, kategori.id as id_kategori, kategori.nama_kategori as kategori, user.nama as teacher " +
                       "FROM kursus JOIN kategori ON kursus.id_kategori=kategori.id JOIN user ON kursus.username_teacher=user.username " +
                       "WHERE kursus.username_teacher = ?";
        Connection conn = DatabaseConnection.getConnection();
        
        ArrayList data = new ArrayList<>();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, username);
            ResultSet dataRaw = perintah.executeQuery();
            
            while (dataRaw.next()) {
                String id = dataRaw.getString("id");
                String nama = dataRaw.getString("nama");
                String id_kategori = dataRaw.getString("id_kategori");
                String namaKategori = dataRaw.getString("kategori");
                String namaTeacher = dataRaw.getString("teacher");
                String deskripsi = dataRaw.getString("deskripsi");
                String harga = dataRaw.getString("harga");

                Kursus kursus = new Kursus(id, nama, id_kategori, namaKategori, username, namaTeacher, deskripsi, harga);
                data.add(kursus);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return data;
    }
    
    public static ArrayList<Kursus> getKususFromStudent(String username) {
        String query = "SELECT kursus.*, kategori.id as id_kategori, kategori.nama_kategori as kategori, user.nama AS teacher " +
                       "FROM pendaftaran JOIN kursus ON pendaftaran.id_kursus=kursus.id JOIN user ON kursus.username_teacher=user.username " +
                       "JOIN kategori ON kursus.id_kategori=kategori.id WHERE pendaftaran.username = ?";
        Connection conn = DatabaseConnection.getConnection();
        
        ArrayList data = new ArrayList<>();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, username);
            ResultSet dataRaw = perintah.executeQuery();
            
            while (dataRaw.next()) {
                String id = dataRaw.getString("id");
                String nama = dataRaw.getString("nama");
                String id_kategori = dataRaw.getString("id_kategori");
                String namaKategori = dataRaw.getString("kategori");
                String usernameTeacher = dataRaw.getString("username_teacher");
                String namaTeacher = dataRaw.getString("teacher");
                String deskripsi = dataRaw.getString("deskripsi");
                String harga = dataRaw.getString("harga");

                Kursus kursus = new Kursus(id, nama, id_kategori, namaKategori, usernameTeacher, namaTeacher, deskripsi, harga);
                data.add(kursus);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return data;
    }
    
    public static String totalKursus() {
        String query = "SELECT COUNT(*) as total FROM kursus";
        Connection conn = DatabaseConnection.getConnection();

        String total = "0";
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            ResultSet dataRaw = perintah.executeQuery();
            
            if (dataRaw.next()) {
                total = dataRaw.getString("total");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return total;
    }
    
    public static ArrayList<Kursus> getSearchKursus(String key) {
        String query = "SELECT kursus.*, kategori.nama_kategori as kategori, user.nama as teacher " +
                       "FROM kursus JOIN kategori ON kursus.id_kategori=kategori.id JOIN user ON kursus.username_teacher=user.username " +
                       "WHERE kursus.nama LIKE ?";
        Connection conn = DatabaseConnection.getConnection();
        
        ArrayList data = new ArrayList<>();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, "%" + key + "%");
            ResultSet dataRaw = perintah.executeQuery();
            
            while (dataRaw.next()) {
                String id = dataRaw.getString("id");
                String nama = dataRaw.getString("nama");
                String id_kategori = dataRaw.getString("id_kategori");
                String namaKategori = dataRaw.getString("kategori");
                String username_teacher = dataRaw.getString("username_teacher");
                String namaTeacher = dataRaw.getString("teacher");
                String deskripsi = dataRaw.getString("deskripsi");
                String harga = dataRaw.getString("harga");

                Kursus kursus = new Kursus(id, nama, id_kategori, namaKategori, username_teacher, namaTeacher, deskripsi, harga);
                data.add(kursus);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return data;
    }
    
    public static void updateKursus(String id, String nama, String id_kategori, String username_teacher, String deskripsi, String harga) {
        String query = "UPDATE kursus SET nama = ?, id_kategori = ?, username_teacher = ?, deskripsi = ?, harga = ? WHERE kursus.id = ?";
        Connection conn = DatabaseConnection.getConnection();

        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, nama);
            perintah.setString(2, id_kategori);
            perintah.setString(3, username_teacher);
            perintah.setString(4, deskripsi);
            perintah.setString(5, harga);
            perintah.setString(6, id);

            perintah.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void deleteKursus(String id) {
        String query = "DELETE FROM kursus WHERE kursus.id = ?";
        Connection conn = DatabaseConnection.getConnection();

        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, id);

            perintah.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}