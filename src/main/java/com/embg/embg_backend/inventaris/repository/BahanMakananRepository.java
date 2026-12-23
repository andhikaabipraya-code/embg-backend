/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.embg.embg_backend.inventaris.repository;

import com.embg.embg_backend.inventaris.model.BahanMakanan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BahanMakananRepository extends JpaRepository<BahanMakanan, Integer> {
}
