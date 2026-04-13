package com.bootcamp.projectpbo.database.data;

public class Kursus {
    private String id;
    private String nama;
    private String id_kategori;
    private String username_teacher;
    private String deskripsi;
    private String harga;
    
    private String namaKategori;
    private String namaTeacher;
    private String jumlahPendaftar;

    public Kursus() {
    }

    public Kursus(String id, String nama, String id_kategori, String namaKategori, String username_teacher, String namaTeacher, String deskripsi, String harga) {
        this.id = id;
        this.nama = nama;
        this.id_kategori = id_kategori;
        this.namaKategori = namaKategori;
        this.username_teacher = username_teacher;
        this.namaTeacher = namaTeacher;
        this.deskripsi = deskripsi;
        this.harga = harga;
    }

    public Kursus(String nama, String namaKategori, String namaTeacher, String jumlahPendaftar) {
        this.nama = nama;
        this.namaKategori = namaKategori;
        this.namaTeacher = namaTeacher;
        this.jumlahPendaftar = jumlahPendaftar;
    }
    
    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getId_kategori() {
        return id_kategori;
    }

    public String getUsername_teacher() {
        return username_teacher;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getHarga() {
        return harga;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public String getNamaTeacher() {
        return namaTeacher;
    }

    public String getJumlahPendaftar() {
        return jumlahPendaftar;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setId_kategori(String id_kategori) {
        this.id_kategori = id_kategori;
    }

    public void setUsername_teacher(String username_teacher) {
        this.username_teacher = username_teacher;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public void setHarga(String harga) {
        this.harga = harga;
    }

    public void setNamaKategori(String namaKategori) {
        this.namaKategori = namaKategori;
    }

    public void setNamaTeacher(String namaTeacher) {
        this.namaTeacher = namaTeacher;
    }

    public void setJumlahPendaftar(String jumlahPendaftar) {
        this.jumlahPendaftar = jumlahPendaftar;
    }

    
    
    @Override
    public String toString() {
        return nama;
    }
}
