package com.bootcamp.projectpbo.database;

import com.bootcamp.projectpbo.database.data.Kategori;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DBKategoriHelper {
    
    public static void createKategori(String nama) {
       String query = "INSERT INTO kategori (nama_kategori) VALUES (?)";
       Connection conn = DatabaseConnection.getConnection();
       
       try (PreparedStatement perintah = conn.prepareStatement(query)) {
           perintah.setString(1, nama);
           
           perintah.executeUpdate();
       } catch (SQLException e) {
           e.printStackTrace();
       }
    }
        
    public static ArrayList<Kategori> getAllKategori() {
        String query = "SELECT * FROM kategori";
        Connection conn = DatabaseConnection.getConnection();
        
        ArrayList data = new ArrayList<>();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            ResultSet dataRaw = perintah.executeQuery();
            
            while (dataRaw.next()) {
                String id = dataRaw.getString("id");
                String namaKategori = dataRaw.getString("nama_kategori");
                    
                Kategori kategori = new Kategori(id, namaKategori);
                data.add(kategori);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return data;
    }
    
    public static Kategori getKategoriFromId(String id) {
        String query = "SELECT * from kategori WHERE id = ?";
        Connection conn = DatabaseConnection.getConnection();

        Kategori kategori = null;
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, id);
            ResultSet dataRaw = perintah.executeQuery();
            
            if (dataRaw.next()) {
                String id_kategori = dataRaw.getString("id");
                String namaKategori = dataRaw.getString("nama_kategori");

                kategori = new Kategori(id_kategori, namaKategori);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return kategori;
    }
        
    public static void updateKategori(String id, String nama) {
       String query = "UPDATE kategori SET nama_kategori = ? WHERE kategori.id = ?";
       Connection conn = DatabaseConnection.getConnection();
       
       try (PreparedStatement perintah = conn.prepareStatement(query)) {
           perintah.setString(1, nama);
           perintah.setString(2, id);
           
           perintah.executeUpdate();
       } catch (SQLException e) {
           e.printStackTrace();
       }
    }
    
    public static void deleteKategori(String id) {
        String query = "DELETE FROM kategori WHERE kategori.id = ?";
        Connection conn = DatabaseConnection.getConnection();

        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, id);

            perintah.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}