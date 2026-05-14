package com.example.gestionstage.repository;

import com.example.gestionstage.entity.Rapport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface RapportRepository extends JpaRepository<Rapport, Long> {
    List<Rapport> findByStagiaireId(Long stagiaireId);
}