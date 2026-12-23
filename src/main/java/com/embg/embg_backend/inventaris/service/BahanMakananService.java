/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.embg.embg_backend.inventaris.service;

import com.embg.embg_backend.inventaris.model.BahanMakanan;
import com.embg.embg_backend.inventaris.repository.BahanMakananRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BahanMakananService {

    @Autowired
    private BahanMakananRepository repository;

    public List<BahanMakanan> getAllBahan() {
        return repository.findAll();
    }

    public Optional<BahanMakanan> updateStok(Integer id, Integer jumlahBaru) {
        Optional<BahanMakanan> bahanOpt = repository.findById(id);
        if (bahanOpt.isPresent()) {
            BahanMakanan bahan = bahanOpt.get();
            bahan.setJumlah(jumlahBaru);
            return Optional.of(repository.save(bahan));
        }
        return Optional.empty();
    }
}
