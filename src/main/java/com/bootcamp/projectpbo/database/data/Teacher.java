package com.bootcamp.projectpbo.database.data;

public class Teacher extends User {
    String jumlahKursus;
    
    public Teacher(String username, String nama, String password, String jumlahKursus) {
        super(username, nama, password, "teacher");
        this.jumlahKursus = jumlahKursus;
    }

    public String getJumlahKursus() {
        return jumlahKursus;
    }
    
    @Override
    public String toString() {
        return getNama();
    }
}