package com.bootcamp.projectpbo.database;

import com.bootcamp.projectpbo.database.data.Student;
import com.bootcamp.projectpbo.database.data.Teacher;
import com.bootcamp.projectpbo.database.data.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DBUserHelper {
    
    public static void createUser(String username, String nama, String password, String role) {
       String query = "INSERT INTO user (username, nama, password, role) VALUES (?, ?, ?, ?)";
       Connection conn = DatabaseConnection.getConnection();
       
       try (
           PreparedStatement perintah = conn.prepareStatement(query);
       ) {
           perintah.setString(1, username);
           perintah.setString(2, nama);
           perintah.setString(3, password);
           perintah.setString(4, role);
           
           perintah.executeUpdate();
       } catch (SQLException e) {
           e.printStackTrace();
       }
    }
        
    public static ArrayList<User> getAllUser() {
        String query = "SELECT * from user";
        Connection conn = DatabaseConnection.getConnection();
        
        ArrayList data = new ArrayList<>();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            ResultSet dataRaw = perintah.executeQuery();
            
            while (dataRaw.next()) {
                String username = dataRaw.getString("username");
                String nama = dataRaw.getString("nama");
                String password = dataRaw.getString("password");
                String role = dataRaw.getString("role");
                
                User user = new User(username, nama, password, role);
                data.add(user);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return data;
    }
    
    public static User getUserFromUsername(String username) {
        String query = "SELECT * from user WHERE username = ?";
        Connection conn = DatabaseConnection.getConnection();

        User user = null;
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, username);
            ResultSet dataRaw = perintah.executeQuery();
            
            if (dataRaw.next()) {
                String nama = dataRaw.getString("nama");
                String password = dataRaw.getString("password");
                String role = dataRaw.getString("role");

                user = new User(username, nama, password, role);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return user;
    }
    public static Student getStudentFromUsername(String username) {
        String query = "SELECT user.username, user.nama, user.password, COUNT(pendaftaran.username) AS jumlah_kursus " +
                       "FROM user LEFT JOIN pendaftaran ON user.username = pendaftaran.username " +
                       "WHERE user.username = ? GROUP BY user.username, user.nama, user.password ORDER BY jumlah_kursus DESC";
        Connection conn = DatabaseConnection.getConnection();

        Student user = null;
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, username);
            ResultSet dataRaw = perintah.executeQuery();
            
            if (dataRaw.next()) {
                String nama = dataRaw.getString("nama");
                String password = dataRaw.getString("password");
                String jumlah_kursus = dataRaw.getString("jumlah_kursus");

                user = new Student(username, nama, password, jumlah_kursus);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return user;
    }
    
    public static Teacher getTeacherFromUsername(String username) {
        String query = "SELECT user.username, user.nama, user.password, COUNT(kursus.id) AS jumlah_kursus " +
                       "FROM user LEFT JOIN kursus ON user.username = kursus.username_teacher " +
                       "WHERE user.username = ? GROUP BY user.username, user.nama, user.password ORDER BY jumlah_kursus DESC";
        Connection conn = DatabaseConnection.getConnection();

        Teacher user = null;
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, username);
            ResultSet dataRaw = perintah.executeQuery();
            
            if (dataRaw.next()) {
                String nama = dataRaw.getString("nama");
                String password = dataRaw.getString("password");
                String jumlah_kursus = dataRaw.getString("jumlah_kursus");

                user = new Teacher(username, nama, password, jumlah_kursus);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return user;
    }
    
    public static ArrayList<Student> getAllStudent() {
        String query = "SELECT user.username, user.nama, user.password, COUNT(pendaftaran.username) AS jumlah_kursus " +
                       "FROM user LEFT JOIN pendaftaran ON user.username = pendaftaran.username " +
                       "WHERE user.role = ? GROUP BY user.username, user.nama, user.password ORDER BY jumlah_kursus DESC";
        Connection conn = DatabaseConnection.getConnection();
        
        ArrayList data = new ArrayList<>();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, "student");
            ResultSet dataRaw = perintah.executeQuery();
            
            while (dataRaw.next()) {
                String username = dataRaw.getString("username");
                String nama = dataRaw.getString("nama");
                String password = dataRaw.getString("password");
                String jumlah = dataRaw.getString("jumlah_kursus");
                
                Student student = new Student(username, nama, password, jumlah);
                data.add(student);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return data;
    }
    
    public static ArrayList<User> getAllStudent(String usernameTeacher) {
        String query = "SELECT u.nama, u.username FROM pendaftaran p JOIN user u ON p.username = u.username JOIN kursus k ON p.id_kursus = k.id " +
                       "WHERE k.username_teacher = ? GROUP BY u.nama, u.username ORDER BY u.nama ASC";
        Connection conn = DatabaseConnection.getConnection();
        
        ArrayList data = new ArrayList<>();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, usernameTeacher);
            ResultSet dataRaw = perintah.executeQuery();
            
            while (dataRaw.next()) {
                String username = dataRaw.getString("username");
                String nama = dataRaw.getString("nama");
                
                User student = new User(username, nama, "", "student");
                data.add(student);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return data;
    }
    
    public static String totalStudent() {
        String query = "SELECT COUNT(*) as total FROM user WHERE role = ?";
        Connection conn = DatabaseConnection.getConnection();

        String total = "0";
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, "student");
            ResultSet dataRaw = perintah.executeQuery();
            
            if (dataRaw.next()) {
                total = dataRaw.getString("total");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return total;
    }
    
    public static ArrayList<Teacher> getAllTeacher() {
        String query = "SELECT user.username, user.nama, user.password, COUNT(kursus.id) AS jumlah_kursus " +
                       "FROM user LEFT JOIN kursus ON user.username = kursus.username_teacher " +
                       "WHERE user.role = ? GROUP BY user.username, user.nama, user.password ORDER BY jumlah_kursus DESC";
        
        Connection conn = DatabaseConnection.getConnection();
        
        ArrayList data = new ArrayList<>();
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, "teacher");
            ResultSet dataRaw = perintah.executeQuery();
            
            while (dataRaw.next()) {
                String username = dataRaw.getString("username");
                String nama = dataRaw.getString("nama");
                String password = dataRaw.getString("password");
                String jumlah = dataRaw.getString("jumlah_kursus");
                
                Teacher teacher = new Teacher(username, nama, password, jumlah);
                data.add(teacher);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return data;
    }
    
    public static String totalTeacher() {
        String query = "SELECT COUNT(*) as total FROM user WHERE role = ?";
        Connection conn = DatabaseConnection.getConnection();

        String total = "0";
        
        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, "teacher");
            ResultSet dataRaw = perintah.executeQuery();
            
            if (dataRaw.next()) {
                total = dataRaw.getString("total");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return total;
    }
    
    public static void updateUser(String username, String newUsername, String nama, String password) {
        String query = "UPDATE user SET username = ?, nama = ?, password = ? WHERE user.username = ?";
        Connection conn = DatabaseConnection.getConnection();

        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, newUsername);
            perintah.setString(2, nama);
            perintah.setString(3, password);
            perintah.setString(4, username);

            perintah.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteUser(String username) {
        String query = "DELETE FROM user WHERE username = ?";
        Connection conn = DatabaseConnection.getConnection();

        try (PreparedStatement perintah = conn.prepareStatement(query)) {
            perintah.setString(1, username);

            perintah.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}