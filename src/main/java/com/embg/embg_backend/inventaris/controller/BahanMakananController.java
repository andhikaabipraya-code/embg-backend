/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.embg.embg_backend.inventaris.controller;

import com.embg.embg_backend.inventaris.model.BahanMakanan;
import com.embg.embg_backend.inventaris.service.BahanMakananService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
}
