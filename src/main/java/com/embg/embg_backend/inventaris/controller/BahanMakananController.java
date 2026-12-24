package com.embg.embg_backend.inventaris.controller;

import com.embg.embg_backend.inventaris.model.BahanMakanan;
import com.embg.embg_backend.inventaris.service.BahanMakananService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/bahan")
@CrossOrigin(origins = "*")
public class BahanMakananController {

    @Autowired
    private BahanMakananService service;

    @GetMapping
    public List<BahanMakanan> getAllBahan() {
        return service.getAllBahan();
    }

    @PutMapping("/{id}")
    public ResponseEntity<BahanMakanan> updateStok(
            @PathVariable Integer id,
            @RequestBody Map<String, Integer> body) {

        Integer jumlahBaru = body.get("jumlah");
        if (jumlahBaru == null) {
            return ResponseEntity.badRequest().build();
        }

        Optional<BahanMakanan> updated = service.updateStok(id, jumlahBaru);
        return updated.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<BahanMakanan> tambahBahan(@RequestBody BahanMakanan bahan) {
        BahanMakanan saved = service.tambahBahan(bahan);
        return ResponseEntity.status(201).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> hapusBahan(@PathVariable Integer id) {
        boolean deleted = service.hapusBahan(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
