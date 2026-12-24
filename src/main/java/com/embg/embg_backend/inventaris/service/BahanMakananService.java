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

    public BahanMakanan tambahBahan(BahanMakanan bahan) {
        return repository.save(bahan);
    }

    public boolean hapusBahan(Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
