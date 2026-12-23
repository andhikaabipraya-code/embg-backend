/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.embg.embg_backend.inventaris.model;

import jakarta.persistence.*;

@Entity
@Table(name = "bahan_makanan")
public class BahanMakanan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nama_produk", nullable = false)
    private String namaProduk;

    private Integer harga;
    private Integer jumlah;
    private String satuan;
    private Integer kalori;
    private Integer protein;
    private Integer karbohidrat;
    private Integer lemak;

    public BahanMakanan() {
    }

    // Getters & Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public Integer getHarga() {
        return harga;
    }

    public void setHarga(Integer harga) {
        this.harga = harga;
    }

    public Integer getJumlah() {
        return jumlah;
    }

    public void setJumlah(Integer jumlah) {
        this.jumlah = jumlah;
    }

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    public Integer getKalori() {
        return kalori;
    }

    public void setKalori(Integer kalori) {
        this.kalori = kalori;
    }

    public Integer getProtein() {
        return protein;
    }

    public void setProtein(Integer protein) {
        this.protein = protein;
    }

    public Integer getKarbohidrat() {
        return karbohidrat;
    }

    public void setKarbohidrat(Integer karbohidrat) {
        this.karbohidrat = karbohidrat;
    }

    public Integer getLemak() {
        return lemak;
    }

    public void setLemak(Integer lemak) {
        this.lemak = lemak;
    }
}
