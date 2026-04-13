package com.bootcamp.projectpbo.database.data;

public class User {
    private String username;
    private String nama;
    private String password;
    private String role;

    public User(String username, String nama, String password, String role) {
        this.username = username;
        this.nama = nama;
        this.password = password;
        this.role = role;
    }
    
    public String getUsername() {
        return username;
    }
    
    public String getNama() {
        return nama;
    }
    
    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }
    
    @Override
    public String toString() {
        return nama;
    }
}
