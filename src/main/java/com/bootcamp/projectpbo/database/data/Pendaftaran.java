package com.bootcamp.projectpbo.database.data;

public class Pendaftaran {
    String usernameStudent;
    String namaStudent;
    String id_kursus;
    String namaKursus;
    String id_kategori;
    String kategoriKursus;
    String usernameTeacher;
    String namaTeacher;
    String jadwal;
    String status;
    

    public Pendaftaran(String usernameStudent, String namaStudent, String id_kursus, String namaKursus, String id_kategori, String kategoriKursus,String usernameTeacher, String namaTeacher, String jadwal, String status) {
        this.usernameStudent = usernameStudent;
        this.namaStudent = namaStudent;
        this.id_kursus = id_kursus;
        this.namaKursus = namaKursus;
        this.id_kategori = id_kategori;
        this.kategoriKursus = kategoriKursus;
        this.usernameTeacher = usernameTeacher;
        this.namaTeacher = namaTeacher;
        this.jadwal = jadwal;
        this.status = status;
    }

    public String getUsernameStudent() {
        return usernameStudent;
    }

    public String getNamaStudent() {
        return namaStudent;
    }

    public String getId_kursus() {
        return id_kursus;
    }

    public String getNamaKursus() {
        return namaKursus;
    }

    public String getId_kategori() {
        return id_kategori;
    }

    public String getKategoriKursus() {
        return kategoriKursus;
    }

    public String getUsernameTeacher() {
        return usernameTeacher;
    }

    public String getNamaTeacher() {
        return namaTeacher;
    }

    public String getJadwal() {
        return jadwal;
    }

    public String getStatus() {
        return status;
    }
}
