package com.bootcamp.projectpbo.database.data;

public class Kategori {
    String id_kategori;
    String nama;

    public Kategori(String id_kategori, String nama) {
        this.id_kategori = id_kategori;
        this.nama = nama;
    }

    public String getId_kategori() {
        return id_kategori;
    }

    public String getNama() {
        return nama;
    }
    
    @Override
    public String toString() {
        return nama;
    }
}
