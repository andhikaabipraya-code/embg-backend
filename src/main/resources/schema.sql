/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  ACER NITRO V 16S
 * Created: 23 Dec 2026
 */

CREATE DATABASE IF NOT EXISTS embg_db;
USE embg_db;

CREATE TABLE IF NOT EXISTS bahan_makanan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama_produk VARCHAR(255) NOT NULL,
    harga INT,
    jumlah INT,
    satuan VARCHAR(50),
    kalori INT,
    protein INT,
    karbohidrat INT,
    lemak INT
);

INSERT INTO bahan_makanan (id, nama_produk, harga, jumlah, satuan, kalori, protein, karbohidrat, lemak) VALUES
(1, 'Beras Putih', 14000, 50, 'kg', 130, 3, 28, 0),
(2, 'Daging Ayam Fillet', 38000, 25, 'kg', 165, 31, 0, 4),
(3, 'Telur Ayam Negeri', 28000, 40, 'kg', 155, 13, 1, 11),
(4, 'Bayam Segar', 5000, 30, 'ikat', 23, 3, 4, 0),
(5, 'Wortel', 12000, 20, 'kg', 41, 1, 10, 0),
(6, 'Minyak Goreng', 18000, 15, 'liter', 884, 0, 0, 100),
(7, 'Tahu Putih', 6000, 35, 'bungkus', 76, 8, 2, 5),
(8, 'Tempe', 7000, 30, 'papan', 193, 19, 9, 11),
(9, 'Bawang Merah', 35000, 5, 'kg', 40, 1, 9, 0),
(10, 'Susu UHT', 19000, 12, 'liter', 61, 3, 5, 3);