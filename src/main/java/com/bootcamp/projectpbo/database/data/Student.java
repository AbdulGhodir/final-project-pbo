package com.bootcamp.projectpbo.database.data;

public class Student extends User {
    String jumlahKursus;
    
    public Student(String username, String nama, String password, String jumlahKursus) {
        super(username, nama, password, "student");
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
