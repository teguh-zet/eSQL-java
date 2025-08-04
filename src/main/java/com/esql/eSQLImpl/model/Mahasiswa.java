package com.esql.eSQLImpl.model;

public class Mahasiswa {
    private int nim;
    private String nama;
    private String jurusan;

    public Mahasiswa(int nim, String nama, String jurusan) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
    }

    public int getNim() { return nim; }
    public void setNim(int nim) { this.nim = nim; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getJurusan() { return jurusan; }
    public void setJurusan(String jurusan) { this.jurusan = jurusan; }

    @Override
    public String toString() {
        return nim + " | " + nama + " | " + jurusan;
    }
}