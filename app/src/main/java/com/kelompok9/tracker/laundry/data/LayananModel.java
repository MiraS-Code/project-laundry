package com.kelompok9.tracker.laundry.data;

public class LayananModel {
    private String nama;
    private int harga;
    private String satuan;
    private int ikon;


    public LayananModel(String nama, int harga, String satuan, int ikon) {
        this.nama = nama;
        this.harga = harga;
        this.satuan = satuan;
        this.ikon = ikon;
    }

    public String getNama() { return nama; }
    public int getHarga() { return harga; }
    public String getSatuan() { return satuan; }
    public int getIkon() { return ikon; }
}
